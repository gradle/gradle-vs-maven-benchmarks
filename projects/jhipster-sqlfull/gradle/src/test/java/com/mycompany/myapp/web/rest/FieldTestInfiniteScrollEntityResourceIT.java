package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestInfiniteScrollEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestInfiniteScrollEntity;
import com.mycompany.myapp.domain.enumeration.EnumFieldClass;
import com.mycompany.myapp.domain.enumeration.EnumRequiredFieldClass;
import com.mycompany.myapp.repository.FieldTestInfiniteScrollEntityRepository;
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
 * Integration tests for the {@link FieldTestInfiniteScrollEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestInfiniteScrollEntityResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_STRING_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_STRING_HUGO = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_REQUIRED_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_STRING_REQUIRED_HUGO = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MINLENGTH_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MINLENGTH_HUGO = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MAXLENGTH_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MAXLENGTH_HUGO = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_PATTERN_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_STRING_PATTERN_HUGO = "BBBBBBBBBB";

    private static final Integer DEFAULT_INTEGER_HUGO = 1;
    private static final Integer UPDATED_INTEGER_HUGO = 2;

    private static final Integer DEFAULT_INTEGER_REQUIRED_HUGO = 1;
    private static final Integer UPDATED_INTEGER_REQUIRED_HUGO = 2;

    private static final Integer DEFAULT_INTEGER_MIN_HUGO = 0;
    private static final Integer UPDATED_INTEGER_MIN_HUGO = 1;

    private static final Integer DEFAULT_INTEGER_MAX_HUGO = 100;
    private static final Integer UPDATED_INTEGER_MAX_HUGO = 99;

    private static final Long DEFAULT_LONG_HUGO = 1L;
    private static final Long UPDATED_LONG_HUGO = 2L;

    private static final Long DEFAULT_LONG_REQUIRED_HUGO = 1L;
    private static final Long UPDATED_LONG_REQUIRED_HUGO = 2L;

    private static final Long DEFAULT_LONG_MIN_HUGO = 0L;
    private static final Long UPDATED_LONG_MIN_HUGO = 1L;

    private static final Long DEFAULT_LONG_MAX_HUGO = 100L;
    private static final Long UPDATED_LONG_MAX_HUGO = 99L;

    private static final Float DEFAULT_FLOAT_HUGO = 1F;
    private static final Float UPDATED_FLOAT_HUGO = 2F;

    private static final Float DEFAULT_FLOAT_REQUIRED_HUGO = 1F;
    private static final Float UPDATED_FLOAT_REQUIRED_HUGO = 2F;

    private static final Float DEFAULT_FLOAT_MIN_HUGO = 0F;
    private static final Float UPDATED_FLOAT_MIN_HUGO = 1F;

    private static final Float DEFAULT_FLOAT_MAX_HUGO = 100F;
    private static final Float UPDATED_FLOAT_MAX_HUGO = 99F;

    private static final Double DEFAULT_DOUBLE_REQUIRED_HUGO = 1D;
    private static final Double UPDATED_DOUBLE_REQUIRED_HUGO = 2D;

    private static final Double DEFAULT_DOUBLE_MIN_HUGO = 0D;
    private static final Double UPDATED_DOUBLE_MIN_HUGO = 1D;

    private static final Double DEFAULT_DOUBLE_MAX_HUGO = 100D;
    private static final Double UPDATED_DOUBLE_MAX_HUGO = 99D;

    private static final BigDecimal DEFAULT_BIG_DECIMAL_REQUIRED_HUGO = new BigDecimal(1);
    private static final BigDecimal UPDATED_BIG_DECIMAL_REQUIRED_HUGO = new BigDecimal(2);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MIN_HUGO = new BigDecimal(0);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MIN_HUGO = new BigDecimal(1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MAX_HUGO = new BigDecimal(100);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MAX_HUGO = new BigDecimal(99);

    private static final LocalDate DEFAULT_LOCAL_DATE_HUGO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_HUGO = LocalDate.parse("2023-12-25");

    private static final LocalDate DEFAULT_LOCAL_DATE_REQUIRED_HUGO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_REQUIRED_HUGO = LocalDate.parse("2023-12-25");

    private static final Instant DEFAULT_INSTANT_HUGO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_HUGO = Instant.ofEpochMilli(1703469113582L);

    private static final Instant DEFAULT_INSTANTE_REQUIRED_HUGO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANTE_REQUIRED_HUGO = Instant.ofEpochMilli(1703469113582L);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_HUGO = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_HUGO = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_REQUIRED_HUGO = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(0L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_REQUIRED_HUGO = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final LocalTime DEFAULT_LOCAL_TIME_HUGO = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_HUGO = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_LOCAL_TIME_REQUIRED_HUGO = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_REQUIRED_HUGO = LocalTime.MAX.withNano(0);

    private static final Duration DEFAULT_DURATION_HUGO = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_HUGO = Duration.ofHours(12);

    private static final Duration DEFAULT_DURATION_REQUIRED_HUGO = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_REQUIRED_HUGO = Duration.ofHours(12);

    private static final Boolean DEFAULT_BOOLEAN_HUGO = false;
    private static final Boolean UPDATED_BOOLEAN_HUGO = true;

    private static final Boolean DEFAULT_BOOLEAN_REQUIRED_HUGO = false;
    private static final Boolean UPDATED_BOOLEAN_REQUIRED_HUGO = true;

    private static final EnumFieldClass DEFAULT_ENUM_HUGO = EnumFieldClass.ENUM_VALUE_1;
    private static final EnumFieldClass UPDATED_ENUM_HUGO = EnumFieldClass.ENUM_VALUE_2;

    private static final EnumRequiredFieldClass DEFAULT_ENUM_REQUIRED_HUGO = EnumRequiredFieldClass.ENUM_VALUE_1;
    private static final EnumRequiredFieldClass UPDATED_ENUM_REQUIRED_HUGO = EnumRequiredFieldClass.ENUM_VALUE_2;

    private static final UUID DEFAULT_UUID_HUGO = UUID.randomUUID();
    private static final UUID UPDATED_UUID_HUGO = UUID.randomUUID();

    private static final UUID DEFAULT_UUID_REQUIRED_HUGO = UUID.randomUUID();
    private static final UUID UPDATED_UUID_REQUIRED_HUGO = UUID.randomUUID();

    private static final byte[] DEFAULT_BYTE_IMAGE_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_REQUIRED_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_REQUIRED_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MINBYTES_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MINBYTES_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MAXBYTES_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_REQUIRED_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_REQUIRED_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MINBYTES_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MINBYTES_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MAXBYTES_HUGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MAXBYTES_HUGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_BYTE_TEXT_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_HUGO = "BBBBBBBBBB";

    private static final String DEFAULT_BYTE_TEXT_REQUIRED_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_REQUIRED_HUGO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-test-infinite-scroll-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestInfiniteScrollEntityRepository fieldTestInfiniteScrollEntityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestInfiniteScrollEntityMockMvc;

    private FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity;

    private FieldTestInfiniteScrollEntity insertedFieldTestInfiniteScrollEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestInfiniteScrollEntity createEntity() {
        return new FieldTestInfiniteScrollEntity()
            .stringHugo(DEFAULT_STRING_HUGO)
            .stringRequiredHugo(DEFAULT_STRING_REQUIRED_HUGO)
            .stringMinlengthHugo(DEFAULT_STRING_MINLENGTH_HUGO)
            .stringMaxlengthHugo(DEFAULT_STRING_MAXLENGTH_HUGO)
            .stringPatternHugo(DEFAULT_STRING_PATTERN_HUGO)
            .integerHugo(DEFAULT_INTEGER_HUGO)
            .integerRequiredHugo(DEFAULT_INTEGER_REQUIRED_HUGO)
            .integerMinHugo(DEFAULT_INTEGER_MIN_HUGO)
            .integerMaxHugo(DEFAULT_INTEGER_MAX_HUGO)
            .longHugo(DEFAULT_LONG_HUGO)
            .longRequiredHugo(DEFAULT_LONG_REQUIRED_HUGO)
            .longMinHugo(DEFAULT_LONG_MIN_HUGO)
            .longMaxHugo(DEFAULT_LONG_MAX_HUGO)
            .floatHugo(DEFAULT_FLOAT_HUGO)
            .floatRequiredHugo(DEFAULT_FLOAT_REQUIRED_HUGO)
            .floatMinHugo(DEFAULT_FLOAT_MIN_HUGO)
            .floatMaxHugo(DEFAULT_FLOAT_MAX_HUGO)
            .doubleRequiredHugo(DEFAULT_DOUBLE_REQUIRED_HUGO)
            .doubleMinHugo(DEFAULT_DOUBLE_MIN_HUGO)
            .doubleMaxHugo(DEFAULT_DOUBLE_MAX_HUGO)
            .bigDecimalRequiredHugo(DEFAULT_BIG_DECIMAL_REQUIRED_HUGO)
            .bigDecimalMinHugo(DEFAULT_BIG_DECIMAL_MIN_HUGO)
            .bigDecimalMaxHugo(DEFAULT_BIG_DECIMAL_MAX_HUGO)
            .localDateHugo(DEFAULT_LOCAL_DATE_HUGO)
            .localDateRequiredHugo(DEFAULT_LOCAL_DATE_REQUIRED_HUGO)
            .instantHugo(DEFAULT_INSTANT_HUGO)
            .instanteRequiredHugo(DEFAULT_INSTANTE_REQUIRED_HUGO)
            .zonedDateTimeHugo(DEFAULT_ZONED_DATE_TIME_HUGO)
            .zonedDateTimeRequiredHugo(DEFAULT_ZONED_DATE_TIME_REQUIRED_HUGO)
            .localTimeHugo(DEFAULT_LOCAL_TIME_HUGO)
            .localTimeRequiredHugo(DEFAULT_LOCAL_TIME_REQUIRED_HUGO)
            .durationHugo(DEFAULT_DURATION_HUGO)
            .durationRequiredHugo(DEFAULT_DURATION_REQUIRED_HUGO)
            .booleanHugo(DEFAULT_BOOLEAN_HUGO)
            .booleanRequiredHugo(DEFAULT_BOOLEAN_REQUIRED_HUGO)
            .enumHugo(DEFAULT_ENUM_HUGO)
            .enumRequiredHugo(DEFAULT_ENUM_REQUIRED_HUGO)
            .uuidHugo(DEFAULT_UUID_HUGO)
            .uuidRequiredHugo(DEFAULT_UUID_REQUIRED_HUGO)
            .byteImageHugo(DEFAULT_BYTE_IMAGE_HUGO)
            .byteImageHugoContentType(DEFAULT_BYTE_IMAGE_HUGO_CONTENT_TYPE)
            .byteImageRequiredHugo(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO)
            .byteImageRequiredHugoContentType(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE)
            .byteImageMinbytesHugo(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO)
            .byteImageMinbytesHugoContentType(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)
            .byteImageMaxbytesHugo(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO)
            .byteImageMaxbytesHugoContentType(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteAnyHugo(DEFAULT_BYTE_ANY_HUGO)
            .byteAnyHugoContentType(DEFAULT_BYTE_ANY_HUGO_CONTENT_TYPE)
            .byteAnyRequiredHugo(DEFAULT_BYTE_ANY_REQUIRED_HUGO)
            .byteAnyRequiredHugoContentType(DEFAULT_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)
            .byteAnyMinbytesHugo(DEFAULT_BYTE_ANY_MINBYTES_HUGO)
            .byteAnyMinbytesHugoContentType(DEFAULT_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE)
            .byteAnyMaxbytesHugo(DEFAULT_BYTE_ANY_MAXBYTES_HUGO)
            .byteAnyMaxbytesHugoContentType(DEFAULT_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteTextHugo(DEFAULT_BYTE_TEXT_HUGO)
            .byteTextRequiredHugo(DEFAULT_BYTE_TEXT_REQUIRED_HUGO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestInfiniteScrollEntity createUpdatedEntity() {
        return new FieldTestInfiniteScrollEntity()
            .stringHugo(UPDATED_STRING_HUGO)
            .stringRequiredHugo(UPDATED_STRING_REQUIRED_HUGO)
            .stringMinlengthHugo(UPDATED_STRING_MINLENGTH_HUGO)
            .stringMaxlengthHugo(UPDATED_STRING_MAXLENGTH_HUGO)
            .stringPatternHugo(UPDATED_STRING_PATTERN_HUGO)
            .integerHugo(UPDATED_INTEGER_HUGO)
            .integerRequiredHugo(UPDATED_INTEGER_REQUIRED_HUGO)
            .integerMinHugo(UPDATED_INTEGER_MIN_HUGO)
            .integerMaxHugo(UPDATED_INTEGER_MAX_HUGO)
            .longHugo(UPDATED_LONG_HUGO)
            .longRequiredHugo(UPDATED_LONG_REQUIRED_HUGO)
            .longMinHugo(UPDATED_LONG_MIN_HUGO)
            .longMaxHugo(UPDATED_LONG_MAX_HUGO)
            .floatHugo(UPDATED_FLOAT_HUGO)
            .floatRequiredHugo(UPDATED_FLOAT_REQUIRED_HUGO)
            .floatMinHugo(UPDATED_FLOAT_MIN_HUGO)
            .floatMaxHugo(UPDATED_FLOAT_MAX_HUGO)
            .doubleRequiredHugo(UPDATED_DOUBLE_REQUIRED_HUGO)
            .doubleMinHugo(UPDATED_DOUBLE_MIN_HUGO)
            .doubleMaxHugo(UPDATED_DOUBLE_MAX_HUGO)
            .bigDecimalRequiredHugo(UPDATED_BIG_DECIMAL_REQUIRED_HUGO)
            .bigDecimalMinHugo(UPDATED_BIG_DECIMAL_MIN_HUGO)
            .bigDecimalMaxHugo(UPDATED_BIG_DECIMAL_MAX_HUGO)
            .localDateHugo(UPDATED_LOCAL_DATE_HUGO)
            .localDateRequiredHugo(UPDATED_LOCAL_DATE_REQUIRED_HUGO)
            .instantHugo(UPDATED_INSTANT_HUGO)
            .instanteRequiredHugo(UPDATED_INSTANTE_REQUIRED_HUGO)
            .zonedDateTimeHugo(UPDATED_ZONED_DATE_TIME_HUGO)
            .zonedDateTimeRequiredHugo(UPDATED_ZONED_DATE_TIME_REQUIRED_HUGO)
            .localTimeHugo(UPDATED_LOCAL_TIME_HUGO)
            .localTimeRequiredHugo(UPDATED_LOCAL_TIME_REQUIRED_HUGO)
            .durationHugo(UPDATED_DURATION_HUGO)
            .durationRequiredHugo(UPDATED_DURATION_REQUIRED_HUGO)
            .booleanHugo(UPDATED_BOOLEAN_HUGO)
            .booleanRequiredHugo(UPDATED_BOOLEAN_REQUIRED_HUGO)
            .enumHugo(UPDATED_ENUM_HUGO)
            .enumRequiredHugo(UPDATED_ENUM_REQUIRED_HUGO)
            .uuidHugo(UPDATED_UUID_HUGO)
            .uuidRequiredHugo(UPDATED_UUID_REQUIRED_HUGO)
            .byteImageHugo(UPDATED_BYTE_IMAGE_HUGO)
            .byteImageHugoContentType(UPDATED_BYTE_IMAGE_HUGO_CONTENT_TYPE)
            .byteImageRequiredHugo(UPDATED_BYTE_IMAGE_REQUIRED_HUGO)
            .byteImageRequiredHugoContentType(UPDATED_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE)
            .byteImageMinbytesHugo(UPDATED_BYTE_IMAGE_MINBYTES_HUGO)
            .byteImageMinbytesHugoContentType(UPDATED_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)
            .byteImageMaxbytesHugo(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO)
            .byteImageMaxbytesHugoContentType(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteAnyHugo(UPDATED_BYTE_ANY_HUGO)
            .byteAnyHugoContentType(UPDATED_BYTE_ANY_HUGO_CONTENT_TYPE)
            .byteAnyRequiredHugo(UPDATED_BYTE_ANY_REQUIRED_HUGO)
            .byteAnyRequiredHugoContentType(UPDATED_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)
            .byteAnyMinbytesHugo(UPDATED_BYTE_ANY_MINBYTES_HUGO)
            .byteAnyMinbytesHugoContentType(UPDATED_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE)
            .byteAnyMaxbytesHugo(UPDATED_BYTE_ANY_MAXBYTES_HUGO)
            .byteAnyMaxbytesHugoContentType(UPDATED_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteTextHugo(UPDATED_BYTE_TEXT_HUGO)
            .byteTextRequiredHugo(UPDATED_BYTE_TEXT_REQUIRED_HUGO);
    }

    @BeforeEach
    void initTest() {
        fieldTestInfiniteScrollEntity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestInfiniteScrollEntity != null) {
            fieldTestInfiniteScrollEntityRepository.delete(insertedFieldTestInfiniteScrollEntity);
            insertedFieldTestInfiniteScrollEntity = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestInfiniteScrollEntity
        var returnedFieldTestInfiniteScrollEntity = om.readValue(
            restFieldTestInfiniteScrollEntityMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestInfiniteScrollEntity.class
        );

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestInfiniteScrollEntityUpdatableFieldsEquals(
            returnedFieldTestInfiniteScrollEntity,
            getPersistedFieldTestInfiniteScrollEntity(returnedFieldTestInfiniteScrollEntity)
        );

        insertedFieldTestInfiniteScrollEntity = returnedFieldTestInfiniteScrollEntity;
    }

    @Test
    @Transactional
    void createFieldTestInfiniteScrollEntityWithExistingId() throws Exception {
        // Create the FieldTestInfiniteScrollEntity with an existing ID
        fieldTestInfiniteScrollEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStringRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setStringRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIntegerRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setIntegerRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLongRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setLongRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFloatRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setFloatRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoubleRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setDoubleRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBigDecimalRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setBigDecimalRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalDateRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setLocalDateRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstanteRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setInstanteRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkZonedDateTimeRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setZonedDateTimeRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalTimeRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setLocalTimeRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setDurationRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBooleanRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setBooleanRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnumRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setEnumRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUuidRequiredHugoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestInfiniteScrollEntity.setUuidRequiredHugo(null);

        // Create the FieldTestInfiniteScrollEntity, which fails.

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTestInfiniteScrollEntities() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        // Get all the fieldTestInfiniteScrollEntityList
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestInfiniteScrollEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringHugo").value(hasItem(DEFAULT_STRING_HUGO)))
            .andExpect(jsonPath("$.[*].stringRequiredHugo").value(hasItem(DEFAULT_STRING_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.[*].stringMinlengthHugo").value(hasItem(DEFAULT_STRING_MINLENGTH_HUGO)))
            .andExpect(jsonPath("$.[*].stringMaxlengthHugo").value(hasItem(DEFAULT_STRING_MAXLENGTH_HUGO)))
            .andExpect(jsonPath("$.[*].stringPatternHugo").value(hasItem(DEFAULT_STRING_PATTERN_HUGO)))
            .andExpect(jsonPath("$.[*].integerHugo").value(hasItem(DEFAULT_INTEGER_HUGO)))
            .andExpect(jsonPath("$.[*].integerRequiredHugo").value(hasItem(DEFAULT_INTEGER_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.[*].integerMinHugo").value(hasItem(DEFAULT_INTEGER_MIN_HUGO)))
            .andExpect(jsonPath("$.[*].integerMaxHugo").value(hasItem(DEFAULT_INTEGER_MAX_HUGO)))
            .andExpect(jsonPath("$.[*].longHugo").value(hasItem(DEFAULT_LONG_HUGO.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredHugo").value(hasItem(DEFAULT_LONG_REQUIRED_HUGO.intValue())))
            .andExpect(jsonPath("$.[*].longMinHugo").value(hasItem(DEFAULT_LONG_MIN_HUGO.intValue())))
            .andExpect(jsonPath("$.[*].longMaxHugo").value(hasItem(DEFAULT_LONG_MAX_HUGO.intValue())))
            .andExpect(jsonPath("$.[*].floatHugo").value(hasItem(DEFAULT_FLOAT_HUGO.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredHugo").value(hasItem(DEFAULT_FLOAT_REQUIRED_HUGO.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinHugo").value(hasItem(DEFAULT_FLOAT_MIN_HUGO.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxHugo").value(hasItem(DEFAULT_FLOAT_MAX_HUGO.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredHugo").value(hasItem(DEFAULT_DOUBLE_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.[*].doubleMinHugo").value(hasItem(DEFAULT_DOUBLE_MIN_HUGO)))
            .andExpect(jsonPath("$.[*].doubleMaxHugo").value(hasItem(DEFAULT_DOUBLE_MAX_HUGO)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredHugo").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_HUGO))))
            .andExpect(jsonPath("$.[*].bigDecimalMinHugo").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_HUGO))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxHugo").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_HUGO))))
            .andExpect(jsonPath("$.[*].localDateHugo").value(hasItem(DEFAULT_LOCAL_DATE_HUGO.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredHugo").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_HUGO.toString())))
            .andExpect(jsonPath("$.[*].instantHugo").value(hasItem(DEFAULT_INSTANT_HUGO.toString())))
            .andExpect(jsonPath("$.[*].instanteRequiredHugo").value(hasItem(DEFAULT_INSTANTE_REQUIRED_HUGO.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeHugo").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_HUGO))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredHugo").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_HUGO))))
            .andExpect(jsonPath("$.[*].localTimeHugo").value(hasItem(DEFAULT_LOCAL_TIME_HUGO.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredHugo").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_HUGO.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationHugo").value(hasItem(DEFAULT_DURATION_HUGO.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredHugo").value(hasItem(DEFAULT_DURATION_REQUIRED_HUGO.toString())))
            .andExpect(jsonPath("$.[*].booleanHugo").value(hasItem(DEFAULT_BOOLEAN_HUGO)))
            .andExpect(jsonPath("$.[*].booleanRequiredHugo").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.[*].enumHugo").value(hasItem(DEFAULT_ENUM_HUGO.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredHugo").value(hasItem(DEFAULT_ENUM_REQUIRED_HUGO.toString())))
            .andExpect(jsonPath("$.[*].uuidHugo").value(hasItem(DEFAULT_UUID_HUGO.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredHugo").value(hasItem(DEFAULT_UUID_REQUIRED_HUGO.toString())))
            .andExpect(jsonPath("$.[*].byteImageHugoContentType").value(hasItem(DEFAULT_BYTE_IMAGE_HUGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_HUGO))))
            .andExpect(jsonPath("$.[*].byteImageRequiredHugoContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesHugoContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesHugoContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteAnyHugoContentType").value(hasItem(DEFAULT_BYTE_ANY_HUGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_HUGO))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredHugoContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesHugoContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesHugoContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesHugo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_HUGO)))
            )
            .andExpect(jsonPath("$.[*].byteTextHugo").value(hasItem(DEFAULT_BYTE_TEXT_HUGO)))
            .andExpect(jsonPath("$.[*].byteTextRequiredHugo").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_HUGO)));
    }

    @Test
    @Transactional
    void getFieldTestInfiniteScrollEntity() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        // Get the fieldTestInfiniteScrollEntity
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestInfiniteScrollEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestInfiniteScrollEntity.getId().intValue()))
            .andExpect(jsonPath("$.stringHugo").value(DEFAULT_STRING_HUGO))
            .andExpect(jsonPath("$.stringRequiredHugo").value(DEFAULT_STRING_REQUIRED_HUGO))
            .andExpect(jsonPath("$.stringMinlengthHugo").value(DEFAULT_STRING_MINLENGTH_HUGO))
            .andExpect(jsonPath("$.stringMaxlengthHugo").value(DEFAULT_STRING_MAXLENGTH_HUGO))
            .andExpect(jsonPath("$.stringPatternHugo").value(DEFAULT_STRING_PATTERN_HUGO))
            .andExpect(jsonPath("$.integerHugo").value(DEFAULT_INTEGER_HUGO))
            .andExpect(jsonPath("$.integerRequiredHugo").value(DEFAULT_INTEGER_REQUIRED_HUGO))
            .andExpect(jsonPath("$.integerMinHugo").value(DEFAULT_INTEGER_MIN_HUGO))
            .andExpect(jsonPath("$.integerMaxHugo").value(DEFAULT_INTEGER_MAX_HUGO))
            .andExpect(jsonPath("$.longHugo").value(DEFAULT_LONG_HUGO.intValue()))
            .andExpect(jsonPath("$.longRequiredHugo").value(DEFAULT_LONG_REQUIRED_HUGO.intValue()))
            .andExpect(jsonPath("$.longMinHugo").value(DEFAULT_LONG_MIN_HUGO.intValue()))
            .andExpect(jsonPath("$.longMaxHugo").value(DEFAULT_LONG_MAX_HUGO.intValue()))
            .andExpect(jsonPath("$.floatHugo").value(DEFAULT_FLOAT_HUGO.doubleValue()))
            .andExpect(jsonPath("$.floatRequiredHugo").value(DEFAULT_FLOAT_REQUIRED_HUGO.doubleValue()))
            .andExpect(jsonPath("$.floatMinHugo").value(DEFAULT_FLOAT_MIN_HUGO.doubleValue()))
            .andExpect(jsonPath("$.floatMaxHugo").value(DEFAULT_FLOAT_MAX_HUGO.doubleValue()))
            .andExpect(jsonPath("$.doubleRequiredHugo").value(DEFAULT_DOUBLE_REQUIRED_HUGO))
            .andExpect(jsonPath("$.doubleMinHugo").value(DEFAULT_DOUBLE_MIN_HUGO))
            .andExpect(jsonPath("$.doubleMaxHugo").value(DEFAULT_DOUBLE_MAX_HUGO))
            .andExpect(jsonPath("$.bigDecimalRequiredHugo").value(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.bigDecimalMinHugo").value(sameNumber(DEFAULT_BIG_DECIMAL_MIN_HUGO)))
            .andExpect(jsonPath("$.bigDecimalMaxHugo").value(sameNumber(DEFAULT_BIG_DECIMAL_MAX_HUGO)))
            .andExpect(jsonPath("$.localDateHugo").value(DEFAULT_LOCAL_DATE_HUGO.toString()))
            .andExpect(jsonPath("$.localDateRequiredHugo").value(DEFAULT_LOCAL_DATE_REQUIRED_HUGO.toString()))
            .andExpect(jsonPath("$.instantHugo").value(DEFAULT_INSTANT_HUGO.toString()))
            .andExpect(jsonPath("$.instanteRequiredHugo").value(DEFAULT_INSTANTE_REQUIRED_HUGO.toString()))
            .andExpect(jsonPath("$.zonedDateTimeHugo").value(sameInstant(DEFAULT_ZONED_DATE_TIME_HUGO)))
            .andExpect(jsonPath("$.zonedDateTimeRequiredHugo").value(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.localTimeHugo").value(DEFAULT_LOCAL_TIME_HUGO.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.localTimeRequiredHugo").value(DEFAULT_LOCAL_TIME_REQUIRED_HUGO.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.durationHugo").value(DEFAULT_DURATION_HUGO.toString()))
            .andExpect(jsonPath("$.durationRequiredHugo").value(DEFAULT_DURATION_REQUIRED_HUGO.toString()))
            .andExpect(jsonPath("$.booleanHugo").value(DEFAULT_BOOLEAN_HUGO))
            .andExpect(jsonPath("$.booleanRequiredHugo").value(DEFAULT_BOOLEAN_REQUIRED_HUGO))
            .andExpect(jsonPath("$.enumHugo").value(DEFAULT_ENUM_HUGO.toString()))
            .andExpect(jsonPath("$.enumRequiredHugo").value(DEFAULT_ENUM_REQUIRED_HUGO.toString()))
            .andExpect(jsonPath("$.uuidHugo").value(DEFAULT_UUID_HUGO.toString()))
            .andExpect(jsonPath("$.uuidRequiredHugo").value(DEFAULT_UUID_REQUIRED_HUGO.toString()))
            .andExpect(jsonPath("$.byteImageHugoContentType").value(DEFAULT_BYTE_IMAGE_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_HUGO)))
            .andExpect(jsonPath("$.byteImageRequiredHugoContentType").value(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageRequiredHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.byteImageMinbytesHugoContentType").value(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMinbytesHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_HUGO)))
            .andExpect(jsonPath("$.byteImageMaxbytesHugoContentType").value(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMaxbytesHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_HUGO)))
            .andExpect(jsonPath("$.byteAnyHugoContentType").value(DEFAULT_BYTE_ANY_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_HUGO)))
            .andExpect(jsonPath("$.byteAnyRequiredHugoContentType").value(DEFAULT_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyRequiredHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_HUGO)))
            .andExpect(jsonPath("$.byteAnyMinbytesHugoContentType").value(DEFAULT_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMinbytesHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_HUGO)))
            .andExpect(jsonPath("$.byteAnyMaxbytesHugoContentType").value(DEFAULT_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMaxbytesHugo").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_HUGO)))
            .andExpect(jsonPath("$.byteTextHugo").value(DEFAULT_BYTE_TEXT_HUGO))
            .andExpect(jsonPath("$.byteTextRequiredHugo").value(DEFAULT_BYTE_TEXT_REQUIRED_HUGO));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestInfiniteScrollEntity() throws Exception {
        // Get the fieldTestInfiniteScrollEntity
        restFieldTestInfiniteScrollEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestInfiniteScrollEntity() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestInfiniteScrollEntity
        FieldTestInfiniteScrollEntity updatedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository
            .findById(fieldTestInfiniteScrollEntity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestInfiniteScrollEntity are not directly saved in db
        em.detach(updatedFieldTestInfiniteScrollEntity);
        updatedFieldTestInfiniteScrollEntity
            .stringHugo(UPDATED_STRING_HUGO)
            .stringRequiredHugo(UPDATED_STRING_REQUIRED_HUGO)
            .stringMinlengthHugo(UPDATED_STRING_MINLENGTH_HUGO)
            .stringMaxlengthHugo(UPDATED_STRING_MAXLENGTH_HUGO)
            .stringPatternHugo(UPDATED_STRING_PATTERN_HUGO)
            .integerHugo(UPDATED_INTEGER_HUGO)
            .integerRequiredHugo(UPDATED_INTEGER_REQUIRED_HUGO)
            .integerMinHugo(UPDATED_INTEGER_MIN_HUGO)
            .integerMaxHugo(UPDATED_INTEGER_MAX_HUGO)
            .longHugo(UPDATED_LONG_HUGO)
            .longRequiredHugo(UPDATED_LONG_REQUIRED_HUGO)
            .longMinHugo(UPDATED_LONG_MIN_HUGO)
            .longMaxHugo(UPDATED_LONG_MAX_HUGO)
            .floatHugo(UPDATED_FLOAT_HUGO)
            .floatRequiredHugo(UPDATED_FLOAT_REQUIRED_HUGO)
            .floatMinHugo(UPDATED_FLOAT_MIN_HUGO)
            .floatMaxHugo(UPDATED_FLOAT_MAX_HUGO)
            .doubleRequiredHugo(UPDATED_DOUBLE_REQUIRED_HUGO)
            .doubleMinHugo(UPDATED_DOUBLE_MIN_HUGO)
            .doubleMaxHugo(UPDATED_DOUBLE_MAX_HUGO)
            .bigDecimalRequiredHugo(UPDATED_BIG_DECIMAL_REQUIRED_HUGO)
            .bigDecimalMinHugo(UPDATED_BIG_DECIMAL_MIN_HUGO)
            .bigDecimalMaxHugo(UPDATED_BIG_DECIMAL_MAX_HUGO)
            .localDateHugo(UPDATED_LOCAL_DATE_HUGO)
            .localDateRequiredHugo(UPDATED_LOCAL_DATE_REQUIRED_HUGO)
            .instantHugo(UPDATED_INSTANT_HUGO)
            .instanteRequiredHugo(UPDATED_INSTANTE_REQUIRED_HUGO)
            .zonedDateTimeHugo(UPDATED_ZONED_DATE_TIME_HUGO)
            .zonedDateTimeRequiredHugo(UPDATED_ZONED_DATE_TIME_REQUIRED_HUGO)
            .localTimeHugo(UPDATED_LOCAL_TIME_HUGO)
            .localTimeRequiredHugo(UPDATED_LOCAL_TIME_REQUIRED_HUGO)
            .durationHugo(UPDATED_DURATION_HUGO)
            .durationRequiredHugo(UPDATED_DURATION_REQUIRED_HUGO)
            .booleanHugo(UPDATED_BOOLEAN_HUGO)
            .booleanRequiredHugo(UPDATED_BOOLEAN_REQUIRED_HUGO)
            .enumHugo(UPDATED_ENUM_HUGO)
            .enumRequiredHugo(UPDATED_ENUM_REQUIRED_HUGO)
            .uuidHugo(UPDATED_UUID_HUGO)
            .uuidRequiredHugo(UPDATED_UUID_REQUIRED_HUGO)
            .byteImageHugo(UPDATED_BYTE_IMAGE_HUGO)
            .byteImageHugoContentType(UPDATED_BYTE_IMAGE_HUGO_CONTENT_TYPE)
            .byteImageRequiredHugo(UPDATED_BYTE_IMAGE_REQUIRED_HUGO)
            .byteImageRequiredHugoContentType(UPDATED_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE)
            .byteImageMinbytesHugo(UPDATED_BYTE_IMAGE_MINBYTES_HUGO)
            .byteImageMinbytesHugoContentType(UPDATED_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)
            .byteImageMaxbytesHugo(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO)
            .byteImageMaxbytesHugoContentType(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteAnyHugo(UPDATED_BYTE_ANY_HUGO)
            .byteAnyHugoContentType(UPDATED_BYTE_ANY_HUGO_CONTENT_TYPE)
            .byteAnyRequiredHugo(UPDATED_BYTE_ANY_REQUIRED_HUGO)
            .byteAnyRequiredHugoContentType(UPDATED_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)
            .byteAnyMinbytesHugo(UPDATED_BYTE_ANY_MINBYTES_HUGO)
            .byteAnyMinbytesHugoContentType(UPDATED_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE)
            .byteAnyMaxbytesHugo(UPDATED_BYTE_ANY_MAXBYTES_HUGO)
            .byteAnyMaxbytesHugoContentType(UPDATED_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteTextHugo(UPDATED_BYTE_TEXT_HUGO)
            .byteTextRequiredHugo(UPDATED_BYTE_TEXT_REQUIRED_HUGO);

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestInfiniteScrollEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestInfiniteScrollEntityToMatchAllProperties(updatedFieldTestInfiniteScrollEntity);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestInfiniteScrollEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestInfiniteScrollEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestInfiniteScrollEntity using partial update
        FieldTestInfiniteScrollEntity partialUpdatedFieldTestInfiniteScrollEntity = new FieldTestInfiniteScrollEntity();
        partialUpdatedFieldTestInfiniteScrollEntity.setId(fieldTestInfiniteScrollEntity.getId());

        partialUpdatedFieldTestInfiniteScrollEntity
            .stringHugo(UPDATED_STRING_HUGO)
            .stringMinlengthHugo(UPDATED_STRING_MINLENGTH_HUGO)
            .stringPatternHugo(UPDATED_STRING_PATTERN_HUGO)
            .integerHugo(UPDATED_INTEGER_HUGO)
            .integerMaxHugo(UPDATED_INTEGER_MAX_HUGO)
            .longHugo(UPDATED_LONG_HUGO)
            .floatHugo(UPDATED_FLOAT_HUGO)
            .floatMinHugo(UPDATED_FLOAT_MIN_HUGO)
            .floatMaxHugo(UPDATED_FLOAT_MAX_HUGO)
            .doubleRequiredHugo(UPDATED_DOUBLE_REQUIRED_HUGO)
            .localDateRequiredHugo(UPDATED_LOCAL_DATE_REQUIRED_HUGO)
            .instantHugo(UPDATED_INSTANT_HUGO)
            .instanteRequiredHugo(UPDATED_INSTANTE_REQUIRED_HUGO)
            .enumRequiredHugo(UPDATED_ENUM_REQUIRED_HUGO)
            .uuidHugo(UPDATED_UUID_HUGO)
            .byteImageHugo(UPDATED_BYTE_IMAGE_HUGO)
            .byteImageHugoContentType(UPDATED_BYTE_IMAGE_HUGO_CONTENT_TYPE)
            .byteImageMinbytesHugo(UPDATED_BYTE_IMAGE_MINBYTES_HUGO)
            .byteImageMinbytesHugoContentType(UPDATED_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)
            .byteAnyHugo(UPDATED_BYTE_ANY_HUGO)
            .byteAnyHugoContentType(UPDATED_BYTE_ANY_HUGO_CONTENT_TYPE)
            .byteAnyRequiredHugo(UPDATED_BYTE_ANY_REQUIRED_HUGO)
            .byteAnyRequiredHugoContentType(UPDATED_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)
            .byteTextHugo(UPDATED_BYTE_TEXT_HUGO);

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestInfiniteScrollEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestInfiniteScrollEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestInfiniteScrollEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestInfiniteScrollEntity, fieldTestInfiniteScrollEntity),
            getPersistedFieldTestInfiniteScrollEntity(fieldTestInfiniteScrollEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestInfiniteScrollEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestInfiniteScrollEntity using partial update
        FieldTestInfiniteScrollEntity partialUpdatedFieldTestInfiniteScrollEntity = new FieldTestInfiniteScrollEntity();
        partialUpdatedFieldTestInfiniteScrollEntity.setId(fieldTestInfiniteScrollEntity.getId());

        partialUpdatedFieldTestInfiniteScrollEntity
            .stringHugo(UPDATED_STRING_HUGO)
            .stringRequiredHugo(UPDATED_STRING_REQUIRED_HUGO)
            .stringMinlengthHugo(UPDATED_STRING_MINLENGTH_HUGO)
            .stringMaxlengthHugo(UPDATED_STRING_MAXLENGTH_HUGO)
            .stringPatternHugo(UPDATED_STRING_PATTERN_HUGO)
            .integerHugo(UPDATED_INTEGER_HUGO)
            .integerRequiredHugo(UPDATED_INTEGER_REQUIRED_HUGO)
            .integerMinHugo(UPDATED_INTEGER_MIN_HUGO)
            .integerMaxHugo(UPDATED_INTEGER_MAX_HUGO)
            .longHugo(UPDATED_LONG_HUGO)
            .longRequiredHugo(UPDATED_LONG_REQUIRED_HUGO)
            .longMinHugo(UPDATED_LONG_MIN_HUGO)
            .longMaxHugo(UPDATED_LONG_MAX_HUGO)
            .floatHugo(UPDATED_FLOAT_HUGO)
            .floatRequiredHugo(UPDATED_FLOAT_REQUIRED_HUGO)
            .floatMinHugo(UPDATED_FLOAT_MIN_HUGO)
            .floatMaxHugo(UPDATED_FLOAT_MAX_HUGO)
            .doubleRequiredHugo(UPDATED_DOUBLE_REQUIRED_HUGO)
            .doubleMinHugo(UPDATED_DOUBLE_MIN_HUGO)
            .doubleMaxHugo(UPDATED_DOUBLE_MAX_HUGO)
            .bigDecimalRequiredHugo(UPDATED_BIG_DECIMAL_REQUIRED_HUGO)
            .bigDecimalMinHugo(UPDATED_BIG_DECIMAL_MIN_HUGO)
            .bigDecimalMaxHugo(UPDATED_BIG_DECIMAL_MAX_HUGO)
            .localDateHugo(UPDATED_LOCAL_DATE_HUGO)
            .localDateRequiredHugo(UPDATED_LOCAL_DATE_REQUIRED_HUGO)
            .instantHugo(UPDATED_INSTANT_HUGO)
            .instanteRequiredHugo(UPDATED_INSTANTE_REQUIRED_HUGO)
            .zonedDateTimeHugo(UPDATED_ZONED_DATE_TIME_HUGO)
            .zonedDateTimeRequiredHugo(UPDATED_ZONED_DATE_TIME_REQUIRED_HUGO)
            .localTimeHugo(UPDATED_LOCAL_TIME_HUGO)
            .localTimeRequiredHugo(UPDATED_LOCAL_TIME_REQUIRED_HUGO)
            .durationHugo(UPDATED_DURATION_HUGO)
            .durationRequiredHugo(UPDATED_DURATION_REQUIRED_HUGO)
            .booleanHugo(UPDATED_BOOLEAN_HUGO)
            .booleanRequiredHugo(UPDATED_BOOLEAN_REQUIRED_HUGO)
            .enumHugo(UPDATED_ENUM_HUGO)
            .enumRequiredHugo(UPDATED_ENUM_REQUIRED_HUGO)
            .uuidHugo(UPDATED_UUID_HUGO)
            .uuidRequiredHugo(UPDATED_UUID_REQUIRED_HUGO)
            .byteImageHugo(UPDATED_BYTE_IMAGE_HUGO)
            .byteImageHugoContentType(UPDATED_BYTE_IMAGE_HUGO_CONTENT_TYPE)
            .byteImageRequiredHugo(UPDATED_BYTE_IMAGE_REQUIRED_HUGO)
            .byteImageRequiredHugoContentType(UPDATED_BYTE_IMAGE_REQUIRED_HUGO_CONTENT_TYPE)
            .byteImageMinbytesHugo(UPDATED_BYTE_IMAGE_MINBYTES_HUGO)
            .byteImageMinbytesHugoContentType(UPDATED_BYTE_IMAGE_MINBYTES_HUGO_CONTENT_TYPE)
            .byteImageMaxbytesHugo(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO)
            .byteImageMaxbytesHugoContentType(UPDATED_BYTE_IMAGE_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteAnyHugo(UPDATED_BYTE_ANY_HUGO)
            .byteAnyHugoContentType(UPDATED_BYTE_ANY_HUGO_CONTENT_TYPE)
            .byteAnyRequiredHugo(UPDATED_BYTE_ANY_REQUIRED_HUGO)
            .byteAnyRequiredHugoContentType(UPDATED_BYTE_ANY_REQUIRED_HUGO_CONTENT_TYPE)
            .byteAnyMinbytesHugo(UPDATED_BYTE_ANY_MINBYTES_HUGO)
            .byteAnyMinbytesHugoContentType(UPDATED_BYTE_ANY_MINBYTES_HUGO_CONTENT_TYPE)
            .byteAnyMaxbytesHugo(UPDATED_BYTE_ANY_MAXBYTES_HUGO)
            .byteAnyMaxbytesHugoContentType(UPDATED_BYTE_ANY_MAXBYTES_HUGO_CONTENT_TYPE)
            .byteTextHugo(UPDATED_BYTE_TEXT_HUGO)
            .byteTextRequiredHugo(UPDATED_BYTE_TEXT_REQUIRED_HUGO);

        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestInfiniteScrollEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestInfiniteScrollEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestInfiniteScrollEntityUpdatableFieldsEquals(
            partialUpdatedFieldTestInfiniteScrollEntity,
            getPersistedFieldTestInfiniteScrollEntity(partialUpdatedFieldTestInfiniteScrollEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestInfiniteScrollEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestInfiniteScrollEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestInfiniteScrollEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestInfiniteScrollEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestInfiniteScrollEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestInfiniteScrollEntity() throws Exception {
        // Initialize the database
        insertedFieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.saveAndFlush(fieldTestInfiniteScrollEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestInfiniteScrollEntity
        restFieldTestInfiniteScrollEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestInfiniteScrollEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestInfiniteScrollEntityRepository.count();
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

    protected FieldTestInfiniteScrollEntity getPersistedFieldTestInfiniteScrollEntity(
        FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity
    ) {
        return fieldTestInfiniteScrollEntityRepository.findById(fieldTestInfiniteScrollEntity.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTestInfiniteScrollEntityToMatchAllProperties(
        FieldTestInfiniteScrollEntity expectedFieldTestInfiniteScrollEntity
    ) {
        assertFieldTestInfiniteScrollEntityAllPropertiesEquals(
            expectedFieldTestInfiniteScrollEntity,
            getPersistedFieldTestInfiniteScrollEntity(expectedFieldTestInfiniteScrollEntity)
        );
    }

    protected void assertPersistedFieldTestInfiniteScrollEntityToMatchUpdatableProperties(
        FieldTestInfiniteScrollEntity expectedFieldTestInfiniteScrollEntity
    ) {
        assertFieldTestInfiniteScrollEntityAllUpdatablePropertiesEquals(
            expectedFieldTestInfiniteScrollEntity,
            getPersistedFieldTestInfiniteScrollEntity(expectedFieldTestInfiniteScrollEntity)
        );
    }
}
