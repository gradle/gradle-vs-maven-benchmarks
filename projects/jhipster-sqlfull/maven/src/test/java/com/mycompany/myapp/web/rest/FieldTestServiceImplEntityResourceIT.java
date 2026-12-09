package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestServiceImplEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestServiceImplEntity;
import com.mycompany.myapp.domain.enumeration.EnumFieldClass;
import com.mycompany.myapp.domain.enumeration.EnumRequiredFieldClass;
import com.mycompany.myapp.repository.FieldTestServiceImplEntityRepository;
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
 * Integration tests for the {@link FieldTestServiceImplEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestServiceImplEntityResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_STRING_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MIKA = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_REQUIRED_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_STRING_REQUIRED_MIKA = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MINLENGTH_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MINLENGTH_MIKA = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MAXLENGTH_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MAXLENGTH_MIKA = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_PATTERN_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_STRING_PATTERN_MIKA = "BBBBBBBBBB";

    private static final Integer DEFAULT_INTEGER_MIKA = 1;
    private static final Integer UPDATED_INTEGER_MIKA = 2;

    private static final Integer DEFAULT_INTEGER_REQUIRED_MIKA = 1;
    private static final Integer UPDATED_INTEGER_REQUIRED_MIKA = 2;

    private static final Integer DEFAULT_INTEGER_MIN_MIKA = 0;
    private static final Integer UPDATED_INTEGER_MIN_MIKA = 1;

    private static final Integer DEFAULT_INTEGER_MAX_MIKA = 100;
    private static final Integer UPDATED_INTEGER_MAX_MIKA = 99;

    private static final Long DEFAULT_LONG_MIKA = 1L;
    private static final Long UPDATED_LONG_MIKA = 2L;

    private static final Long DEFAULT_LONG_REQUIRED_MIKA = 1L;
    private static final Long UPDATED_LONG_REQUIRED_MIKA = 2L;

    private static final Long DEFAULT_LONG_MIN_MIKA = 0L;
    private static final Long UPDATED_LONG_MIN_MIKA = 1L;

    private static final Long DEFAULT_LONG_MAX_MIKA = 100L;
    private static final Long UPDATED_LONG_MAX_MIKA = 99L;

    private static final Float DEFAULT_FLOAT_MIKA = 1F;
    private static final Float UPDATED_FLOAT_MIKA = 2F;

    private static final Float DEFAULT_FLOAT_REQUIRED_MIKA = 1F;
    private static final Float UPDATED_FLOAT_REQUIRED_MIKA = 2F;

    private static final Float DEFAULT_FLOAT_MIN_MIKA = 0F;
    private static final Float UPDATED_FLOAT_MIN_MIKA = 1F;

    private static final Float DEFAULT_FLOAT_MAX_MIKA = 100F;
    private static final Float UPDATED_FLOAT_MAX_MIKA = 99F;

    private static final Double DEFAULT_DOUBLE_REQUIRED_MIKA = 1D;
    private static final Double UPDATED_DOUBLE_REQUIRED_MIKA = 2D;

    private static final Double DEFAULT_DOUBLE_MIN_MIKA = 0D;
    private static final Double UPDATED_DOUBLE_MIN_MIKA = 1D;

    private static final Double DEFAULT_DOUBLE_MAX_MIKA = 100D;
    private static final Double UPDATED_DOUBLE_MAX_MIKA = 99D;

    private static final BigDecimal DEFAULT_BIG_DECIMAL_REQUIRED_MIKA = new BigDecimal(1);
    private static final BigDecimal UPDATED_BIG_DECIMAL_REQUIRED_MIKA = new BigDecimal(2);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MIN_MIKA = new BigDecimal(0);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MIN_MIKA = new BigDecimal(1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MAX_MIKA = new BigDecimal(100);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MAX_MIKA = new BigDecimal(99);

    private static final LocalDate DEFAULT_LOCAL_DATE_MIKA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_MIKA = LocalDate.parse("2023-12-25");

    private static final LocalDate DEFAULT_LOCAL_DATE_REQUIRED_MIKA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_REQUIRED_MIKA = LocalDate.parse("2023-12-25");

    private static final Instant DEFAULT_INSTANT_MIKA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_MIKA = Instant.ofEpochMilli(1703469113582L);

    private static final Instant DEFAULT_INSTANTE_REQUIRED_MIKA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANTE_REQUIRED_MIKA = Instant.ofEpochMilli(1703469113582L);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_MIKA = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_MIKA = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_REQUIRED_MIKA = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(0L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_REQUIRED_MIKA = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final LocalTime DEFAULT_LOCAL_TIME_MIKA = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_MIKA = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_LOCAL_TIME_REQUIRED_MIKA = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_REQUIRED_MIKA = LocalTime.MAX.withNano(0);

    private static final Duration DEFAULT_DURATION_MIKA = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_MIKA = Duration.ofHours(12);

    private static final Duration DEFAULT_DURATION_REQUIRED_MIKA = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_REQUIRED_MIKA = Duration.ofHours(12);

    private static final Boolean DEFAULT_BOOLEAN_MIKA = false;
    private static final Boolean UPDATED_BOOLEAN_MIKA = true;

    private static final Boolean DEFAULT_BOOLEAN_REQUIRED_MIKA = false;
    private static final Boolean UPDATED_BOOLEAN_REQUIRED_MIKA = true;

    private static final EnumFieldClass DEFAULT_ENUM_MIKA = EnumFieldClass.ENUM_VALUE_1;
    private static final EnumFieldClass UPDATED_ENUM_MIKA = EnumFieldClass.ENUM_VALUE_2;

    private static final EnumRequiredFieldClass DEFAULT_ENUM_REQUIRED_MIKA = EnumRequiredFieldClass.ENUM_VALUE_1;
    private static final EnumRequiredFieldClass UPDATED_ENUM_REQUIRED_MIKA = EnumRequiredFieldClass.ENUM_VALUE_2;

    private static final UUID DEFAULT_UUID_MIKA = UUID.randomUUID();
    private static final UUID UPDATED_UUID_MIKA = UUID.randomUUID();

    private static final UUID DEFAULT_UUID_REQUIRED_MIKA = UUID.randomUUID();
    private static final UUID UPDATED_UUID_REQUIRED_MIKA = UUID.randomUUID();

    private static final byte[] DEFAULT_BYTE_IMAGE_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_REQUIRED_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_REQUIRED_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MINBYTES_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MINBYTES_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MAXBYTES_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_REQUIRED_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_REQUIRED_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MINBYTES_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MINBYTES_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MAXBYTES_MIKA = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MAXBYTES_MIKA = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_BYTE_TEXT_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_MIKA = "BBBBBBBBBB";

    private static final String DEFAULT_BYTE_TEXT_REQUIRED_MIKA = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_REQUIRED_MIKA = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-test-service-impl-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestServiceImplEntityRepository fieldTestServiceImplEntityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestServiceImplEntityMockMvc;

    private FieldTestServiceImplEntity fieldTestServiceImplEntity;

    private FieldTestServiceImplEntity insertedFieldTestServiceImplEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestServiceImplEntity createEntity() {
        return new FieldTestServiceImplEntity()
            .stringMika(DEFAULT_STRING_MIKA)
            .stringRequiredMika(DEFAULT_STRING_REQUIRED_MIKA)
            .stringMinlengthMika(DEFAULT_STRING_MINLENGTH_MIKA)
            .stringMaxlengthMika(DEFAULT_STRING_MAXLENGTH_MIKA)
            .stringPatternMika(DEFAULT_STRING_PATTERN_MIKA)
            .integerMika(DEFAULT_INTEGER_MIKA)
            .integerRequiredMika(DEFAULT_INTEGER_REQUIRED_MIKA)
            .integerMinMika(DEFAULT_INTEGER_MIN_MIKA)
            .integerMaxMika(DEFAULT_INTEGER_MAX_MIKA)
            .longMika(DEFAULT_LONG_MIKA)
            .longRequiredMika(DEFAULT_LONG_REQUIRED_MIKA)
            .longMinMika(DEFAULT_LONG_MIN_MIKA)
            .longMaxMika(DEFAULT_LONG_MAX_MIKA)
            .floatMika(DEFAULT_FLOAT_MIKA)
            .floatRequiredMika(DEFAULT_FLOAT_REQUIRED_MIKA)
            .floatMinMika(DEFAULT_FLOAT_MIN_MIKA)
            .floatMaxMika(DEFAULT_FLOAT_MAX_MIKA)
            .doubleRequiredMika(DEFAULT_DOUBLE_REQUIRED_MIKA)
            .doubleMinMika(DEFAULT_DOUBLE_MIN_MIKA)
            .doubleMaxMika(DEFAULT_DOUBLE_MAX_MIKA)
            .bigDecimalRequiredMika(DEFAULT_BIG_DECIMAL_REQUIRED_MIKA)
            .bigDecimalMinMika(DEFAULT_BIG_DECIMAL_MIN_MIKA)
            .bigDecimalMaxMika(DEFAULT_BIG_DECIMAL_MAX_MIKA)
            .localDateMika(DEFAULT_LOCAL_DATE_MIKA)
            .localDateRequiredMika(DEFAULT_LOCAL_DATE_REQUIRED_MIKA)
            .instantMika(DEFAULT_INSTANT_MIKA)
            .instanteRequiredMika(DEFAULT_INSTANTE_REQUIRED_MIKA)
            .zonedDateTimeMika(DEFAULT_ZONED_DATE_TIME_MIKA)
            .zonedDateTimeRequiredMika(DEFAULT_ZONED_DATE_TIME_REQUIRED_MIKA)
            .localTimeMika(DEFAULT_LOCAL_TIME_MIKA)
            .localTimeRequiredMika(DEFAULT_LOCAL_TIME_REQUIRED_MIKA)
            .durationMika(DEFAULT_DURATION_MIKA)
            .durationRequiredMika(DEFAULT_DURATION_REQUIRED_MIKA)
            .booleanMika(DEFAULT_BOOLEAN_MIKA)
            .booleanRequiredMika(DEFAULT_BOOLEAN_REQUIRED_MIKA)
            .enumMika(DEFAULT_ENUM_MIKA)
            .enumRequiredMika(DEFAULT_ENUM_REQUIRED_MIKA)
            .uuidMika(DEFAULT_UUID_MIKA)
            .uuidRequiredMika(DEFAULT_UUID_REQUIRED_MIKA)
            .byteImageMika(DEFAULT_BYTE_IMAGE_MIKA)
            .byteImageMikaContentType(DEFAULT_BYTE_IMAGE_MIKA_CONTENT_TYPE)
            .byteImageRequiredMika(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA)
            .byteImageRequiredMikaContentType(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE)
            .byteImageMinbytesMika(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA)
            .byteImageMinbytesMikaContentType(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)
            .byteImageMaxbytesMika(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA)
            .byteImageMaxbytesMikaContentType(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMika(DEFAULT_BYTE_ANY_MIKA)
            .byteAnyMikaContentType(DEFAULT_BYTE_ANY_MIKA_CONTENT_TYPE)
            .byteAnyRequiredMika(DEFAULT_BYTE_ANY_REQUIRED_MIKA)
            .byteAnyRequiredMikaContentType(DEFAULT_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)
            .byteAnyMinbytesMika(DEFAULT_BYTE_ANY_MINBYTES_MIKA)
            .byteAnyMinbytesMikaContentType(DEFAULT_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMaxbytesMika(DEFAULT_BYTE_ANY_MAXBYTES_MIKA)
            .byteAnyMaxbytesMikaContentType(DEFAULT_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteTextMika(DEFAULT_BYTE_TEXT_MIKA)
            .byteTextRequiredMika(DEFAULT_BYTE_TEXT_REQUIRED_MIKA);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestServiceImplEntity createUpdatedEntity() {
        return new FieldTestServiceImplEntity()
            .stringMika(UPDATED_STRING_MIKA)
            .stringRequiredMika(UPDATED_STRING_REQUIRED_MIKA)
            .stringMinlengthMika(UPDATED_STRING_MINLENGTH_MIKA)
            .stringMaxlengthMika(UPDATED_STRING_MAXLENGTH_MIKA)
            .stringPatternMika(UPDATED_STRING_PATTERN_MIKA)
            .integerMika(UPDATED_INTEGER_MIKA)
            .integerRequiredMika(UPDATED_INTEGER_REQUIRED_MIKA)
            .integerMinMika(UPDATED_INTEGER_MIN_MIKA)
            .integerMaxMika(UPDATED_INTEGER_MAX_MIKA)
            .longMika(UPDATED_LONG_MIKA)
            .longRequiredMika(UPDATED_LONG_REQUIRED_MIKA)
            .longMinMika(UPDATED_LONG_MIN_MIKA)
            .longMaxMika(UPDATED_LONG_MAX_MIKA)
            .floatMika(UPDATED_FLOAT_MIKA)
            .floatRequiredMika(UPDATED_FLOAT_REQUIRED_MIKA)
            .floatMinMika(UPDATED_FLOAT_MIN_MIKA)
            .floatMaxMika(UPDATED_FLOAT_MAX_MIKA)
            .doubleRequiredMika(UPDATED_DOUBLE_REQUIRED_MIKA)
            .doubleMinMika(UPDATED_DOUBLE_MIN_MIKA)
            .doubleMaxMika(UPDATED_DOUBLE_MAX_MIKA)
            .bigDecimalRequiredMika(UPDATED_BIG_DECIMAL_REQUIRED_MIKA)
            .bigDecimalMinMika(UPDATED_BIG_DECIMAL_MIN_MIKA)
            .bigDecimalMaxMika(UPDATED_BIG_DECIMAL_MAX_MIKA)
            .localDateMika(UPDATED_LOCAL_DATE_MIKA)
            .localDateRequiredMika(UPDATED_LOCAL_DATE_REQUIRED_MIKA)
            .instantMika(UPDATED_INSTANT_MIKA)
            .instanteRequiredMika(UPDATED_INSTANTE_REQUIRED_MIKA)
            .zonedDateTimeMika(UPDATED_ZONED_DATE_TIME_MIKA)
            .zonedDateTimeRequiredMika(UPDATED_ZONED_DATE_TIME_REQUIRED_MIKA)
            .localTimeMika(UPDATED_LOCAL_TIME_MIKA)
            .localTimeRequiredMika(UPDATED_LOCAL_TIME_REQUIRED_MIKA)
            .durationMika(UPDATED_DURATION_MIKA)
            .durationRequiredMika(UPDATED_DURATION_REQUIRED_MIKA)
            .booleanMika(UPDATED_BOOLEAN_MIKA)
            .booleanRequiredMika(UPDATED_BOOLEAN_REQUIRED_MIKA)
            .enumMika(UPDATED_ENUM_MIKA)
            .enumRequiredMika(UPDATED_ENUM_REQUIRED_MIKA)
            .uuidMika(UPDATED_UUID_MIKA)
            .uuidRequiredMika(UPDATED_UUID_REQUIRED_MIKA)
            .byteImageMika(UPDATED_BYTE_IMAGE_MIKA)
            .byteImageMikaContentType(UPDATED_BYTE_IMAGE_MIKA_CONTENT_TYPE)
            .byteImageRequiredMika(UPDATED_BYTE_IMAGE_REQUIRED_MIKA)
            .byteImageRequiredMikaContentType(UPDATED_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE)
            .byteImageMinbytesMika(UPDATED_BYTE_IMAGE_MINBYTES_MIKA)
            .byteImageMinbytesMikaContentType(UPDATED_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)
            .byteImageMaxbytesMika(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA)
            .byteImageMaxbytesMikaContentType(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMika(UPDATED_BYTE_ANY_MIKA)
            .byteAnyMikaContentType(UPDATED_BYTE_ANY_MIKA_CONTENT_TYPE)
            .byteAnyRequiredMika(UPDATED_BYTE_ANY_REQUIRED_MIKA)
            .byteAnyRequiredMikaContentType(UPDATED_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)
            .byteAnyMinbytesMika(UPDATED_BYTE_ANY_MINBYTES_MIKA)
            .byteAnyMinbytesMikaContentType(UPDATED_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMaxbytesMika(UPDATED_BYTE_ANY_MAXBYTES_MIKA)
            .byteAnyMaxbytesMikaContentType(UPDATED_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteTextMika(UPDATED_BYTE_TEXT_MIKA)
            .byteTextRequiredMika(UPDATED_BYTE_TEXT_REQUIRED_MIKA);
    }

    @BeforeEach
    void initTest() {
        fieldTestServiceImplEntity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestServiceImplEntity != null) {
            fieldTestServiceImplEntityRepository.delete(insertedFieldTestServiceImplEntity);
            insertedFieldTestServiceImplEntity = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestServiceImplEntity
        var returnedFieldTestServiceImplEntity = om.readValue(
            restFieldTestServiceImplEntityMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestServiceImplEntity.class
        );

        // Validate the FieldTestServiceImplEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestServiceImplEntityUpdatableFieldsEquals(
            returnedFieldTestServiceImplEntity,
            getPersistedFieldTestServiceImplEntity(returnedFieldTestServiceImplEntity)
        );

        insertedFieldTestServiceImplEntity = returnedFieldTestServiceImplEntity;
    }

    @Test
    @Transactional
    void createFieldTestServiceImplEntityWithExistingId() throws Exception {
        // Create the FieldTestServiceImplEntity with an existing ID
        fieldTestServiceImplEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStringRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setStringRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIntegerRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setIntegerRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLongRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setLongRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFloatRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setFloatRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoubleRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setDoubleRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBigDecimalRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setBigDecimalRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalDateRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setLocalDateRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstanteRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setInstanteRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkZonedDateTimeRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setZonedDateTimeRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalTimeRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setLocalTimeRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setDurationRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBooleanRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setBooleanRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnumRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setEnumRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUuidRequiredMikaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceImplEntity.setUuidRequiredMika(null);

        // Create the FieldTestServiceImplEntity, which fails.

        restFieldTestServiceImplEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTestServiceImplEntities() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        // Get all the fieldTestServiceImplEntityList
        restFieldTestServiceImplEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestServiceImplEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringMika").value(hasItem(DEFAULT_STRING_MIKA)))
            .andExpect(jsonPath("$.[*].stringRequiredMika").value(hasItem(DEFAULT_STRING_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.[*].stringMinlengthMika").value(hasItem(DEFAULT_STRING_MINLENGTH_MIKA)))
            .andExpect(jsonPath("$.[*].stringMaxlengthMika").value(hasItem(DEFAULT_STRING_MAXLENGTH_MIKA)))
            .andExpect(jsonPath("$.[*].stringPatternMika").value(hasItem(DEFAULT_STRING_PATTERN_MIKA)))
            .andExpect(jsonPath("$.[*].integerMika").value(hasItem(DEFAULT_INTEGER_MIKA)))
            .andExpect(jsonPath("$.[*].integerRequiredMika").value(hasItem(DEFAULT_INTEGER_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.[*].integerMinMika").value(hasItem(DEFAULT_INTEGER_MIN_MIKA)))
            .andExpect(jsonPath("$.[*].integerMaxMika").value(hasItem(DEFAULT_INTEGER_MAX_MIKA)))
            .andExpect(jsonPath("$.[*].longMika").value(hasItem(DEFAULT_LONG_MIKA.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredMika").value(hasItem(DEFAULT_LONG_REQUIRED_MIKA.intValue())))
            .andExpect(jsonPath("$.[*].longMinMika").value(hasItem(DEFAULT_LONG_MIN_MIKA.intValue())))
            .andExpect(jsonPath("$.[*].longMaxMika").value(hasItem(DEFAULT_LONG_MAX_MIKA.intValue())))
            .andExpect(jsonPath("$.[*].floatMika").value(hasItem(DEFAULT_FLOAT_MIKA.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredMika").value(hasItem(DEFAULT_FLOAT_REQUIRED_MIKA.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinMika").value(hasItem(DEFAULT_FLOAT_MIN_MIKA.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxMika").value(hasItem(DEFAULT_FLOAT_MAX_MIKA.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredMika").value(hasItem(DEFAULT_DOUBLE_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.[*].doubleMinMika").value(hasItem(DEFAULT_DOUBLE_MIN_MIKA)))
            .andExpect(jsonPath("$.[*].doubleMaxMika").value(hasItem(DEFAULT_DOUBLE_MAX_MIKA)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredMika").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_MIKA))))
            .andExpect(jsonPath("$.[*].bigDecimalMinMika").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_MIKA))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxMika").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_MIKA))))
            .andExpect(jsonPath("$.[*].localDateMika").value(hasItem(DEFAULT_LOCAL_DATE_MIKA.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredMika").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_MIKA.toString())))
            .andExpect(jsonPath("$.[*].instantMika").value(hasItem(DEFAULT_INSTANT_MIKA.toString())))
            .andExpect(jsonPath("$.[*].instanteRequiredMika").value(hasItem(DEFAULT_INSTANTE_REQUIRED_MIKA.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeMika").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_MIKA))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredMika").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_MIKA))))
            .andExpect(jsonPath("$.[*].localTimeMika").value(hasItem(DEFAULT_LOCAL_TIME_MIKA.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredMika").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_MIKA.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationMika").value(hasItem(DEFAULT_DURATION_MIKA.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredMika").value(hasItem(DEFAULT_DURATION_REQUIRED_MIKA.toString())))
            .andExpect(jsonPath("$.[*].booleanMika").value(hasItem(DEFAULT_BOOLEAN_MIKA)))
            .andExpect(jsonPath("$.[*].booleanRequiredMika").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.[*].enumMika").value(hasItem(DEFAULT_ENUM_MIKA.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredMika").value(hasItem(DEFAULT_ENUM_REQUIRED_MIKA.toString())))
            .andExpect(jsonPath("$.[*].uuidMika").value(hasItem(DEFAULT_UUID_MIKA.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredMika").value(hasItem(DEFAULT_UUID_REQUIRED_MIKA.toString())))
            .andExpect(jsonPath("$.[*].byteImageMikaContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MIKA_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MIKA))))
            .andExpect(jsonPath("$.[*].byteImageRequiredMikaContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesMikaContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesMikaContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMikaContentType").value(hasItem(DEFAULT_BYTE_ANY_MIKA_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MIKA))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredMikaContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesMikaContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesMikaContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesMika").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_MIKA)))
            )
            .andExpect(jsonPath("$.[*].byteTextMika").value(hasItem(DEFAULT_BYTE_TEXT_MIKA)))
            .andExpect(jsonPath("$.[*].byteTextRequiredMika").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_MIKA)));
    }

    @Test
    @Transactional
    void getFieldTestServiceImplEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        // Get the fieldTestServiceImplEntity
        restFieldTestServiceImplEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestServiceImplEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestServiceImplEntity.getId().intValue()))
            .andExpect(jsonPath("$.stringMika").value(DEFAULT_STRING_MIKA))
            .andExpect(jsonPath("$.stringRequiredMika").value(DEFAULT_STRING_REQUIRED_MIKA))
            .andExpect(jsonPath("$.stringMinlengthMika").value(DEFAULT_STRING_MINLENGTH_MIKA))
            .andExpect(jsonPath("$.stringMaxlengthMika").value(DEFAULT_STRING_MAXLENGTH_MIKA))
            .andExpect(jsonPath("$.stringPatternMika").value(DEFAULT_STRING_PATTERN_MIKA))
            .andExpect(jsonPath("$.integerMika").value(DEFAULT_INTEGER_MIKA))
            .andExpect(jsonPath("$.integerRequiredMika").value(DEFAULT_INTEGER_REQUIRED_MIKA))
            .andExpect(jsonPath("$.integerMinMika").value(DEFAULT_INTEGER_MIN_MIKA))
            .andExpect(jsonPath("$.integerMaxMika").value(DEFAULT_INTEGER_MAX_MIKA))
            .andExpect(jsonPath("$.longMika").value(DEFAULT_LONG_MIKA.intValue()))
            .andExpect(jsonPath("$.longRequiredMika").value(DEFAULT_LONG_REQUIRED_MIKA.intValue()))
            .andExpect(jsonPath("$.longMinMika").value(DEFAULT_LONG_MIN_MIKA.intValue()))
            .andExpect(jsonPath("$.longMaxMika").value(DEFAULT_LONG_MAX_MIKA.intValue()))
            .andExpect(jsonPath("$.floatMika").value(DEFAULT_FLOAT_MIKA.doubleValue()))
            .andExpect(jsonPath("$.floatRequiredMika").value(DEFAULT_FLOAT_REQUIRED_MIKA.doubleValue()))
            .andExpect(jsonPath("$.floatMinMika").value(DEFAULT_FLOAT_MIN_MIKA.doubleValue()))
            .andExpect(jsonPath("$.floatMaxMika").value(DEFAULT_FLOAT_MAX_MIKA.doubleValue()))
            .andExpect(jsonPath("$.doubleRequiredMika").value(DEFAULT_DOUBLE_REQUIRED_MIKA))
            .andExpect(jsonPath("$.doubleMinMika").value(DEFAULT_DOUBLE_MIN_MIKA))
            .andExpect(jsonPath("$.doubleMaxMika").value(DEFAULT_DOUBLE_MAX_MIKA))
            .andExpect(jsonPath("$.bigDecimalRequiredMika").value(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.bigDecimalMinMika").value(sameNumber(DEFAULT_BIG_DECIMAL_MIN_MIKA)))
            .andExpect(jsonPath("$.bigDecimalMaxMika").value(sameNumber(DEFAULT_BIG_DECIMAL_MAX_MIKA)))
            .andExpect(jsonPath("$.localDateMika").value(DEFAULT_LOCAL_DATE_MIKA.toString()))
            .andExpect(jsonPath("$.localDateRequiredMika").value(DEFAULT_LOCAL_DATE_REQUIRED_MIKA.toString()))
            .andExpect(jsonPath("$.instantMika").value(DEFAULT_INSTANT_MIKA.toString()))
            .andExpect(jsonPath("$.instanteRequiredMika").value(DEFAULT_INSTANTE_REQUIRED_MIKA.toString()))
            .andExpect(jsonPath("$.zonedDateTimeMika").value(sameInstant(DEFAULT_ZONED_DATE_TIME_MIKA)))
            .andExpect(jsonPath("$.zonedDateTimeRequiredMika").value(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.localTimeMika").value(DEFAULT_LOCAL_TIME_MIKA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.localTimeRequiredMika").value(DEFAULT_LOCAL_TIME_REQUIRED_MIKA.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.durationMika").value(DEFAULT_DURATION_MIKA.toString()))
            .andExpect(jsonPath("$.durationRequiredMika").value(DEFAULT_DURATION_REQUIRED_MIKA.toString()))
            .andExpect(jsonPath("$.booleanMika").value(DEFAULT_BOOLEAN_MIKA))
            .andExpect(jsonPath("$.booleanRequiredMika").value(DEFAULT_BOOLEAN_REQUIRED_MIKA))
            .andExpect(jsonPath("$.enumMika").value(DEFAULT_ENUM_MIKA.toString()))
            .andExpect(jsonPath("$.enumRequiredMika").value(DEFAULT_ENUM_REQUIRED_MIKA.toString()))
            .andExpect(jsonPath("$.uuidMika").value(DEFAULT_UUID_MIKA.toString()))
            .andExpect(jsonPath("$.uuidRequiredMika").value(DEFAULT_UUID_REQUIRED_MIKA.toString()))
            .andExpect(jsonPath("$.byteImageMikaContentType").value(DEFAULT_BYTE_IMAGE_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MIKA)))
            .andExpect(jsonPath("$.byteImageRequiredMikaContentType").value(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageRequiredMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.byteImageMinbytesMikaContentType").value(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMinbytesMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_MIKA)))
            .andExpect(jsonPath("$.byteImageMaxbytesMikaContentType").value(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMaxbytesMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_MIKA)))
            .andExpect(jsonPath("$.byteAnyMikaContentType").value(DEFAULT_BYTE_ANY_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MIKA)))
            .andExpect(jsonPath("$.byteAnyRequiredMikaContentType").value(DEFAULT_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyRequiredMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_MIKA)))
            .andExpect(jsonPath("$.byteAnyMinbytesMikaContentType").value(DEFAULT_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMinbytesMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_MIKA)))
            .andExpect(jsonPath("$.byteAnyMaxbytesMikaContentType").value(DEFAULT_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMaxbytesMika").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_MIKA)))
            .andExpect(jsonPath("$.byteTextMika").value(DEFAULT_BYTE_TEXT_MIKA))
            .andExpect(jsonPath("$.byteTextRequiredMika").value(DEFAULT_BYTE_TEXT_REQUIRED_MIKA));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestServiceImplEntity() throws Exception {
        // Get the fieldTestServiceImplEntity
        restFieldTestServiceImplEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestServiceImplEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceImplEntity
        FieldTestServiceImplEntity updatedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository
            .findById(fieldTestServiceImplEntity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestServiceImplEntity are not directly saved in db
        em.detach(updatedFieldTestServiceImplEntity);
        updatedFieldTestServiceImplEntity
            .stringMika(UPDATED_STRING_MIKA)
            .stringRequiredMika(UPDATED_STRING_REQUIRED_MIKA)
            .stringMinlengthMika(UPDATED_STRING_MINLENGTH_MIKA)
            .stringMaxlengthMika(UPDATED_STRING_MAXLENGTH_MIKA)
            .stringPatternMika(UPDATED_STRING_PATTERN_MIKA)
            .integerMika(UPDATED_INTEGER_MIKA)
            .integerRequiredMika(UPDATED_INTEGER_REQUIRED_MIKA)
            .integerMinMika(UPDATED_INTEGER_MIN_MIKA)
            .integerMaxMika(UPDATED_INTEGER_MAX_MIKA)
            .longMika(UPDATED_LONG_MIKA)
            .longRequiredMika(UPDATED_LONG_REQUIRED_MIKA)
            .longMinMika(UPDATED_LONG_MIN_MIKA)
            .longMaxMika(UPDATED_LONG_MAX_MIKA)
            .floatMika(UPDATED_FLOAT_MIKA)
            .floatRequiredMika(UPDATED_FLOAT_REQUIRED_MIKA)
            .floatMinMika(UPDATED_FLOAT_MIN_MIKA)
            .floatMaxMika(UPDATED_FLOAT_MAX_MIKA)
            .doubleRequiredMika(UPDATED_DOUBLE_REQUIRED_MIKA)
            .doubleMinMika(UPDATED_DOUBLE_MIN_MIKA)
            .doubleMaxMika(UPDATED_DOUBLE_MAX_MIKA)
            .bigDecimalRequiredMika(UPDATED_BIG_DECIMAL_REQUIRED_MIKA)
            .bigDecimalMinMika(UPDATED_BIG_DECIMAL_MIN_MIKA)
            .bigDecimalMaxMika(UPDATED_BIG_DECIMAL_MAX_MIKA)
            .localDateMika(UPDATED_LOCAL_DATE_MIKA)
            .localDateRequiredMika(UPDATED_LOCAL_DATE_REQUIRED_MIKA)
            .instantMika(UPDATED_INSTANT_MIKA)
            .instanteRequiredMika(UPDATED_INSTANTE_REQUIRED_MIKA)
            .zonedDateTimeMika(UPDATED_ZONED_DATE_TIME_MIKA)
            .zonedDateTimeRequiredMika(UPDATED_ZONED_DATE_TIME_REQUIRED_MIKA)
            .localTimeMika(UPDATED_LOCAL_TIME_MIKA)
            .localTimeRequiredMika(UPDATED_LOCAL_TIME_REQUIRED_MIKA)
            .durationMika(UPDATED_DURATION_MIKA)
            .durationRequiredMika(UPDATED_DURATION_REQUIRED_MIKA)
            .booleanMika(UPDATED_BOOLEAN_MIKA)
            .booleanRequiredMika(UPDATED_BOOLEAN_REQUIRED_MIKA)
            .enumMika(UPDATED_ENUM_MIKA)
            .enumRequiredMika(UPDATED_ENUM_REQUIRED_MIKA)
            .uuidMika(UPDATED_UUID_MIKA)
            .uuidRequiredMika(UPDATED_UUID_REQUIRED_MIKA)
            .byteImageMika(UPDATED_BYTE_IMAGE_MIKA)
            .byteImageMikaContentType(UPDATED_BYTE_IMAGE_MIKA_CONTENT_TYPE)
            .byteImageRequiredMika(UPDATED_BYTE_IMAGE_REQUIRED_MIKA)
            .byteImageRequiredMikaContentType(UPDATED_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE)
            .byteImageMinbytesMika(UPDATED_BYTE_IMAGE_MINBYTES_MIKA)
            .byteImageMinbytesMikaContentType(UPDATED_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)
            .byteImageMaxbytesMika(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA)
            .byteImageMaxbytesMikaContentType(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMika(UPDATED_BYTE_ANY_MIKA)
            .byteAnyMikaContentType(UPDATED_BYTE_ANY_MIKA_CONTENT_TYPE)
            .byteAnyRequiredMika(UPDATED_BYTE_ANY_REQUIRED_MIKA)
            .byteAnyRequiredMikaContentType(UPDATED_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)
            .byteAnyMinbytesMika(UPDATED_BYTE_ANY_MINBYTES_MIKA)
            .byteAnyMinbytesMikaContentType(UPDATED_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMaxbytesMika(UPDATED_BYTE_ANY_MAXBYTES_MIKA)
            .byteAnyMaxbytesMikaContentType(UPDATED_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteTextMika(UPDATED_BYTE_TEXT_MIKA)
            .byteTextRequiredMika(UPDATED_BYTE_TEXT_REQUIRED_MIKA);

        restFieldTestServiceImplEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestServiceImplEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestServiceImplEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestServiceImplEntityToMatchAllProperties(updatedFieldTestServiceImplEntity);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestServiceImplEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceImplEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceImplEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestServiceImplEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestServiceImplEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceImplEntity using partial update
        FieldTestServiceImplEntity partialUpdatedFieldTestServiceImplEntity = new FieldTestServiceImplEntity();
        partialUpdatedFieldTestServiceImplEntity.setId(fieldTestServiceImplEntity.getId());

        partialUpdatedFieldTestServiceImplEntity
            .stringMinlengthMika(UPDATED_STRING_MINLENGTH_MIKA)
            .stringMaxlengthMika(UPDATED_STRING_MAXLENGTH_MIKA)
            .integerMaxMika(UPDATED_INTEGER_MAX_MIKA)
            .longMika(UPDATED_LONG_MIKA)
            .longMinMika(UPDATED_LONG_MIN_MIKA)
            .longMaxMika(UPDATED_LONG_MAX_MIKA)
            .doubleMinMika(UPDATED_DOUBLE_MIN_MIKA)
            .doubleMaxMika(UPDATED_DOUBLE_MAX_MIKA)
            .bigDecimalRequiredMika(UPDATED_BIG_DECIMAL_REQUIRED_MIKA)
            .bigDecimalMaxMika(UPDATED_BIG_DECIMAL_MAX_MIKA)
            .localDateMika(UPDATED_LOCAL_DATE_MIKA)
            .localDateRequiredMika(UPDATED_LOCAL_DATE_REQUIRED_MIKA)
            .instantMika(UPDATED_INSTANT_MIKA)
            .instanteRequiredMika(UPDATED_INSTANTE_REQUIRED_MIKA)
            .zonedDateTimeMika(UPDATED_ZONED_DATE_TIME_MIKA)
            .zonedDateTimeRequiredMika(UPDATED_ZONED_DATE_TIME_REQUIRED_MIKA)
            .durationMika(UPDATED_DURATION_MIKA)
            .booleanMika(UPDATED_BOOLEAN_MIKA)
            .enumMika(UPDATED_ENUM_MIKA)
            .enumRequiredMika(UPDATED_ENUM_REQUIRED_MIKA)
            .uuidRequiredMika(UPDATED_UUID_REQUIRED_MIKA)
            .byteImageMinbytesMika(UPDATED_BYTE_IMAGE_MINBYTES_MIKA)
            .byteImageMinbytesMikaContentType(UPDATED_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)
            .byteImageMaxbytesMika(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA)
            .byteImageMaxbytesMikaContentType(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMika(UPDATED_BYTE_ANY_MIKA)
            .byteAnyMikaContentType(UPDATED_BYTE_ANY_MIKA_CONTENT_TYPE)
            .byteAnyRequiredMika(UPDATED_BYTE_ANY_REQUIRED_MIKA)
            .byteAnyRequiredMikaContentType(UPDATED_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)
            .byteAnyMinbytesMika(UPDATED_BYTE_ANY_MINBYTES_MIKA)
            .byteAnyMinbytesMikaContentType(UPDATED_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMaxbytesMika(UPDATED_BYTE_ANY_MAXBYTES_MIKA)
            .byteAnyMaxbytesMikaContentType(UPDATED_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE);

        restFieldTestServiceImplEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestServiceImplEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestServiceImplEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceImplEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestServiceImplEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestServiceImplEntity, fieldTestServiceImplEntity),
            getPersistedFieldTestServiceImplEntity(fieldTestServiceImplEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestServiceImplEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceImplEntity using partial update
        FieldTestServiceImplEntity partialUpdatedFieldTestServiceImplEntity = new FieldTestServiceImplEntity();
        partialUpdatedFieldTestServiceImplEntity.setId(fieldTestServiceImplEntity.getId());

        partialUpdatedFieldTestServiceImplEntity
            .stringMika(UPDATED_STRING_MIKA)
            .stringRequiredMika(UPDATED_STRING_REQUIRED_MIKA)
            .stringMinlengthMika(UPDATED_STRING_MINLENGTH_MIKA)
            .stringMaxlengthMika(UPDATED_STRING_MAXLENGTH_MIKA)
            .stringPatternMika(UPDATED_STRING_PATTERN_MIKA)
            .integerMika(UPDATED_INTEGER_MIKA)
            .integerRequiredMika(UPDATED_INTEGER_REQUIRED_MIKA)
            .integerMinMika(UPDATED_INTEGER_MIN_MIKA)
            .integerMaxMika(UPDATED_INTEGER_MAX_MIKA)
            .longMika(UPDATED_LONG_MIKA)
            .longRequiredMika(UPDATED_LONG_REQUIRED_MIKA)
            .longMinMika(UPDATED_LONG_MIN_MIKA)
            .longMaxMika(UPDATED_LONG_MAX_MIKA)
            .floatMika(UPDATED_FLOAT_MIKA)
            .floatRequiredMika(UPDATED_FLOAT_REQUIRED_MIKA)
            .floatMinMika(UPDATED_FLOAT_MIN_MIKA)
            .floatMaxMika(UPDATED_FLOAT_MAX_MIKA)
            .doubleRequiredMika(UPDATED_DOUBLE_REQUIRED_MIKA)
            .doubleMinMika(UPDATED_DOUBLE_MIN_MIKA)
            .doubleMaxMika(UPDATED_DOUBLE_MAX_MIKA)
            .bigDecimalRequiredMika(UPDATED_BIG_DECIMAL_REQUIRED_MIKA)
            .bigDecimalMinMika(UPDATED_BIG_DECIMAL_MIN_MIKA)
            .bigDecimalMaxMika(UPDATED_BIG_DECIMAL_MAX_MIKA)
            .localDateMika(UPDATED_LOCAL_DATE_MIKA)
            .localDateRequiredMika(UPDATED_LOCAL_DATE_REQUIRED_MIKA)
            .instantMika(UPDATED_INSTANT_MIKA)
            .instanteRequiredMika(UPDATED_INSTANTE_REQUIRED_MIKA)
            .zonedDateTimeMika(UPDATED_ZONED_DATE_TIME_MIKA)
            .zonedDateTimeRequiredMika(UPDATED_ZONED_DATE_TIME_REQUIRED_MIKA)
            .localTimeMika(UPDATED_LOCAL_TIME_MIKA)
            .localTimeRequiredMika(UPDATED_LOCAL_TIME_REQUIRED_MIKA)
            .durationMika(UPDATED_DURATION_MIKA)
            .durationRequiredMika(UPDATED_DURATION_REQUIRED_MIKA)
            .booleanMika(UPDATED_BOOLEAN_MIKA)
            .booleanRequiredMika(UPDATED_BOOLEAN_REQUIRED_MIKA)
            .enumMika(UPDATED_ENUM_MIKA)
            .enumRequiredMika(UPDATED_ENUM_REQUIRED_MIKA)
            .uuidMika(UPDATED_UUID_MIKA)
            .uuidRequiredMika(UPDATED_UUID_REQUIRED_MIKA)
            .byteImageMika(UPDATED_BYTE_IMAGE_MIKA)
            .byteImageMikaContentType(UPDATED_BYTE_IMAGE_MIKA_CONTENT_TYPE)
            .byteImageRequiredMika(UPDATED_BYTE_IMAGE_REQUIRED_MIKA)
            .byteImageRequiredMikaContentType(UPDATED_BYTE_IMAGE_REQUIRED_MIKA_CONTENT_TYPE)
            .byteImageMinbytesMika(UPDATED_BYTE_IMAGE_MINBYTES_MIKA)
            .byteImageMinbytesMikaContentType(UPDATED_BYTE_IMAGE_MINBYTES_MIKA_CONTENT_TYPE)
            .byteImageMaxbytesMika(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA)
            .byteImageMaxbytesMikaContentType(UPDATED_BYTE_IMAGE_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMika(UPDATED_BYTE_ANY_MIKA)
            .byteAnyMikaContentType(UPDATED_BYTE_ANY_MIKA_CONTENT_TYPE)
            .byteAnyRequiredMika(UPDATED_BYTE_ANY_REQUIRED_MIKA)
            .byteAnyRequiredMikaContentType(UPDATED_BYTE_ANY_REQUIRED_MIKA_CONTENT_TYPE)
            .byteAnyMinbytesMika(UPDATED_BYTE_ANY_MINBYTES_MIKA)
            .byteAnyMinbytesMikaContentType(UPDATED_BYTE_ANY_MINBYTES_MIKA_CONTENT_TYPE)
            .byteAnyMaxbytesMika(UPDATED_BYTE_ANY_MAXBYTES_MIKA)
            .byteAnyMaxbytesMikaContentType(UPDATED_BYTE_ANY_MAXBYTES_MIKA_CONTENT_TYPE)
            .byteTextMika(UPDATED_BYTE_TEXT_MIKA)
            .byteTextRequiredMika(UPDATED_BYTE_TEXT_REQUIRED_MIKA);

        restFieldTestServiceImplEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestServiceImplEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestServiceImplEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceImplEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestServiceImplEntityUpdatableFieldsEquals(
            partialUpdatedFieldTestServiceImplEntity,
            getPersistedFieldTestServiceImplEntity(partialUpdatedFieldTestServiceImplEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestServiceImplEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestServiceImplEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestServiceImplEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestServiceImplEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceImplEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceImplEntityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fieldTestServiceImplEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestServiceImplEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestServiceImplEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceImplEntity = fieldTestServiceImplEntityRepository.saveAndFlush(fieldTestServiceImplEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestServiceImplEntity
        restFieldTestServiceImplEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestServiceImplEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestServiceImplEntityRepository.count();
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

    protected FieldTestServiceImplEntity getPersistedFieldTestServiceImplEntity(FieldTestServiceImplEntity fieldTestServiceImplEntity) {
        return fieldTestServiceImplEntityRepository.findById(fieldTestServiceImplEntity.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTestServiceImplEntityToMatchAllProperties(
        FieldTestServiceImplEntity expectedFieldTestServiceImplEntity
    ) {
        assertFieldTestServiceImplEntityAllPropertiesEquals(
            expectedFieldTestServiceImplEntity,
            getPersistedFieldTestServiceImplEntity(expectedFieldTestServiceImplEntity)
        );
    }

    protected void assertPersistedFieldTestServiceImplEntityToMatchUpdatableProperties(
        FieldTestServiceImplEntity expectedFieldTestServiceImplEntity
    ) {
        assertFieldTestServiceImplEntityAllUpdatablePropertiesEquals(
            expectedFieldTestServiceImplEntity,
            getPersistedFieldTestServiceImplEntity(expectedFieldTestServiceImplEntity)
        );
    }
}
