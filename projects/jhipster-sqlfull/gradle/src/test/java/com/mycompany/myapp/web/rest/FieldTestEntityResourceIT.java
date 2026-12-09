package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestEntity;
import com.mycompany.myapp.domain.enumeration.EnumFieldClass;
import com.mycompany.myapp.domain.enumeration.EnumRequiredFieldClass;
import com.mycompany.myapp.repository.FieldTestEntityRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link FieldTestEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestEntityResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_STRING_TOM = "AAAAAAAAAA";
    private static final String UPDATED_STRING_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_REQUIRED_TOM = "AAAAAAAAAA";
    private static final String UPDATED_STRING_REQUIRED_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MINLENGTH_TOM = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MINLENGTH_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MAXLENGTH_TOM = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MAXLENGTH_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_PATTERN_TOM = "AAAAAAAAAA";
    private static final String UPDATED_STRING_PATTERN_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_NUMBER_PATTERN_TOM = "438615";
    private static final String UPDATED_NUMBER_PATTERN_TOM = "804";

    private static final String DEFAULT_NUMBER_PATTERN_REQUIRED_TOM = "403";
    private static final String UPDATED_NUMBER_PATTERN_REQUIRED_TOM = "4437";

    private static final Integer DEFAULT_INTEGER_TOM = 1;
    private static final Integer UPDATED_INTEGER_TOM = 2;

    private static final Integer DEFAULT_INTEGER_REQUIRED_TOM = 1;
    private static final Integer UPDATED_INTEGER_REQUIRED_TOM = 2;

    private static final Integer DEFAULT_INTEGER_MIN_TOM = 0;
    private static final Integer UPDATED_INTEGER_MIN_TOM = 1;

    private static final Integer DEFAULT_INTEGER_MAX_TOM = 100;
    private static final Integer UPDATED_INTEGER_MAX_TOM = 99;

    private static final Long DEFAULT_LONG_TOM = 1L;
    private static final Long UPDATED_LONG_TOM = 2L;

    private static final Long DEFAULT_LONG_REQUIRED_TOM = 1L;
    private static final Long UPDATED_LONG_REQUIRED_TOM = 2L;

    private static final Long DEFAULT_LONG_MIN_TOM = 0L;
    private static final Long UPDATED_LONG_MIN_TOM = 1L;

    private static final Long DEFAULT_LONG_MAX_TOM = 100L;
    private static final Long UPDATED_LONG_MAX_TOM = 99L;

    private static final Float DEFAULT_FLOAT_TOM = 1F;
    private static final Float UPDATED_FLOAT_TOM = 2F;

    private static final Float DEFAULT_FLOAT_REQUIRED_TOM = 1F;
    private static final Float UPDATED_FLOAT_REQUIRED_TOM = 2F;

    private static final Float DEFAULT_FLOAT_MIN_TOM = 0F;
    private static final Float UPDATED_FLOAT_MIN_TOM = 1F;

    private static final Float DEFAULT_FLOAT_MAX_TOM = 100F;
    private static final Float UPDATED_FLOAT_MAX_TOM = 99F;

    private static final Double DEFAULT_DOUBLE_REQUIRED_TOM = 1D;
    private static final Double UPDATED_DOUBLE_REQUIRED_TOM = 2D;

    private static final Double DEFAULT_DOUBLE_MIN_TOM = 0D;
    private static final Double UPDATED_DOUBLE_MIN_TOM = 1D;

    private static final Double DEFAULT_DOUBLE_MAX_TOM = 100D;
    private static final Double UPDATED_DOUBLE_MAX_TOM = 99D;

    private static final BigDecimal DEFAULT_BIG_DECIMAL_REQUIRED_TOM = new BigDecimal(1);
    private static final BigDecimal UPDATED_BIG_DECIMAL_REQUIRED_TOM = new BigDecimal(2);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MIN_TOM = new BigDecimal(0);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MIN_TOM = new BigDecimal(1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MAX_TOM = new BigDecimal(100);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MAX_TOM = new BigDecimal(99);

    private static final LocalDate DEFAULT_LOCAL_DATE_TOM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_TOM = LocalDate.parse("2023-12-25");

    private static final LocalDate DEFAULT_LOCAL_DATE_REQUIRED_TOM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_REQUIRED_TOM = LocalDate.parse("2023-12-25");

    private static final Instant DEFAULT_INSTANT_TOM = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_TOM = Instant.ofEpochMilli(1703469113582L);

    private static final Instant DEFAULT_INSTANT_REQUIRED_TOM = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_REQUIRED_TOM = Instant.ofEpochMilli(1703469113582L);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_TOM = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_TOM = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_REQUIRED_TOM = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(0L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_REQUIRED_TOM = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final LocalTime DEFAULT_LOCAL_TIME_TOM = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_TOM = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_LOCAL_TIME_REQUIRED_TOM = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_REQUIRED_TOM = LocalTime.MAX.withNano(0);

    private static final Duration DEFAULT_DURATION_TOM = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_TOM = Duration.ofHours(12);

    private static final Duration DEFAULT_DURATION_REQUIRED_TOM = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_REQUIRED_TOM = Duration.ofHours(12);

    private static final Boolean DEFAULT_BOOLEAN_TOM = false;
    private static final Boolean UPDATED_BOOLEAN_TOM = true;

    private static final Boolean DEFAULT_BOOLEAN_REQUIRED_TOM = false;
    private static final Boolean UPDATED_BOOLEAN_REQUIRED_TOM = true;

    private static final EnumFieldClass DEFAULT_ENUM_TOM = EnumFieldClass.ENUM_VALUE_1;
    private static final EnumFieldClass UPDATED_ENUM_TOM = EnumFieldClass.ENUM_VALUE_2;

    private static final EnumRequiredFieldClass DEFAULT_ENUM_REQUIRED_TOM = EnumRequiredFieldClass.ENUM_VALUE_1;
    private static final EnumRequiredFieldClass UPDATED_ENUM_REQUIRED_TOM = EnumRequiredFieldClass.ENUM_VALUE_2;

    private static final UUID DEFAULT_UUID_TOM = UUID.randomUUID();
    private static final UUID UPDATED_UUID_TOM = UUID.randomUUID();

    private static final UUID DEFAULT_UUID_REQUIRED_TOM = UUID.randomUUID();
    private static final UUID UPDATED_UUID_REQUIRED_TOM = UUID.randomUUID();

    private static final byte[] DEFAULT_BYTE_IMAGE_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_REQUIRED_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_REQUIRED_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MINBYTES_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MINBYTES_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MAXBYTES_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MAXBYTES_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_REQUIRED_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_REQUIRED_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MINBYTES_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MINBYTES_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MAXBYTES_TOM = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MAXBYTES_TOM = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_BYTE_TEXT_TOM = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_TOM = "BBBBBBBBBB";

    private static final String DEFAULT_BYTE_TEXT_REQUIRED_TOM = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_REQUIRED_TOM = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-test-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestEntityRepository fieldTestEntityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestEntityMockMvc;

    private FieldTestEntity fieldTestEntity;

    private FieldTestEntity insertedFieldTestEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestEntity createEntity() {
        return new FieldTestEntity()
            .stringTom(DEFAULT_STRING_TOM)
            .stringRequiredTom(DEFAULT_STRING_REQUIRED_TOM)
            .stringMinlengthTom(DEFAULT_STRING_MINLENGTH_TOM)
            .stringMaxlengthTom(DEFAULT_STRING_MAXLENGTH_TOM)
            .stringPatternTom(DEFAULT_STRING_PATTERN_TOM)
            .numberPatternTom(DEFAULT_NUMBER_PATTERN_TOM)
            .numberPatternRequiredTom(DEFAULT_NUMBER_PATTERN_REQUIRED_TOM)
            .integerTom(DEFAULT_INTEGER_TOM)
            .integerRequiredTom(DEFAULT_INTEGER_REQUIRED_TOM)
            .integerMinTom(DEFAULT_INTEGER_MIN_TOM)
            .integerMaxTom(DEFAULT_INTEGER_MAX_TOM)
            .longTom(DEFAULT_LONG_TOM)
            .longRequiredTom(DEFAULT_LONG_REQUIRED_TOM)
            .longMinTom(DEFAULT_LONG_MIN_TOM)
            .longMaxTom(DEFAULT_LONG_MAX_TOM)
            .floatTom(DEFAULT_FLOAT_TOM)
            .floatRequiredTom(DEFAULT_FLOAT_REQUIRED_TOM)
            .floatMinTom(DEFAULT_FLOAT_MIN_TOM)
            .floatMaxTom(DEFAULT_FLOAT_MAX_TOM)
            .doubleRequiredTom(DEFAULT_DOUBLE_REQUIRED_TOM)
            .doubleMinTom(DEFAULT_DOUBLE_MIN_TOM)
            .doubleMaxTom(DEFAULT_DOUBLE_MAX_TOM)
            .bigDecimalRequiredTom(DEFAULT_BIG_DECIMAL_REQUIRED_TOM)
            .bigDecimalMinTom(DEFAULT_BIG_DECIMAL_MIN_TOM)
            .bigDecimalMaxTom(DEFAULT_BIG_DECIMAL_MAX_TOM)
            .localDateTom(DEFAULT_LOCAL_DATE_TOM)
            .localDateRequiredTom(DEFAULT_LOCAL_DATE_REQUIRED_TOM)
            .instantTom(DEFAULT_INSTANT_TOM)
            .instantRequiredTom(DEFAULT_INSTANT_REQUIRED_TOM)
            .zonedDateTimeTom(DEFAULT_ZONED_DATE_TIME_TOM)
            .zonedDateTimeRequiredTom(DEFAULT_ZONED_DATE_TIME_REQUIRED_TOM)
            .localTimeTom(DEFAULT_LOCAL_TIME_TOM)
            .localTimeRequiredTom(DEFAULT_LOCAL_TIME_REQUIRED_TOM)
            .durationTom(DEFAULT_DURATION_TOM)
            .durationRequiredTom(DEFAULT_DURATION_REQUIRED_TOM)
            .booleanTom(DEFAULT_BOOLEAN_TOM)
            .booleanRequiredTom(DEFAULT_BOOLEAN_REQUIRED_TOM)
            .enumTom(DEFAULT_ENUM_TOM)
            .enumRequiredTom(DEFAULT_ENUM_REQUIRED_TOM)
            .uuidTom(DEFAULT_UUID_TOM)
            .uuidRequiredTom(DEFAULT_UUID_REQUIRED_TOM)
            .byteImageTom(DEFAULT_BYTE_IMAGE_TOM)
            .byteImageTomContentType(DEFAULT_BYTE_IMAGE_TOM_CONTENT_TYPE)
            .byteImageRequiredTom(DEFAULT_BYTE_IMAGE_REQUIRED_TOM)
            .byteImageRequiredTomContentType(DEFAULT_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)
            .byteImageMinbytesTom(DEFAULT_BYTE_IMAGE_MINBYTES_TOM)
            .byteImageMinbytesTomContentType(DEFAULT_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE)
            .byteImageMaxbytesTom(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM)
            .byteImageMaxbytesTomContentType(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)
            .byteAnyTom(DEFAULT_BYTE_ANY_TOM)
            .byteAnyTomContentType(DEFAULT_BYTE_ANY_TOM_CONTENT_TYPE)
            .byteAnyRequiredTom(DEFAULT_BYTE_ANY_REQUIRED_TOM)
            .byteAnyRequiredTomContentType(DEFAULT_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE)
            .byteAnyMinbytesTom(DEFAULT_BYTE_ANY_MINBYTES_TOM)
            .byteAnyMinbytesTomContentType(DEFAULT_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)
            .byteAnyMaxbytesTom(DEFAULT_BYTE_ANY_MAXBYTES_TOM)
            .byteAnyMaxbytesTomContentType(DEFAULT_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE)
            .byteTextTom(DEFAULT_BYTE_TEXT_TOM)
            .byteTextRequiredTom(DEFAULT_BYTE_TEXT_REQUIRED_TOM);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestEntity createUpdatedEntity() {
        return new FieldTestEntity()
            .stringTom(UPDATED_STRING_TOM)
            .stringRequiredTom(UPDATED_STRING_REQUIRED_TOM)
            .stringMinlengthTom(UPDATED_STRING_MINLENGTH_TOM)
            .stringMaxlengthTom(UPDATED_STRING_MAXLENGTH_TOM)
            .stringPatternTom(UPDATED_STRING_PATTERN_TOM)
            .numberPatternTom(UPDATED_NUMBER_PATTERN_TOM)
            .numberPatternRequiredTom(UPDATED_NUMBER_PATTERN_REQUIRED_TOM)
            .integerTom(UPDATED_INTEGER_TOM)
            .integerRequiredTom(UPDATED_INTEGER_REQUIRED_TOM)
            .integerMinTom(UPDATED_INTEGER_MIN_TOM)
            .integerMaxTom(UPDATED_INTEGER_MAX_TOM)
            .longTom(UPDATED_LONG_TOM)
            .longRequiredTom(UPDATED_LONG_REQUIRED_TOM)
            .longMinTom(UPDATED_LONG_MIN_TOM)
            .longMaxTom(UPDATED_LONG_MAX_TOM)
            .floatTom(UPDATED_FLOAT_TOM)
            .floatRequiredTom(UPDATED_FLOAT_REQUIRED_TOM)
            .floatMinTom(UPDATED_FLOAT_MIN_TOM)
            .floatMaxTom(UPDATED_FLOAT_MAX_TOM)
            .doubleRequiredTom(UPDATED_DOUBLE_REQUIRED_TOM)
            .doubleMinTom(UPDATED_DOUBLE_MIN_TOM)
            .doubleMaxTom(UPDATED_DOUBLE_MAX_TOM)
            .bigDecimalRequiredTom(UPDATED_BIG_DECIMAL_REQUIRED_TOM)
            .bigDecimalMinTom(UPDATED_BIG_DECIMAL_MIN_TOM)
            .bigDecimalMaxTom(UPDATED_BIG_DECIMAL_MAX_TOM)
            .localDateTom(UPDATED_LOCAL_DATE_TOM)
            .localDateRequiredTom(UPDATED_LOCAL_DATE_REQUIRED_TOM)
            .instantTom(UPDATED_INSTANT_TOM)
            .instantRequiredTom(UPDATED_INSTANT_REQUIRED_TOM)
            .zonedDateTimeTom(UPDATED_ZONED_DATE_TIME_TOM)
            .zonedDateTimeRequiredTom(UPDATED_ZONED_DATE_TIME_REQUIRED_TOM)
            .localTimeTom(UPDATED_LOCAL_TIME_TOM)
            .localTimeRequiredTom(UPDATED_LOCAL_TIME_REQUIRED_TOM)
            .durationTom(UPDATED_DURATION_TOM)
            .durationRequiredTom(UPDATED_DURATION_REQUIRED_TOM)
            .booleanTom(UPDATED_BOOLEAN_TOM)
            .booleanRequiredTom(UPDATED_BOOLEAN_REQUIRED_TOM)
            .enumTom(UPDATED_ENUM_TOM)
            .enumRequiredTom(UPDATED_ENUM_REQUIRED_TOM)
            .uuidTom(UPDATED_UUID_TOM)
            .uuidRequiredTom(UPDATED_UUID_REQUIRED_TOM)
            .byteImageTom(UPDATED_BYTE_IMAGE_TOM)
            .byteImageTomContentType(UPDATED_BYTE_IMAGE_TOM_CONTENT_TYPE)
            .byteImageRequiredTom(UPDATED_BYTE_IMAGE_REQUIRED_TOM)
            .byteImageRequiredTomContentType(UPDATED_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)
            .byteImageMinbytesTom(UPDATED_BYTE_IMAGE_MINBYTES_TOM)
            .byteImageMinbytesTomContentType(UPDATED_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE)
            .byteImageMaxbytesTom(UPDATED_BYTE_IMAGE_MAXBYTES_TOM)
            .byteImageMaxbytesTomContentType(UPDATED_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)
            .byteAnyTom(UPDATED_BYTE_ANY_TOM)
            .byteAnyTomContentType(UPDATED_BYTE_ANY_TOM_CONTENT_TYPE)
            .byteAnyRequiredTom(UPDATED_BYTE_ANY_REQUIRED_TOM)
            .byteAnyRequiredTomContentType(UPDATED_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE)
            .byteAnyMinbytesTom(UPDATED_BYTE_ANY_MINBYTES_TOM)
            .byteAnyMinbytesTomContentType(UPDATED_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)
            .byteAnyMaxbytesTom(UPDATED_BYTE_ANY_MAXBYTES_TOM)
            .byteAnyMaxbytesTomContentType(UPDATED_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE)
            .byteTextTom(UPDATED_BYTE_TEXT_TOM)
            .byteTextRequiredTom(UPDATED_BYTE_TEXT_REQUIRED_TOM);
    }

    @BeforeEach
    void initTest() {
        fieldTestEntity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestEntity != null) {
            fieldTestEntityRepository.delete(insertedFieldTestEntity);
            insertedFieldTestEntity = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestEntity
        var returnedFieldTestEntity = om.readValue(
            restFieldTestEntityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestEntity.class
        );

        // Validate the FieldTestEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestEntityUpdatableFieldsEquals(returnedFieldTestEntity, getPersistedFieldTestEntity(returnedFieldTestEntity));

        insertedFieldTestEntity = returnedFieldTestEntity;
    }

    @Test
    @Transactional
    void createFieldTestEntityWithExistingId() throws Exception {
        // Create the FieldTestEntity with an existing ID
        fieldTestEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStringRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setStringRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNumberPatternRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setNumberPatternRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIntegerRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setIntegerRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLongRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setLongRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFloatRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setFloatRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoubleRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setDoubleRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBigDecimalRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setBigDecimalRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalDateRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setLocalDateRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstantRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setInstantRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkZonedDateTimeRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setZonedDateTimeRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalTimeRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setLocalTimeRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setDurationRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBooleanRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setBooleanRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnumRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setEnumRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUuidRequiredTomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestEntity.setUuidRequiredTom(null);

        // Create the FieldTestEntity, which fails.

        restFieldTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTestEntities() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        // Get all the fieldTestEntityList
        restFieldTestEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringTom").value(hasItem(DEFAULT_STRING_TOM)))
            .andExpect(jsonPath("$.[*].stringRequiredTom").value(hasItem(DEFAULT_STRING_REQUIRED_TOM)))
            .andExpect(jsonPath("$.[*].stringMinlengthTom").value(hasItem(DEFAULT_STRING_MINLENGTH_TOM)))
            .andExpect(jsonPath("$.[*].stringMaxlengthTom").value(hasItem(DEFAULT_STRING_MAXLENGTH_TOM)))
            .andExpect(jsonPath("$.[*].stringPatternTom").value(hasItem(DEFAULT_STRING_PATTERN_TOM)))
            .andExpect(jsonPath("$.[*].numberPatternTom").value(hasItem(DEFAULT_NUMBER_PATTERN_TOM)))
            .andExpect(jsonPath("$.[*].numberPatternRequiredTom").value(hasItem(DEFAULT_NUMBER_PATTERN_REQUIRED_TOM)))
            .andExpect(jsonPath("$.[*].integerTom").value(hasItem(DEFAULT_INTEGER_TOM)))
            .andExpect(jsonPath("$.[*].integerRequiredTom").value(hasItem(DEFAULT_INTEGER_REQUIRED_TOM)))
            .andExpect(jsonPath("$.[*].integerMinTom").value(hasItem(DEFAULT_INTEGER_MIN_TOM)))
            .andExpect(jsonPath("$.[*].integerMaxTom").value(hasItem(DEFAULT_INTEGER_MAX_TOM)))
            .andExpect(jsonPath("$.[*].longTom").value(hasItem(DEFAULT_LONG_TOM.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredTom").value(hasItem(DEFAULT_LONG_REQUIRED_TOM.intValue())))
            .andExpect(jsonPath("$.[*].longMinTom").value(hasItem(DEFAULT_LONG_MIN_TOM.intValue())))
            .andExpect(jsonPath("$.[*].longMaxTom").value(hasItem(DEFAULT_LONG_MAX_TOM.intValue())))
            .andExpect(jsonPath("$.[*].floatTom").value(hasItem(DEFAULT_FLOAT_TOM.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredTom").value(hasItem(DEFAULT_FLOAT_REQUIRED_TOM.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinTom").value(hasItem(DEFAULT_FLOAT_MIN_TOM.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxTom").value(hasItem(DEFAULT_FLOAT_MAX_TOM.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredTom").value(hasItem(DEFAULT_DOUBLE_REQUIRED_TOM)))
            .andExpect(jsonPath("$.[*].doubleMinTom").value(hasItem(DEFAULT_DOUBLE_MIN_TOM)))
            .andExpect(jsonPath("$.[*].doubleMaxTom").value(hasItem(DEFAULT_DOUBLE_MAX_TOM)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredTom").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_TOM))))
            .andExpect(jsonPath("$.[*].bigDecimalMinTom").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_TOM))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxTom").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_TOM))))
            .andExpect(jsonPath("$.[*].localDateTom").value(hasItem(DEFAULT_LOCAL_DATE_TOM.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredTom").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_TOM.toString())))
            .andExpect(jsonPath("$.[*].instantTom").value(hasItem(DEFAULT_INSTANT_TOM.toString())))
            .andExpect(jsonPath("$.[*].instantRequiredTom").value(hasItem(DEFAULT_INSTANT_REQUIRED_TOM.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeTom").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_TOM))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredTom").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_TOM))))
            .andExpect(jsonPath("$.[*].localTimeTom").value(hasItem(DEFAULT_LOCAL_TIME_TOM.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredTom").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_TOM.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationTom").value(hasItem(DEFAULT_DURATION_TOM.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredTom").value(hasItem(DEFAULT_DURATION_REQUIRED_TOM.toString())))
            .andExpect(jsonPath("$.[*].booleanTom").value(hasItem(DEFAULT_BOOLEAN_TOM)))
            .andExpect(jsonPath("$.[*].booleanRequiredTom").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_TOM)))
            .andExpect(jsonPath("$.[*].enumTom").value(hasItem(DEFAULT_ENUM_TOM.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredTom").value(hasItem(DEFAULT_ENUM_REQUIRED_TOM.toString())))
            .andExpect(jsonPath("$.[*].uuidTom").value(hasItem(DEFAULT_UUID_TOM.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredTom").value(hasItem(DEFAULT_UUID_REQUIRED_TOM.toString())))
            .andExpect(jsonPath("$.[*].byteImageTomContentType").value(hasItem(DEFAULT_BYTE_IMAGE_TOM_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_TOM))))
            .andExpect(jsonPath("$.[*].byteImageRequiredTomContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesTomContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesTomContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteAnyTomContentType").value(hasItem(DEFAULT_BYTE_ANY_TOM_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_TOM))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredTomContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesTomContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesTomContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesTom").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_TOM)))
            )
            .andExpect(jsonPath("$.[*].byteTextTom").value(hasItem(DEFAULT_BYTE_TEXT_TOM)))
            .andExpect(jsonPath("$.[*].byteTextRequiredTom").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_TOM)));
    }

    @Test
    @Transactional
    void getFieldTestEntity() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        // Get the fieldTestEntity
        restFieldTestEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestEntity.getId().intValue()))
            .andExpect(jsonPath("$.stringTom").value(DEFAULT_STRING_TOM))
            .andExpect(jsonPath("$.stringRequiredTom").value(DEFAULT_STRING_REQUIRED_TOM))
            .andExpect(jsonPath("$.stringMinlengthTom").value(DEFAULT_STRING_MINLENGTH_TOM))
            .andExpect(jsonPath("$.stringMaxlengthTom").value(DEFAULT_STRING_MAXLENGTH_TOM))
            .andExpect(jsonPath("$.stringPatternTom").value(DEFAULT_STRING_PATTERN_TOM))
            .andExpect(jsonPath("$.numberPatternTom").value(DEFAULT_NUMBER_PATTERN_TOM))
            .andExpect(jsonPath("$.numberPatternRequiredTom").value(DEFAULT_NUMBER_PATTERN_REQUIRED_TOM))
            .andExpect(jsonPath("$.integerTom").value(DEFAULT_INTEGER_TOM))
            .andExpect(jsonPath("$.integerRequiredTom").value(DEFAULT_INTEGER_REQUIRED_TOM))
            .andExpect(jsonPath("$.integerMinTom").value(DEFAULT_INTEGER_MIN_TOM))
            .andExpect(jsonPath("$.integerMaxTom").value(DEFAULT_INTEGER_MAX_TOM))
            .andExpect(jsonPath("$.longTom").value(DEFAULT_LONG_TOM.intValue()))
            .andExpect(jsonPath("$.longRequiredTom").value(DEFAULT_LONG_REQUIRED_TOM.intValue()))
            .andExpect(jsonPath("$.longMinTom").value(DEFAULT_LONG_MIN_TOM.intValue()))
            .andExpect(jsonPath("$.longMaxTom").value(DEFAULT_LONG_MAX_TOM.intValue()))
            .andExpect(jsonPath("$.floatTom").value(DEFAULT_FLOAT_TOM.doubleValue()))
            .andExpect(jsonPath("$.floatRequiredTom").value(DEFAULT_FLOAT_REQUIRED_TOM.doubleValue()))
            .andExpect(jsonPath("$.floatMinTom").value(DEFAULT_FLOAT_MIN_TOM.doubleValue()))
            .andExpect(jsonPath("$.floatMaxTom").value(DEFAULT_FLOAT_MAX_TOM.doubleValue()))
            .andExpect(jsonPath("$.doubleRequiredTom").value(DEFAULT_DOUBLE_REQUIRED_TOM))
            .andExpect(jsonPath("$.doubleMinTom").value(DEFAULT_DOUBLE_MIN_TOM))
            .andExpect(jsonPath("$.doubleMaxTom").value(DEFAULT_DOUBLE_MAX_TOM))
            .andExpect(jsonPath("$.bigDecimalRequiredTom").value(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_TOM)))
            .andExpect(jsonPath("$.bigDecimalMinTom").value(sameNumber(DEFAULT_BIG_DECIMAL_MIN_TOM)))
            .andExpect(jsonPath("$.bigDecimalMaxTom").value(sameNumber(DEFAULT_BIG_DECIMAL_MAX_TOM)))
            .andExpect(jsonPath("$.localDateTom").value(DEFAULT_LOCAL_DATE_TOM.toString()))
            .andExpect(jsonPath("$.localDateRequiredTom").value(DEFAULT_LOCAL_DATE_REQUIRED_TOM.toString()))
            .andExpect(jsonPath("$.instantTom").value(DEFAULT_INSTANT_TOM.toString()))
            .andExpect(jsonPath("$.instantRequiredTom").value(DEFAULT_INSTANT_REQUIRED_TOM.toString()))
            .andExpect(jsonPath("$.zonedDateTimeTom").value(sameInstant(DEFAULT_ZONED_DATE_TIME_TOM)))
            .andExpect(jsonPath("$.zonedDateTimeRequiredTom").value(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_TOM)))
            .andExpect(jsonPath("$.localTimeTom").value(DEFAULT_LOCAL_TIME_TOM.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.localTimeRequiredTom").value(DEFAULT_LOCAL_TIME_REQUIRED_TOM.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.durationTom").value(DEFAULT_DURATION_TOM.toString()))
            .andExpect(jsonPath("$.durationRequiredTom").value(DEFAULT_DURATION_REQUIRED_TOM.toString()))
            .andExpect(jsonPath("$.booleanTom").value(DEFAULT_BOOLEAN_TOM))
            .andExpect(jsonPath("$.booleanRequiredTom").value(DEFAULT_BOOLEAN_REQUIRED_TOM))
            .andExpect(jsonPath("$.enumTom").value(DEFAULT_ENUM_TOM.toString()))
            .andExpect(jsonPath("$.enumRequiredTom").value(DEFAULT_ENUM_REQUIRED_TOM.toString()))
            .andExpect(jsonPath("$.uuidTom").value(DEFAULT_UUID_TOM.toString()))
            .andExpect(jsonPath("$.uuidRequiredTom").value(DEFAULT_UUID_REQUIRED_TOM.toString()))
            .andExpect(jsonPath("$.byteImageTomContentType").value(DEFAULT_BYTE_IMAGE_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_TOM)))
            .andExpect(jsonPath("$.byteImageRequiredTomContentType").value(DEFAULT_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageRequiredTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_TOM)))
            .andExpect(jsonPath("$.byteImageMinbytesTomContentType").value(DEFAULT_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMinbytesTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_TOM)))
            .andExpect(jsonPath("$.byteImageMaxbytesTomContentType").value(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMaxbytesTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_TOM)))
            .andExpect(jsonPath("$.byteAnyTomContentType").value(DEFAULT_BYTE_ANY_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_TOM)))
            .andExpect(jsonPath("$.byteAnyRequiredTomContentType").value(DEFAULT_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyRequiredTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_TOM)))
            .andExpect(jsonPath("$.byteAnyMinbytesTomContentType").value(DEFAULT_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMinbytesTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_TOM)))
            .andExpect(jsonPath("$.byteAnyMaxbytesTomContentType").value(DEFAULT_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMaxbytesTom").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_TOM)))
            .andExpect(jsonPath("$.byteTextTom").value(DEFAULT_BYTE_TEXT_TOM))
            .andExpect(jsonPath("$.byteTextRequiredTom").value(DEFAULT_BYTE_TEXT_REQUIRED_TOM));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestEntity() throws Exception {
        // Get the fieldTestEntity
        restFieldTestEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestEntity() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEntity
        FieldTestEntity updatedFieldTestEntity = fieldTestEntityRepository.findById(fieldTestEntity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestEntity are not directly saved in db
        em.detach(updatedFieldTestEntity);
        updatedFieldTestEntity
            .stringTom(UPDATED_STRING_TOM)
            .stringRequiredTom(UPDATED_STRING_REQUIRED_TOM)
            .stringMinlengthTom(UPDATED_STRING_MINLENGTH_TOM)
            .stringMaxlengthTom(UPDATED_STRING_MAXLENGTH_TOM)
            .stringPatternTom(UPDATED_STRING_PATTERN_TOM)
            .numberPatternTom(UPDATED_NUMBER_PATTERN_TOM)
            .numberPatternRequiredTom(UPDATED_NUMBER_PATTERN_REQUIRED_TOM)
            .integerTom(UPDATED_INTEGER_TOM)
            .integerRequiredTom(UPDATED_INTEGER_REQUIRED_TOM)
            .integerMinTom(UPDATED_INTEGER_MIN_TOM)
            .integerMaxTom(UPDATED_INTEGER_MAX_TOM)
            .longTom(UPDATED_LONG_TOM)
            .longRequiredTom(UPDATED_LONG_REQUIRED_TOM)
            .longMinTom(UPDATED_LONG_MIN_TOM)
            .longMaxTom(UPDATED_LONG_MAX_TOM)
            .floatTom(UPDATED_FLOAT_TOM)
            .floatRequiredTom(UPDATED_FLOAT_REQUIRED_TOM)
            .floatMinTom(UPDATED_FLOAT_MIN_TOM)
            .floatMaxTom(UPDATED_FLOAT_MAX_TOM)
            .doubleRequiredTom(UPDATED_DOUBLE_REQUIRED_TOM)
            .doubleMinTom(UPDATED_DOUBLE_MIN_TOM)
            .doubleMaxTom(UPDATED_DOUBLE_MAX_TOM)
            .bigDecimalRequiredTom(UPDATED_BIG_DECIMAL_REQUIRED_TOM)
            .bigDecimalMinTom(UPDATED_BIG_DECIMAL_MIN_TOM)
            .bigDecimalMaxTom(UPDATED_BIG_DECIMAL_MAX_TOM)
            .localDateTom(UPDATED_LOCAL_DATE_TOM)
            .localDateRequiredTom(UPDATED_LOCAL_DATE_REQUIRED_TOM)
            .instantTom(UPDATED_INSTANT_TOM)
            .instantRequiredTom(UPDATED_INSTANT_REQUIRED_TOM)
            .zonedDateTimeTom(UPDATED_ZONED_DATE_TIME_TOM)
            .zonedDateTimeRequiredTom(UPDATED_ZONED_DATE_TIME_REQUIRED_TOM)
            .localTimeTom(UPDATED_LOCAL_TIME_TOM)
            .localTimeRequiredTom(UPDATED_LOCAL_TIME_REQUIRED_TOM)
            .durationTom(UPDATED_DURATION_TOM)
            .durationRequiredTom(UPDATED_DURATION_REQUIRED_TOM)
            .booleanTom(UPDATED_BOOLEAN_TOM)
            .booleanRequiredTom(UPDATED_BOOLEAN_REQUIRED_TOM)
            .enumTom(UPDATED_ENUM_TOM)
            .enumRequiredTom(UPDATED_ENUM_REQUIRED_TOM)
            .uuidTom(UPDATED_UUID_TOM)
            .uuidRequiredTom(UPDATED_UUID_REQUIRED_TOM)
            .byteImageTom(UPDATED_BYTE_IMAGE_TOM)
            .byteImageTomContentType(UPDATED_BYTE_IMAGE_TOM_CONTENT_TYPE)
            .byteImageRequiredTom(UPDATED_BYTE_IMAGE_REQUIRED_TOM)
            .byteImageRequiredTomContentType(UPDATED_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)
            .byteImageMinbytesTom(UPDATED_BYTE_IMAGE_MINBYTES_TOM)
            .byteImageMinbytesTomContentType(UPDATED_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE)
            .byteImageMaxbytesTom(UPDATED_BYTE_IMAGE_MAXBYTES_TOM)
            .byteImageMaxbytesTomContentType(UPDATED_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)
            .byteAnyTom(UPDATED_BYTE_ANY_TOM)
            .byteAnyTomContentType(UPDATED_BYTE_ANY_TOM_CONTENT_TYPE)
            .byteAnyRequiredTom(UPDATED_BYTE_ANY_REQUIRED_TOM)
            .byteAnyRequiredTomContentType(UPDATED_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE)
            .byteAnyMinbytesTom(UPDATED_BYTE_ANY_MINBYTES_TOM)
            .byteAnyMinbytesTomContentType(UPDATED_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)
            .byteAnyMaxbytesTom(UPDATED_BYTE_ANY_MAXBYTES_TOM)
            .byteAnyMaxbytesTomContentType(UPDATED_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE)
            .byteTextTom(UPDATED_BYTE_TEXT_TOM)
            .byteTextRequiredTom(UPDATED_BYTE_TEXT_REQUIRED_TOM);

        restFieldTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestEntityToMatchAllProperties(updatedFieldTestEntity);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEntity using partial update
        FieldTestEntity partialUpdatedFieldTestEntity = new FieldTestEntity();
        partialUpdatedFieldTestEntity.setId(fieldTestEntity.getId());

        partialUpdatedFieldTestEntity
            .stringTom(UPDATED_STRING_TOM)
            .stringRequiredTom(UPDATED_STRING_REQUIRED_TOM)
            .stringMinlengthTom(UPDATED_STRING_MINLENGTH_TOM)
            .stringMaxlengthTom(UPDATED_STRING_MAXLENGTH_TOM)
            .stringPatternTom(UPDATED_STRING_PATTERN_TOM)
            .numberPatternTom(UPDATED_NUMBER_PATTERN_TOM)
            .integerTom(UPDATED_INTEGER_TOM)
            .integerMinTom(UPDATED_INTEGER_MIN_TOM)
            .integerMaxTom(UPDATED_INTEGER_MAX_TOM)
            .longRequiredTom(UPDATED_LONG_REQUIRED_TOM)
            .doubleMinTom(UPDATED_DOUBLE_MIN_TOM)
            .localDateTom(UPDATED_LOCAL_DATE_TOM)
            .localDateRequiredTom(UPDATED_LOCAL_DATE_REQUIRED_TOM)
            .instantTom(UPDATED_INSTANT_TOM)
            .instantRequiredTom(UPDATED_INSTANT_REQUIRED_TOM)
            .zonedDateTimeTom(UPDATED_ZONED_DATE_TIME_TOM)
            .localTimeRequiredTom(UPDATED_LOCAL_TIME_REQUIRED_TOM)
            .durationTom(UPDATED_DURATION_TOM)
            .booleanRequiredTom(UPDATED_BOOLEAN_REQUIRED_TOM)
            .enumTom(UPDATED_ENUM_TOM)
            .byteImageRequiredTom(UPDATED_BYTE_IMAGE_REQUIRED_TOM)
            .byteImageRequiredTomContentType(UPDATED_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)
            .byteImageMaxbytesTom(UPDATED_BYTE_IMAGE_MAXBYTES_TOM)
            .byteImageMaxbytesTomContentType(UPDATED_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)
            .byteAnyTom(UPDATED_BYTE_ANY_TOM)
            .byteAnyTomContentType(UPDATED_BYTE_ANY_TOM_CONTENT_TYPE)
            .byteAnyMinbytesTom(UPDATED_BYTE_ANY_MINBYTES_TOM)
            .byteAnyMinbytesTomContentType(UPDATED_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)
            .byteAnyMaxbytesTom(UPDATED_BYTE_ANY_MAXBYTES_TOM)
            .byteAnyMaxbytesTomContentType(UPDATED_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE);

        restFieldTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestEntity, fieldTestEntity),
            getPersistedFieldTestEntity(fieldTestEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEntity using partial update
        FieldTestEntity partialUpdatedFieldTestEntity = new FieldTestEntity();
        partialUpdatedFieldTestEntity.setId(fieldTestEntity.getId());

        partialUpdatedFieldTestEntity
            .stringTom(UPDATED_STRING_TOM)
            .stringRequiredTom(UPDATED_STRING_REQUIRED_TOM)
            .stringMinlengthTom(UPDATED_STRING_MINLENGTH_TOM)
            .stringMaxlengthTom(UPDATED_STRING_MAXLENGTH_TOM)
            .stringPatternTom(UPDATED_STRING_PATTERN_TOM)
            .numberPatternTom(UPDATED_NUMBER_PATTERN_TOM)
            .numberPatternRequiredTom(UPDATED_NUMBER_PATTERN_REQUIRED_TOM)
            .integerTom(UPDATED_INTEGER_TOM)
            .integerRequiredTom(UPDATED_INTEGER_REQUIRED_TOM)
            .integerMinTom(UPDATED_INTEGER_MIN_TOM)
            .integerMaxTom(UPDATED_INTEGER_MAX_TOM)
            .longTom(UPDATED_LONG_TOM)
            .longRequiredTom(UPDATED_LONG_REQUIRED_TOM)
            .longMinTom(UPDATED_LONG_MIN_TOM)
            .longMaxTom(UPDATED_LONG_MAX_TOM)
            .floatTom(UPDATED_FLOAT_TOM)
            .floatRequiredTom(UPDATED_FLOAT_REQUIRED_TOM)
            .floatMinTom(UPDATED_FLOAT_MIN_TOM)
            .floatMaxTom(UPDATED_FLOAT_MAX_TOM)
            .doubleRequiredTom(UPDATED_DOUBLE_REQUIRED_TOM)
            .doubleMinTom(UPDATED_DOUBLE_MIN_TOM)
            .doubleMaxTom(UPDATED_DOUBLE_MAX_TOM)
            .bigDecimalRequiredTom(UPDATED_BIG_DECIMAL_REQUIRED_TOM)
            .bigDecimalMinTom(UPDATED_BIG_DECIMAL_MIN_TOM)
            .bigDecimalMaxTom(UPDATED_BIG_DECIMAL_MAX_TOM)
            .localDateTom(UPDATED_LOCAL_DATE_TOM)
            .localDateRequiredTom(UPDATED_LOCAL_DATE_REQUIRED_TOM)
            .instantTom(UPDATED_INSTANT_TOM)
            .instantRequiredTom(UPDATED_INSTANT_REQUIRED_TOM)
            .zonedDateTimeTom(UPDATED_ZONED_DATE_TIME_TOM)
            .zonedDateTimeRequiredTom(UPDATED_ZONED_DATE_TIME_REQUIRED_TOM)
            .localTimeTom(UPDATED_LOCAL_TIME_TOM)
            .localTimeRequiredTom(UPDATED_LOCAL_TIME_REQUIRED_TOM)
            .durationTom(UPDATED_DURATION_TOM)
            .durationRequiredTom(UPDATED_DURATION_REQUIRED_TOM)
            .booleanTom(UPDATED_BOOLEAN_TOM)
            .booleanRequiredTom(UPDATED_BOOLEAN_REQUIRED_TOM)
            .enumTom(UPDATED_ENUM_TOM)
            .enumRequiredTom(UPDATED_ENUM_REQUIRED_TOM)
            .uuidTom(UPDATED_UUID_TOM)
            .uuidRequiredTom(UPDATED_UUID_REQUIRED_TOM)
            .byteImageTom(UPDATED_BYTE_IMAGE_TOM)
            .byteImageTomContentType(UPDATED_BYTE_IMAGE_TOM_CONTENT_TYPE)
            .byteImageRequiredTom(UPDATED_BYTE_IMAGE_REQUIRED_TOM)
            .byteImageRequiredTomContentType(UPDATED_BYTE_IMAGE_REQUIRED_TOM_CONTENT_TYPE)
            .byteImageMinbytesTom(UPDATED_BYTE_IMAGE_MINBYTES_TOM)
            .byteImageMinbytesTomContentType(UPDATED_BYTE_IMAGE_MINBYTES_TOM_CONTENT_TYPE)
            .byteImageMaxbytesTom(UPDATED_BYTE_IMAGE_MAXBYTES_TOM)
            .byteImageMaxbytesTomContentType(UPDATED_BYTE_IMAGE_MAXBYTES_TOM_CONTENT_TYPE)
            .byteAnyTom(UPDATED_BYTE_ANY_TOM)
            .byteAnyTomContentType(UPDATED_BYTE_ANY_TOM_CONTENT_TYPE)
            .byteAnyRequiredTom(UPDATED_BYTE_ANY_REQUIRED_TOM)
            .byteAnyRequiredTomContentType(UPDATED_BYTE_ANY_REQUIRED_TOM_CONTENT_TYPE)
            .byteAnyMinbytesTom(UPDATED_BYTE_ANY_MINBYTES_TOM)
            .byteAnyMinbytesTomContentType(UPDATED_BYTE_ANY_MINBYTES_TOM_CONTENT_TYPE)
            .byteAnyMaxbytesTom(UPDATED_BYTE_ANY_MAXBYTES_TOM)
            .byteAnyMaxbytesTomContentType(UPDATED_BYTE_ANY_MAXBYTES_TOM_CONTENT_TYPE)
            .byteTextTom(UPDATED_BYTE_TEXT_TOM)
            .byteTextRequiredTom(UPDATED_BYTE_TEXT_REQUIRED_TOM);

        restFieldTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestEntityUpdatableFieldsEquals(
            partialUpdatedFieldTestEntity,
            getPersistedFieldTestEntity(partialUpdatedFieldTestEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEntityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fieldTestEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestEntity() throws Exception {
        // Initialize the database
        insertedFieldTestEntity = fieldTestEntityRepository.saveAndFlush(fieldTestEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestEntity
        restFieldTestEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestEntityRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected FieldTestEntity getPersistedFieldTestEntity(FieldTestEntity fieldTestEntity) {
        return fieldTestEntityRepository.findById(fieldTestEntity.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTestEntityToMatchAllProperties(FieldTestEntity expectedFieldTestEntity) {
        assertFieldTestEntityAllPropertiesEquals(expectedFieldTestEntity, getPersistedFieldTestEntity(expectedFieldTestEntity));
    }

    protected void assertPersistedFieldTestEntityToMatchUpdatableProperties(FieldTestEntity expectedFieldTestEntity) {
        assertFieldTestEntityAllUpdatablePropertiesEquals(expectedFieldTestEntity, getPersistedFieldTestEntity(expectedFieldTestEntity));
    }
}
