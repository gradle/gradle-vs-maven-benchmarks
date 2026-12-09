package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestPaginationEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestPaginationEntity;
import com.mycompany.myapp.domain.enumeration.EnumFieldClass;
import com.mycompany.myapp.domain.enumeration.EnumRequiredFieldClass;
import com.mycompany.myapp.repository.FieldTestPaginationEntityRepository;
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
 * Integration tests for the {@link FieldTestPaginationEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestPaginationEntityResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_STRING_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_STRING_ALICE = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_REQUIRED_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_STRING_REQUIRED_ALICE = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MINLENGTH_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MINLENGTH_ALICE = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MAXLENGTH_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MAXLENGTH_ALICE = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_PATTERN_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_STRING_PATTERN_ALICE = "BBBBBBBBBB";

    private static final Integer DEFAULT_INTEGER_ALICE = 1;
    private static final Integer UPDATED_INTEGER_ALICE = 2;

    private static final Integer DEFAULT_INTEGER_REQUIRED_ALICE = 1;
    private static final Integer UPDATED_INTEGER_REQUIRED_ALICE = 2;

    private static final Integer DEFAULT_INTEGER_MIN_ALICE = 0;
    private static final Integer UPDATED_INTEGER_MIN_ALICE = 1;

    private static final Integer DEFAULT_INTEGER_MAX_ALICE = 100;
    private static final Integer UPDATED_INTEGER_MAX_ALICE = 99;

    private static final Long DEFAULT_LONG_ALICE = 1L;
    private static final Long UPDATED_LONG_ALICE = 2L;

    private static final Long DEFAULT_LONG_REQUIRED_ALICE = 1L;
    private static final Long UPDATED_LONG_REQUIRED_ALICE = 2L;

    private static final Long DEFAULT_LONG_MIN_ALICE = 0L;
    private static final Long UPDATED_LONG_MIN_ALICE = 1L;

    private static final Long DEFAULT_LONG_MAX_ALICE = 100L;
    private static final Long UPDATED_LONG_MAX_ALICE = 99L;

    private static final Float DEFAULT_FLOAT_ALICE = 1F;
    private static final Float UPDATED_FLOAT_ALICE = 2F;

    private static final Float DEFAULT_FLOAT_REQUIRED_ALICE = 1F;
    private static final Float UPDATED_FLOAT_REQUIRED_ALICE = 2F;

    private static final Float DEFAULT_FLOAT_MIN_ALICE = 0F;
    private static final Float UPDATED_FLOAT_MIN_ALICE = 1F;

    private static final Float DEFAULT_FLOAT_MAX_ALICE = 100F;
    private static final Float UPDATED_FLOAT_MAX_ALICE = 99F;

    private static final Double DEFAULT_DOUBLE_REQUIRED_ALICE = 1D;
    private static final Double UPDATED_DOUBLE_REQUIRED_ALICE = 2D;

    private static final Double DEFAULT_DOUBLE_MIN_ALICE = 0D;
    private static final Double UPDATED_DOUBLE_MIN_ALICE = 1D;

    private static final Double DEFAULT_DOUBLE_MAX_ALICE = 100D;
    private static final Double UPDATED_DOUBLE_MAX_ALICE = 99D;

    private static final BigDecimal DEFAULT_BIG_DECIMAL_REQUIRED_ALICE = new BigDecimal(1);
    private static final BigDecimal UPDATED_BIG_DECIMAL_REQUIRED_ALICE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MIN_ALICE = new BigDecimal(0);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MIN_ALICE = new BigDecimal(1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MAX_ALICE = new BigDecimal(100);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MAX_ALICE = new BigDecimal(99);

    private static final LocalDate DEFAULT_LOCAL_DATE_ALICE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_ALICE = LocalDate.parse("2023-12-25");

    private static final LocalDate DEFAULT_LOCAL_DATE_REQUIRED_ALICE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_REQUIRED_ALICE = LocalDate.parse("2023-12-25");

    private static final Instant DEFAULT_INSTANT_ALICE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_ALICE = Instant.ofEpochMilli(1703469113582L);

    private static final Instant DEFAULT_INSTANTE_REQUIRED_ALICE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANTE_REQUIRED_ALICE = Instant.ofEpochMilli(1703469113582L);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_ALICE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_ALICE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_REQUIRED_ALICE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(0L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_REQUIRED_ALICE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );

    private static final LocalTime DEFAULT_LOCAL_TIME_ALICE = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_ALICE = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_LOCAL_TIME_REQUIRED_ALICE = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_REQUIRED_ALICE = LocalTime.MAX.withNano(0);

    private static final Duration DEFAULT_DURATION_ALICE = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_ALICE = Duration.ofHours(12);

    private static final Duration DEFAULT_DURATION_REQUIRED_ALICE = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_REQUIRED_ALICE = Duration.ofHours(12);

    private static final Boolean DEFAULT_BOOLEAN_ALICE = false;
    private static final Boolean UPDATED_BOOLEAN_ALICE = true;

    private static final Boolean DEFAULT_BOOLEAN_REQUIRED_ALICE = false;
    private static final Boolean UPDATED_BOOLEAN_REQUIRED_ALICE = true;

    private static final EnumFieldClass DEFAULT_ENUM_ALICE = EnumFieldClass.ENUM_VALUE_1;
    private static final EnumFieldClass UPDATED_ENUM_ALICE = EnumFieldClass.ENUM_VALUE_2;

    private static final EnumRequiredFieldClass DEFAULT_ENUM_REQUIRED_ALICE = EnumRequiredFieldClass.ENUM_VALUE_1;
    private static final EnumRequiredFieldClass UPDATED_ENUM_REQUIRED_ALICE = EnumRequiredFieldClass.ENUM_VALUE_2;

    private static final UUID DEFAULT_UUID_ALICE = UUID.randomUUID();
    private static final UUID UPDATED_UUID_ALICE = UUID.randomUUID();

    private static final UUID DEFAULT_UUID_REQUIRED_ALICE = UUID.randomUUID();
    private static final UUID UPDATED_UUID_REQUIRED_ALICE = UUID.randomUUID();

    private static final byte[] DEFAULT_BYTE_IMAGE_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_REQUIRED_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_REQUIRED_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MINBYTES_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MINBYTES_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MAXBYTES_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_REQUIRED_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_REQUIRED_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MINBYTES_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MINBYTES_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MAXBYTES_ALICE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MAXBYTES_ALICE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_BYTE_TEXT_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_ALICE = "BBBBBBBBBB";

    private static final String DEFAULT_BYTE_TEXT_REQUIRED_ALICE = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_REQUIRED_ALICE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-test-pagination-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestPaginationEntityRepository fieldTestPaginationEntityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestPaginationEntityMockMvc;

    private FieldTestPaginationEntity fieldTestPaginationEntity;

    private FieldTestPaginationEntity insertedFieldTestPaginationEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestPaginationEntity createEntity() {
        return new FieldTestPaginationEntity()
            .stringAlice(DEFAULT_STRING_ALICE)
            .stringRequiredAlice(DEFAULT_STRING_REQUIRED_ALICE)
            .stringMinlengthAlice(DEFAULT_STRING_MINLENGTH_ALICE)
            .stringMaxlengthAlice(DEFAULT_STRING_MAXLENGTH_ALICE)
            .stringPatternAlice(DEFAULT_STRING_PATTERN_ALICE)
            .integerAlice(DEFAULT_INTEGER_ALICE)
            .integerRequiredAlice(DEFAULT_INTEGER_REQUIRED_ALICE)
            .integerMinAlice(DEFAULT_INTEGER_MIN_ALICE)
            .integerMaxAlice(DEFAULT_INTEGER_MAX_ALICE)
            .longAlice(DEFAULT_LONG_ALICE)
            .longRequiredAlice(DEFAULT_LONG_REQUIRED_ALICE)
            .longMinAlice(DEFAULT_LONG_MIN_ALICE)
            .longMaxAlice(DEFAULT_LONG_MAX_ALICE)
            .floatAlice(DEFAULT_FLOAT_ALICE)
            .floatRequiredAlice(DEFAULT_FLOAT_REQUIRED_ALICE)
            .floatMinAlice(DEFAULT_FLOAT_MIN_ALICE)
            .floatMaxAlice(DEFAULT_FLOAT_MAX_ALICE)
            .doubleRequiredAlice(DEFAULT_DOUBLE_REQUIRED_ALICE)
            .doubleMinAlice(DEFAULT_DOUBLE_MIN_ALICE)
            .doubleMaxAlice(DEFAULT_DOUBLE_MAX_ALICE)
            .bigDecimalRequiredAlice(DEFAULT_BIG_DECIMAL_REQUIRED_ALICE)
            .bigDecimalMinAlice(DEFAULT_BIG_DECIMAL_MIN_ALICE)
            .bigDecimalMaxAlice(DEFAULT_BIG_DECIMAL_MAX_ALICE)
            .localDateAlice(DEFAULT_LOCAL_DATE_ALICE)
            .localDateRequiredAlice(DEFAULT_LOCAL_DATE_REQUIRED_ALICE)
            .instantAlice(DEFAULT_INSTANT_ALICE)
            .instanteRequiredAlice(DEFAULT_INSTANTE_REQUIRED_ALICE)
            .zonedDateTimeAlice(DEFAULT_ZONED_DATE_TIME_ALICE)
            .zonedDateTimeRequiredAlice(DEFAULT_ZONED_DATE_TIME_REQUIRED_ALICE)
            .localTimeAlice(DEFAULT_LOCAL_TIME_ALICE)
            .localTimeRequiredAlice(DEFAULT_LOCAL_TIME_REQUIRED_ALICE)
            .durationAlice(DEFAULT_DURATION_ALICE)
            .durationRequiredAlice(DEFAULT_DURATION_REQUIRED_ALICE)
            .booleanAlice(DEFAULT_BOOLEAN_ALICE)
            .booleanRequiredAlice(DEFAULT_BOOLEAN_REQUIRED_ALICE)
            .enumAlice(DEFAULT_ENUM_ALICE)
            .enumRequiredAlice(DEFAULT_ENUM_REQUIRED_ALICE)
            .uuidAlice(DEFAULT_UUID_ALICE)
            .uuidRequiredAlice(DEFAULT_UUID_REQUIRED_ALICE)
            .byteImageAlice(DEFAULT_BYTE_IMAGE_ALICE)
            .byteImageAliceContentType(DEFAULT_BYTE_IMAGE_ALICE_CONTENT_TYPE)
            .byteImageRequiredAlice(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE)
            .byteImageRequiredAliceContentType(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE)
            .byteImageMinbytesAlice(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE)
            .byteImageMinbytesAliceContentType(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE)
            .byteImageMaxbytesAlice(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE)
            .byteImageMaxbytesAliceContentType(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteAnyAlice(DEFAULT_BYTE_ANY_ALICE)
            .byteAnyAliceContentType(DEFAULT_BYTE_ANY_ALICE_CONTENT_TYPE)
            .byteAnyRequiredAlice(DEFAULT_BYTE_ANY_REQUIRED_ALICE)
            .byteAnyRequiredAliceContentType(DEFAULT_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)
            .byteAnyMinbytesAlice(DEFAULT_BYTE_ANY_MINBYTES_ALICE)
            .byteAnyMinbytesAliceContentType(DEFAULT_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)
            .byteAnyMaxbytesAlice(DEFAULT_BYTE_ANY_MAXBYTES_ALICE)
            .byteAnyMaxbytesAliceContentType(DEFAULT_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteTextAlice(DEFAULT_BYTE_TEXT_ALICE)
            .byteTextRequiredAlice(DEFAULT_BYTE_TEXT_REQUIRED_ALICE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestPaginationEntity createUpdatedEntity() {
        return new FieldTestPaginationEntity()
            .stringAlice(UPDATED_STRING_ALICE)
            .stringRequiredAlice(UPDATED_STRING_REQUIRED_ALICE)
            .stringMinlengthAlice(UPDATED_STRING_MINLENGTH_ALICE)
            .stringMaxlengthAlice(UPDATED_STRING_MAXLENGTH_ALICE)
            .stringPatternAlice(UPDATED_STRING_PATTERN_ALICE)
            .integerAlice(UPDATED_INTEGER_ALICE)
            .integerRequiredAlice(UPDATED_INTEGER_REQUIRED_ALICE)
            .integerMinAlice(UPDATED_INTEGER_MIN_ALICE)
            .integerMaxAlice(UPDATED_INTEGER_MAX_ALICE)
            .longAlice(UPDATED_LONG_ALICE)
            .longRequiredAlice(UPDATED_LONG_REQUIRED_ALICE)
            .longMinAlice(UPDATED_LONG_MIN_ALICE)
            .longMaxAlice(UPDATED_LONG_MAX_ALICE)
            .floatAlice(UPDATED_FLOAT_ALICE)
            .floatRequiredAlice(UPDATED_FLOAT_REQUIRED_ALICE)
            .floatMinAlice(UPDATED_FLOAT_MIN_ALICE)
            .floatMaxAlice(UPDATED_FLOAT_MAX_ALICE)
            .doubleRequiredAlice(UPDATED_DOUBLE_REQUIRED_ALICE)
            .doubleMinAlice(UPDATED_DOUBLE_MIN_ALICE)
            .doubleMaxAlice(UPDATED_DOUBLE_MAX_ALICE)
            .bigDecimalRequiredAlice(UPDATED_BIG_DECIMAL_REQUIRED_ALICE)
            .bigDecimalMinAlice(UPDATED_BIG_DECIMAL_MIN_ALICE)
            .bigDecimalMaxAlice(UPDATED_BIG_DECIMAL_MAX_ALICE)
            .localDateAlice(UPDATED_LOCAL_DATE_ALICE)
            .localDateRequiredAlice(UPDATED_LOCAL_DATE_REQUIRED_ALICE)
            .instantAlice(UPDATED_INSTANT_ALICE)
            .instanteRequiredAlice(UPDATED_INSTANTE_REQUIRED_ALICE)
            .zonedDateTimeAlice(UPDATED_ZONED_DATE_TIME_ALICE)
            .zonedDateTimeRequiredAlice(UPDATED_ZONED_DATE_TIME_REQUIRED_ALICE)
            .localTimeAlice(UPDATED_LOCAL_TIME_ALICE)
            .localTimeRequiredAlice(UPDATED_LOCAL_TIME_REQUIRED_ALICE)
            .durationAlice(UPDATED_DURATION_ALICE)
            .durationRequiredAlice(UPDATED_DURATION_REQUIRED_ALICE)
            .booleanAlice(UPDATED_BOOLEAN_ALICE)
            .booleanRequiredAlice(UPDATED_BOOLEAN_REQUIRED_ALICE)
            .enumAlice(UPDATED_ENUM_ALICE)
            .enumRequiredAlice(UPDATED_ENUM_REQUIRED_ALICE)
            .uuidAlice(UPDATED_UUID_ALICE)
            .uuidRequiredAlice(UPDATED_UUID_REQUIRED_ALICE)
            .byteImageAlice(UPDATED_BYTE_IMAGE_ALICE)
            .byteImageAliceContentType(UPDATED_BYTE_IMAGE_ALICE_CONTENT_TYPE)
            .byteImageRequiredAlice(UPDATED_BYTE_IMAGE_REQUIRED_ALICE)
            .byteImageRequiredAliceContentType(UPDATED_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE)
            .byteImageMinbytesAlice(UPDATED_BYTE_IMAGE_MINBYTES_ALICE)
            .byteImageMinbytesAliceContentType(UPDATED_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE)
            .byteImageMaxbytesAlice(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE)
            .byteImageMaxbytesAliceContentType(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteAnyAlice(UPDATED_BYTE_ANY_ALICE)
            .byteAnyAliceContentType(UPDATED_BYTE_ANY_ALICE_CONTENT_TYPE)
            .byteAnyRequiredAlice(UPDATED_BYTE_ANY_REQUIRED_ALICE)
            .byteAnyRequiredAliceContentType(UPDATED_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)
            .byteAnyMinbytesAlice(UPDATED_BYTE_ANY_MINBYTES_ALICE)
            .byteAnyMinbytesAliceContentType(UPDATED_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)
            .byteAnyMaxbytesAlice(UPDATED_BYTE_ANY_MAXBYTES_ALICE)
            .byteAnyMaxbytesAliceContentType(UPDATED_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteTextAlice(UPDATED_BYTE_TEXT_ALICE)
            .byteTextRequiredAlice(UPDATED_BYTE_TEXT_REQUIRED_ALICE);
    }

    @BeforeEach
    void initTest() {
        fieldTestPaginationEntity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestPaginationEntity != null) {
            fieldTestPaginationEntityRepository.delete(insertedFieldTestPaginationEntity);
            insertedFieldTestPaginationEntity = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestPaginationEntity
        var returnedFieldTestPaginationEntity = om.readValue(
            restFieldTestPaginationEntityMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestPaginationEntity.class
        );

        // Validate the FieldTestPaginationEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestPaginationEntityUpdatableFieldsEquals(
            returnedFieldTestPaginationEntity,
            getPersistedFieldTestPaginationEntity(returnedFieldTestPaginationEntity)
        );

        insertedFieldTestPaginationEntity = returnedFieldTestPaginationEntity;
    }

    @Test
    @Transactional
    void createFieldTestPaginationEntityWithExistingId() throws Exception {
        // Create the FieldTestPaginationEntity with an existing ID
        fieldTestPaginationEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStringRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setStringRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIntegerRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setIntegerRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLongRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setLongRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFloatRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setFloatRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoubleRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setDoubleRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBigDecimalRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setBigDecimalRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalDateRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setLocalDateRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstanteRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setInstanteRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkZonedDateTimeRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setZonedDateTimeRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalTimeRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setLocalTimeRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setDurationRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBooleanRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setBooleanRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnumRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setEnumRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUuidRequiredAliceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestPaginationEntity.setUuidRequiredAlice(null);

        // Create the FieldTestPaginationEntity, which fails.

        restFieldTestPaginationEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTestPaginationEntities() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        // Get all the fieldTestPaginationEntityList
        restFieldTestPaginationEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestPaginationEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringAlice").value(hasItem(DEFAULT_STRING_ALICE)))
            .andExpect(jsonPath("$.[*].stringRequiredAlice").value(hasItem(DEFAULT_STRING_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.[*].stringMinlengthAlice").value(hasItem(DEFAULT_STRING_MINLENGTH_ALICE)))
            .andExpect(jsonPath("$.[*].stringMaxlengthAlice").value(hasItem(DEFAULT_STRING_MAXLENGTH_ALICE)))
            .andExpect(jsonPath("$.[*].stringPatternAlice").value(hasItem(DEFAULT_STRING_PATTERN_ALICE)))
            .andExpect(jsonPath("$.[*].integerAlice").value(hasItem(DEFAULT_INTEGER_ALICE)))
            .andExpect(jsonPath("$.[*].integerRequiredAlice").value(hasItem(DEFAULT_INTEGER_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.[*].integerMinAlice").value(hasItem(DEFAULT_INTEGER_MIN_ALICE)))
            .andExpect(jsonPath("$.[*].integerMaxAlice").value(hasItem(DEFAULT_INTEGER_MAX_ALICE)))
            .andExpect(jsonPath("$.[*].longAlice").value(hasItem(DEFAULT_LONG_ALICE.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredAlice").value(hasItem(DEFAULT_LONG_REQUIRED_ALICE.intValue())))
            .andExpect(jsonPath("$.[*].longMinAlice").value(hasItem(DEFAULT_LONG_MIN_ALICE.intValue())))
            .andExpect(jsonPath("$.[*].longMaxAlice").value(hasItem(DEFAULT_LONG_MAX_ALICE.intValue())))
            .andExpect(jsonPath("$.[*].floatAlice").value(hasItem(DEFAULT_FLOAT_ALICE.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredAlice").value(hasItem(DEFAULT_FLOAT_REQUIRED_ALICE.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinAlice").value(hasItem(DEFAULT_FLOAT_MIN_ALICE.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxAlice").value(hasItem(DEFAULT_FLOAT_MAX_ALICE.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredAlice").value(hasItem(DEFAULT_DOUBLE_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.[*].doubleMinAlice").value(hasItem(DEFAULT_DOUBLE_MIN_ALICE)))
            .andExpect(jsonPath("$.[*].doubleMaxAlice").value(hasItem(DEFAULT_DOUBLE_MAX_ALICE)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredAlice").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_ALICE))))
            .andExpect(jsonPath("$.[*].bigDecimalMinAlice").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_ALICE))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxAlice").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_ALICE))))
            .andExpect(jsonPath("$.[*].localDateAlice").value(hasItem(DEFAULT_LOCAL_DATE_ALICE.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredAlice").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_ALICE.toString())))
            .andExpect(jsonPath("$.[*].instantAlice").value(hasItem(DEFAULT_INSTANT_ALICE.toString())))
            .andExpect(jsonPath("$.[*].instanteRequiredAlice").value(hasItem(DEFAULT_INSTANTE_REQUIRED_ALICE.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeAlice").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_ALICE))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredAlice").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_ALICE))))
            .andExpect(jsonPath("$.[*].localTimeAlice").value(hasItem(DEFAULT_LOCAL_TIME_ALICE.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredAlice").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_ALICE.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationAlice").value(hasItem(DEFAULT_DURATION_ALICE.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredAlice").value(hasItem(DEFAULT_DURATION_REQUIRED_ALICE.toString())))
            .andExpect(jsonPath("$.[*].booleanAlice").value(hasItem(DEFAULT_BOOLEAN_ALICE)))
            .andExpect(jsonPath("$.[*].booleanRequiredAlice").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.[*].enumAlice").value(hasItem(DEFAULT_ENUM_ALICE.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredAlice").value(hasItem(DEFAULT_ENUM_REQUIRED_ALICE.toString())))
            .andExpect(jsonPath("$.[*].uuidAlice").value(hasItem(DEFAULT_UUID_ALICE.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredAlice").value(hasItem(DEFAULT_UUID_REQUIRED_ALICE.toString())))
            .andExpect(jsonPath("$.[*].byteImageAliceContentType").value(hasItem(DEFAULT_BYTE_IMAGE_ALICE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageAlice").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_ALICE))))
            .andExpect(jsonPath("$.[*].byteImageRequiredAliceContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredAlice").value(
                    hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE))
                )
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesAliceContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesAlice").value(
                    hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE))
                )
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesAliceContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesAlice").value(
                    hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE))
                )
            )
            .andExpect(jsonPath("$.[*].byteAnyAliceContentType").value(hasItem(DEFAULT_BYTE_ANY_ALICE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyAlice").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_ALICE))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredAliceContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredAlice").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_ALICE)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesAliceContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesAlice").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_ALICE)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesAliceContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesAlice").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_ALICE)))
            )
            .andExpect(jsonPath("$.[*].byteTextAlice").value(hasItem(DEFAULT_BYTE_TEXT_ALICE)))
            .andExpect(jsonPath("$.[*].byteTextRequiredAlice").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_ALICE)));
    }

    @Test
    @Transactional
    void getFieldTestPaginationEntity() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        // Get the fieldTestPaginationEntity
        restFieldTestPaginationEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestPaginationEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestPaginationEntity.getId().intValue()))
            .andExpect(jsonPath("$.stringAlice").value(DEFAULT_STRING_ALICE))
            .andExpect(jsonPath("$.stringRequiredAlice").value(DEFAULT_STRING_REQUIRED_ALICE))
            .andExpect(jsonPath("$.stringMinlengthAlice").value(DEFAULT_STRING_MINLENGTH_ALICE))
            .andExpect(jsonPath("$.stringMaxlengthAlice").value(DEFAULT_STRING_MAXLENGTH_ALICE))
            .andExpect(jsonPath("$.stringPatternAlice").value(DEFAULT_STRING_PATTERN_ALICE))
            .andExpect(jsonPath("$.integerAlice").value(DEFAULT_INTEGER_ALICE))
            .andExpect(jsonPath("$.integerRequiredAlice").value(DEFAULT_INTEGER_REQUIRED_ALICE))
            .andExpect(jsonPath("$.integerMinAlice").value(DEFAULT_INTEGER_MIN_ALICE))
            .andExpect(jsonPath("$.integerMaxAlice").value(DEFAULT_INTEGER_MAX_ALICE))
            .andExpect(jsonPath("$.longAlice").value(DEFAULT_LONG_ALICE.intValue()))
            .andExpect(jsonPath("$.longRequiredAlice").value(DEFAULT_LONG_REQUIRED_ALICE.intValue()))
            .andExpect(jsonPath("$.longMinAlice").value(DEFAULT_LONG_MIN_ALICE.intValue()))
            .andExpect(jsonPath("$.longMaxAlice").value(DEFAULT_LONG_MAX_ALICE.intValue()))
            .andExpect(jsonPath("$.floatAlice").value(DEFAULT_FLOAT_ALICE.doubleValue()))
            .andExpect(jsonPath("$.floatRequiredAlice").value(DEFAULT_FLOAT_REQUIRED_ALICE.doubleValue()))
            .andExpect(jsonPath("$.floatMinAlice").value(DEFAULT_FLOAT_MIN_ALICE.doubleValue()))
            .andExpect(jsonPath("$.floatMaxAlice").value(DEFAULT_FLOAT_MAX_ALICE.doubleValue()))
            .andExpect(jsonPath("$.doubleRequiredAlice").value(DEFAULT_DOUBLE_REQUIRED_ALICE))
            .andExpect(jsonPath("$.doubleMinAlice").value(DEFAULT_DOUBLE_MIN_ALICE))
            .andExpect(jsonPath("$.doubleMaxAlice").value(DEFAULT_DOUBLE_MAX_ALICE))
            .andExpect(jsonPath("$.bigDecimalRequiredAlice").value(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.bigDecimalMinAlice").value(sameNumber(DEFAULT_BIG_DECIMAL_MIN_ALICE)))
            .andExpect(jsonPath("$.bigDecimalMaxAlice").value(sameNumber(DEFAULT_BIG_DECIMAL_MAX_ALICE)))
            .andExpect(jsonPath("$.localDateAlice").value(DEFAULT_LOCAL_DATE_ALICE.toString()))
            .andExpect(jsonPath("$.localDateRequiredAlice").value(DEFAULT_LOCAL_DATE_REQUIRED_ALICE.toString()))
            .andExpect(jsonPath("$.instantAlice").value(DEFAULT_INSTANT_ALICE.toString()))
            .andExpect(jsonPath("$.instanteRequiredAlice").value(DEFAULT_INSTANTE_REQUIRED_ALICE.toString()))
            .andExpect(jsonPath("$.zonedDateTimeAlice").value(sameInstant(DEFAULT_ZONED_DATE_TIME_ALICE)))
            .andExpect(jsonPath("$.zonedDateTimeRequiredAlice").value(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.localTimeAlice").value(DEFAULT_LOCAL_TIME_ALICE.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.localTimeRequiredAlice").value(DEFAULT_LOCAL_TIME_REQUIRED_ALICE.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.durationAlice").value(DEFAULT_DURATION_ALICE.toString()))
            .andExpect(jsonPath("$.durationRequiredAlice").value(DEFAULT_DURATION_REQUIRED_ALICE.toString()))
            .andExpect(jsonPath("$.booleanAlice").value(DEFAULT_BOOLEAN_ALICE))
            .andExpect(jsonPath("$.booleanRequiredAlice").value(DEFAULT_BOOLEAN_REQUIRED_ALICE))
            .andExpect(jsonPath("$.enumAlice").value(DEFAULT_ENUM_ALICE.toString()))
            .andExpect(jsonPath("$.enumRequiredAlice").value(DEFAULT_ENUM_REQUIRED_ALICE.toString()))
            .andExpect(jsonPath("$.uuidAlice").value(DEFAULT_UUID_ALICE.toString()))
            .andExpect(jsonPath("$.uuidRequiredAlice").value(DEFAULT_UUID_REQUIRED_ALICE.toString()))
            .andExpect(jsonPath("$.byteImageAliceContentType").value(DEFAULT_BYTE_IMAGE_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_ALICE)))
            .andExpect(jsonPath("$.byteImageRequiredAliceContentType").value(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageRequiredAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.byteImageMinbytesAliceContentType").value(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMinbytesAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_ALICE)))
            .andExpect(jsonPath("$.byteImageMaxbytesAliceContentType").value(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMaxbytesAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_ALICE)))
            .andExpect(jsonPath("$.byteAnyAliceContentType").value(DEFAULT_BYTE_ANY_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_ALICE)))
            .andExpect(jsonPath("$.byteAnyRequiredAliceContentType").value(DEFAULT_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyRequiredAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_ALICE)))
            .andExpect(jsonPath("$.byteAnyMinbytesAliceContentType").value(DEFAULT_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMinbytesAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_ALICE)))
            .andExpect(jsonPath("$.byteAnyMaxbytesAliceContentType").value(DEFAULT_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMaxbytesAlice").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_ALICE)))
            .andExpect(jsonPath("$.byteTextAlice").value(DEFAULT_BYTE_TEXT_ALICE))
            .andExpect(jsonPath("$.byteTextRequiredAlice").value(DEFAULT_BYTE_TEXT_REQUIRED_ALICE));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestPaginationEntity() throws Exception {
        // Get the fieldTestPaginationEntity
        restFieldTestPaginationEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestPaginationEntity() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestPaginationEntity
        FieldTestPaginationEntity updatedFieldTestPaginationEntity = fieldTestPaginationEntityRepository
            .findById(fieldTestPaginationEntity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestPaginationEntity are not directly saved in db
        em.detach(updatedFieldTestPaginationEntity);
        updatedFieldTestPaginationEntity
            .stringAlice(UPDATED_STRING_ALICE)
            .stringRequiredAlice(UPDATED_STRING_REQUIRED_ALICE)
            .stringMinlengthAlice(UPDATED_STRING_MINLENGTH_ALICE)
            .stringMaxlengthAlice(UPDATED_STRING_MAXLENGTH_ALICE)
            .stringPatternAlice(UPDATED_STRING_PATTERN_ALICE)
            .integerAlice(UPDATED_INTEGER_ALICE)
            .integerRequiredAlice(UPDATED_INTEGER_REQUIRED_ALICE)
            .integerMinAlice(UPDATED_INTEGER_MIN_ALICE)
            .integerMaxAlice(UPDATED_INTEGER_MAX_ALICE)
            .longAlice(UPDATED_LONG_ALICE)
            .longRequiredAlice(UPDATED_LONG_REQUIRED_ALICE)
            .longMinAlice(UPDATED_LONG_MIN_ALICE)
            .longMaxAlice(UPDATED_LONG_MAX_ALICE)
            .floatAlice(UPDATED_FLOAT_ALICE)
            .floatRequiredAlice(UPDATED_FLOAT_REQUIRED_ALICE)
            .floatMinAlice(UPDATED_FLOAT_MIN_ALICE)
            .floatMaxAlice(UPDATED_FLOAT_MAX_ALICE)
            .doubleRequiredAlice(UPDATED_DOUBLE_REQUIRED_ALICE)
            .doubleMinAlice(UPDATED_DOUBLE_MIN_ALICE)
            .doubleMaxAlice(UPDATED_DOUBLE_MAX_ALICE)
            .bigDecimalRequiredAlice(UPDATED_BIG_DECIMAL_REQUIRED_ALICE)
            .bigDecimalMinAlice(UPDATED_BIG_DECIMAL_MIN_ALICE)
            .bigDecimalMaxAlice(UPDATED_BIG_DECIMAL_MAX_ALICE)
            .localDateAlice(UPDATED_LOCAL_DATE_ALICE)
            .localDateRequiredAlice(UPDATED_LOCAL_DATE_REQUIRED_ALICE)
            .instantAlice(UPDATED_INSTANT_ALICE)
            .instanteRequiredAlice(UPDATED_INSTANTE_REQUIRED_ALICE)
            .zonedDateTimeAlice(UPDATED_ZONED_DATE_TIME_ALICE)
            .zonedDateTimeRequiredAlice(UPDATED_ZONED_DATE_TIME_REQUIRED_ALICE)
            .localTimeAlice(UPDATED_LOCAL_TIME_ALICE)
            .localTimeRequiredAlice(UPDATED_LOCAL_TIME_REQUIRED_ALICE)
            .durationAlice(UPDATED_DURATION_ALICE)
            .durationRequiredAlice(UPDATED_DURATION_REQUIRED_ALICE)
            .booleanAlice(UPDATED_BOOLEAN_ALICE)
            .booleanRequiredAlice(UPDATED_BOOLEAN_REQUIRED_ALICE)
            .enumAlice(UPDATED_ENUM_ALICE)
            .enumRequiredAlice(UPDATED_ENUM_REQUIRED_ALICE)
            .uuidAlice(UPDATED_UUID_ALICE)
            .uuidRequiredAlice(UPDATED_UUID_REQUIRED_ALICE)
            .byteImageAlice(UPDATED_BYTE_IMAGE_ALICE)
            .byteImageAliceContentType(UPDATED_BYTE_IMAGE_ALICE_CONTENT_TYPE)
            .byteImageRequiredAlice(UPDATED_BYTE_IMAGE_REQUIRED_ALICE)
            .byteImageRequiredAliceContentType(UPDATED_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE)
            .byteImageMinbytesAlice(UPDATED_BYTE_IMAGE_MINBYTES_ALICE)
            .byteImageMinbytesAliceContentType(UPDATED_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE)
            .byteImageMaxbytesAlice(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE)
            .byteImageMaxbytesAliceContentType(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteAnyAlice(UPDATED_BYTE_ANY_ALICE)
            .byteAnyAliceContentType(UPDATED_BYTE_ANY_ALICE_CONTENT_TYPE)
            .byteAnyRequiredAlice(UPDATED_BYTE_ANY_REQUIRED_ALICE)
            .byteAnyRequiredAliceContentType(UPDATED_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)
            .byteAnyMinbytesAlice(UPDATED_BYTE_ANY_MINBYTES_ALICE)
            .byteAnyMinbytesAliceContentType(UPDATED_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)
            .byteAnyMaxbytesAlice(UPDATED_BYTE_ANY_MAXBYTES_ALICE)
            .byteAnyMaxbytesAliceContentType(UPDATED_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteTextAlice(UPDATED_BYTE_TEXT_ALICE)
            .byteTextRequiredAlice(UPDATED_BYTE_TEXT_REQUIRED_ALICE);

        restFieldTestPaginationEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestPaginationEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestPaginationEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestPaginationEntityToMatchAllProperties(updatedFieldTestPaginationEntity);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestPaginationEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestPaginationEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestPaginationEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestPaginationEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestPaginationEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestPaginationEntity using partial update
        FieldTestPaginationEntity partialUpdatedFieldTestPaginationEntity = new FieldTestPaginationEntity();
        partialUpdatedFieldTestPaginationEntity.setId(fieldTestPaginationEntity.getId());

        partialUpdatedFieldTestPaginationEntity
            .stringAlice(UPDATED_STRING_ALICE)
            .stringMinlengthAlice(UPDATED_STRING_MINLENGTH_ALICE)
            .integerAlice(UPDATED_INTEGER_ALICE)
            .longAlice(UPDATED_LONG_ALICE)
            .longRequiredAlice(UPDATED_LONG_REQUIRED_ALICE)
            .longMinAlice(UPDATED_LONG_MIN_ALICE)
            .longMaxAlice(UPDATED_LONG_MAX_ALICE)
            .bigDecimalRequiredAlice(UPDATED_BIG_DECIMAL_REQUIRED_ALICE)
            .bigDecimalMaxAlice(UPDATED_BIG_DECIMAL_MAX_ALICE)
            .localDateRequiredAlice(UPDATED_LOCAL_DATE_REQUIRED_ALICE)
            .instantAlice(UPDATED_INSTANT_ALICE)
            .instanteRequiredAlice(UPDATED_INSTANTE_REQUIRED_ALICE)
            .zonedDateTimeAlice(UPDATED_ZONED_DATE_TIME_ALICE)
            .localTimeAlice(UPDATED_LOCAL_TIME_ALICE)
            .localTimeRequiredAlice(UPDATED_LOCAL_TIME_REQUIRED_ALICE)
            .durationAlice(UPDATED_DURATION_ALICE)
            .durationRequiredAlice(UPDATED_DURATION_REQUIRED_ALICE)
            .booleanAlice(UPDATED_BOOLEAN_ALICE)
            .byteImageAlice(UPDATED_BYTE_IMAGE_ALICE)
            .byteImageAliceContentType(UPDATED_BYTE_IMAGE_ALICE_CONTENT_TYPE)
            .byteAnyAlice(UPDATED_BYTE_ANY_ALICE)
            .byteAnyAliceContentType(UPDATED_BYTE_ANY_ALICE_CONTENT_TYPE)
            .byteAnyRequiredAlice(UPDATED_BYTE_ANY_REQUIRED_ALICE)
            .byteAnyRequiredAliceContentType(UPDATED_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)
            .byteAnyMinbytesAlice(UPDATED_BYTE_ANY_MINBYTES_ALICE)
            .byteAnyMinbytesAliceContentType(UPDATED_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)
            .byteAnyMaxbytesAlice(UPDATED_BYTE_ANY_MAXBYTES_ALICE)
            .byteAnyMaxbytesAliceContentType(UPDATED_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteTextRequiredAlice(UPDATED_BYTE_TEXT_REQUIRED_ALICE);

        restFieldTestPaginationEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestPaginationEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestPaginationEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestPaginationEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestPaginationEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestPaginationEntity, fieldTestPaginationEntity),
            getPersistedFieldTestPaginationEntity(fieldTestPaginationEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestPaginationEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestPaginationEntity using partial update
        FieldTestPaginationEntity partialUpdatedFieldTestPaginationEntity = new FieldTestPaginationEntity();
        partialUpdatedFieldTestPaginationEntity.setId(fieldTestPaginationEntity.getId());

        partialUpdatedFieldTestPaginationEntity
            .stringAlice(UPDATED_STRING_ALICE)
            .stringRequiredAlice(UPDATED_STRING_REQUIRED_ALICE)
            .stringMinlengthAlice(UPDATED_STRING_MINLENGTH_ALICE)
            .stringMaxlengthAlice(UPDATED_STRING_MAXLENGTH_ALICE)
            .stringPatternAlice(UPDATED_STRING_PATTERN_ALICE)
            .integerAlice(UPDATED_INTEGER_ALICE)
            .integerRequiredAlice(UPDATED_INTEGER_REQUIRED_ALICE)
            .integerMinAlice(UPDATED_INTEGER_MIN_ALICE)
            .integerMaxAlice(UPDATED_INTEGER_MAX_ALICE)
            .longAlice(UPDATED_LONG_ALICE)
            .longRequiredAlice(UPDATED_LONG_REQUIRED_ALICE)
            .longMinAlice(UPDATED_LONG_MIN_ALICE)
            .longMaxAlice(UPDATED_LONG_MAX_ALICE)
            .floatAlice(UPDATED_FLOAT_ALICE)
            .floatRequiredAlice(UPDATED_FLOAT_REQUIRED_ALICE)
            .floatMinAlice(UPDATED_FLOAT_MIN_ALICE)
            .floatMaxAlice(UPDATED_FLOAT_MAX_ALICE)
            .doubleRequiredAlice(UPDATED_DOUBLE_REQUIRED_ALICE)
            .doubleMinAlice(UPDATED_DOUBLE_MIN_ALICE)
            .doubleMaxAlice(UPDATED_DOUBLE_MAX_ALICE)
            .bigDecimalRequiredAlice(UPDATED_BIG_DECIMAL_REQUIRED_ALICE)
            .bigDecimalMinAlice(UPDATED_BIG_DECIMAL_MIN_ALICE)
            .bigDecimalMaxAlice(UPDATED_BIG_DECIMAL_MAX_ALICE)
            .localDateAlice(UPDATED_LOCAL_DATE_ALICE)
            .localDateRequiredAlice(UPDATED_LOCAL_DATE_REQUIRED_ALICE)
            .instantAlice(UPDATED_INSTANT_ALICE)
            .instanteRequiredAlice(UPDATED_INSTANTE_REQUIRED_ALICE)
            .zonedDateTimeAlice(UPDATED_ZONED_DATE_TIME_ALICE)
            .zonedDateTimeRequiredAlice(UPDATED_ZONED_DATE_TIME_REQUIRED_ALICE)
            .localTimeAlice(UPDATED_LOCAL_TIME_ALICE)
            .localTimeRequiredAlice(UPDATED_LOCAL_TIME_REQUIRED_ALICE)
            .durationAlice(UPDATED_DURATION_ALICE)
            .durationRequiredAlice(UPDATED_DURATION_REQUIRED_ALICE)
            .booleanAlice(UPDATED_BOOLEAN_ALICE)
            .booleanRequiredAlice(UPDATED_BOOLEAN_REQUIRED_ALICE)
            .enumAlice(UPDATED_ENUM_ALICE)
            .enumRequiredAlice(UPDATED_ENUM_REQUIRED_ALICE)
            .uuidAlice(UPDATED_UUID_ALICE)
            .uuidRequiredAlice(UPDATED_UUID_REQUIRED_ALICE)
            .byteImageAlice(UPDATED_BYTE_IMAGE_ALICE)
            .byteImageAliceContentType(UPDATED_BYTE_IMAGE_ALICE_CONTENT_TYPE)
            .byteImageRequiredAlice(UPDATED_BYTE_IMAGE_REQUIRED_ALICE)
            .byteImageRequiredAliceContentType(UPDATED_BYTE_IMAGE_REQUIRED_ALICE_CONTENT_TYPE)
            .byteImageMinbytesAlice(UPDATED_BYTE_IMAGE_MINBYTES_ALICE)
            .byteImageMinbytesAliceContentType(UPDATED_BYTE_IMAGE_MINBYTES_ALICE_CONTENT_TYPE)
            .byteImageMaxbytesAlice(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE)
            .byteImageMaxbytesAliceContentType(UPDATED_BYTE_IMAGE_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteAnyAlice(UPDATED_BYTE_ANY_ALICE)
            .byteAnyAliceContentType(UPDATED_BYTE_ANY_ALICE_CONTENT_TYPE)
            .byteAnyRequiredAlice(UPDATED_BYTE_ANY_REQUIRED_ALICE)
            .byteAnyRequiredAliceContentType(UPDATED_BYTE_ANY_REQUIRED_ALICE_CONTENT_TYPE)
            .byteAnyMinbytesAlice(UPDATED_BYTE_ANY_MINBYTES_ALICE)
            .byteAnyMinbytesAliceContentType(UPDATED_BYTE_ANY_MINBYTES_ALICE_CONTENT_TYPE)
            .byteAnyMaxbytesAlice(UPDATED_BYTE_ANY_MAXBYTES_ALICE)
            .byteAnyMaxbytesAliceContentType(UPDATED_BYTE_ANY_MAXBYTES_ALICE_CONTENT_TYPE)
            .byteTextAlice(UPDATED_BYTE_TEXT_ALICE)
            .byteTextRequiredAlice(UPDATED_BYTE_TEXT_REQUIRED_ALICE);

        restFieldTestPaginationEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestPaginationEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestPaginationEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestPaginationEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestPaginationEntityUpdatableFieldsEquals(
            partialUpdatedFieldTestPaginationEntity,
            getPersistedFieldTestPaginationEntity(partialUpdatedFieldTestPaginationEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestPaginationEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestPaginationEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestPaginationEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestPaginationEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestPaginationEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestPaginationEntityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fieldTestPaginationEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestPaginationEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestPaginationEntity() throws Exception {
        // Initialize the database
        insertedFieldTestPaginationEntity = fieldTestPaginationEntityRepository.saveAndFlush(fieldTestPaginationEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestPaginationEntity
        restFieldTestPaginationEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestPaginationEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestPaginationEntityRepository.count();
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

    protected FieldTestPaginationEntity getPersistedFieldTestPaginationEntity(FieldTestPaginationEntity fieldTestPaginationEntity) {
        return fieldTestPaginationEntityRepository.findById(fieldTestPaginationEntity.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTestPaginationEntityToMatchAllProperties(
        FieldTestPaginationEntity expectedFieldTestPaginationEntity
    ) {
        assertFieldTestPaginationEntityAllPropertiesEquals(
            expectedFieldTestPaginationEntity,
            getPersistedFieldTestPaginationEntity(expectedFieldTestPaginationEntity)
        );
    }

    protected void assertPersistedFieldTestPaginationEntityToMatchUpdatableProperties(
        FieldTestPaginationEntity expectedFieldTestPaginationEntity
    ) {
        assertFieldTestPaginationEntityAllUpdatablePropertiesEquals(
            expectedFieldTestPaginationEntity,
            getPersistedFieldTestPaginationEntity(expectedFieldTestPaginationEntity)
        );
    }
}
