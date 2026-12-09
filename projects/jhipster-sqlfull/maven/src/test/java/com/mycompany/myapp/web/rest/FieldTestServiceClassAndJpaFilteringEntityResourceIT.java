package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity;
import com.mycompany.myapp.domain.enumeration.EnumFieldClass;
import com.mycompany.myapp.domain.enumeration.EnumRequiredFieldClass;
import com.mycompany.myapp.repository.FieldTestServiceClassAndJpaFilteringEntityRepository;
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
 * Integration tests for the {@link FieldTestServiceClassAndJpaFilteringEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestServiceClassAndJpaFilteringEntityResourceIT {

    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String DEFAULT_STRING_BOB = "AAAAAAAAAA";
    private static final String UPDATED_STRING_BOB = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_REQUIRED_BOB = "AAAAAAAAAA";
    private static final String UPDATED_STRING_REQUIRED_BOB = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MINLENGTH_BOB = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MINLENGTH_BOB = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_MAXLENGTH_BOB = "AAAAAAAAAA";
    private static final String UPDATED_STRING_MAXLENGTH_BOB = "BBBBBBBBBB";

    private static final String DEFAULT_STRING_PATTERN_BOB = "AAAAAAAAAA";
    private static final String UPDATED_STRING_PATTERN_BOB = "BBBBBBBBBB";

    private static final Integer DEFAULT_INTEGER_BOB = 1;
    private static final Integer UPDATED_INTEGER_BOB = 2;
    private static final Integer SMALLER_INTEGER_BOB = 1 - 1;

    private static final Integer DEFAULT_INTEGER_REQUIRED_BOB = 1;
    private static final Integer UPDATED_INTEGER_REQUIRED_BOB = 2;
    private static final Integer SMALLER_INTEGER_REQUIRED_BOB = 1 - 1;

    private static final Integer DEFAULT_INTEGER_MIN_BOB = 0;
    private static final Integer UPDATED_INTEGER_MIN_BOB = 1;
    private static final Integer SMALLER_INTEGER_MIN_BOB = 0 - 1;

    private static final Integer DEFAULT_INTEGER_MAX_BOB = 100;
    private static final Integer UPDATED_INTEGER_MAX_BOB = 99;
    private static final Integer SMALLER_INTEGER_MAX_BOB = 100 - 1;

    private static final Long DEFAULT_LONG_BOB = 1L;
    private static final Long UPDATED_LONG_BOB = 2L;
    private static final Long SMALLER_LONG_BOB = 1L - 1L;

    private static final Long DEFAULT_LONG_REQUIRED_BOB = 1L;
    private static final Long UPDATED_LONG_REQUIRED_BOB = 2L;
    private static final Long SMALLER_LONG_REQUIRED_BOB = 1L - 1L;

    private static final Long DEFAULT_LONG_MIN_BOB = 0L;
    private static final Long UPDATED_LONG_MIN_BOB = 1L;
    private static final Long SMALLER_LONG_MIN_BOB = 0L - 1L;

    private static final Long DEFAULT_LONG_MAX_BOB = 100L;
    private static final Long UPDATED_LONG_MAX_BOB = 99L;
    private static final Long SMALLER_LONG_MAX_BOB = 100L - 1L;

    private static final Float DEFAULT_FLOAT_BOB = 1F;
    private static final Float UPDATED_FLOAT_BOB = 2F;
    private static final Float SMALLER_FLOAT_BOB = 1F - 1F;

    private static final Float DEFAULT_FLOAT_REQUIRED_BOB = 1F;
    private static final Float UPDATED_FLOAT_REQUIRED_BOB = 2F;
    private static final Float SMALLER_FLOAT_REQUIRED_BOB = 1F - 1F;

    private static final Float DEFAULT_FLOAT_MIN_BOB = 0F;
    private static final Float UPDATED_FLOAT_MIN_BOB = 1F;
    private static final Float SMALLER_FLOAT_MIN_BOB = 0F - 1F;

    private static final Float DEFAULT_FLOAT_MAX_BOB = 100F;
    private static final Float UPDATED_FLOAT_MAX_BOB = 99F;
    private static final Float SMALLER_FLOAT_MAX_BOB = 100F - 1F;

    private static final Double DEFAULT_DOUBLE_REQUIRED_BOB = 1D;
    private static final Double UPDATED_DOUBLE_REQUIRED_BOB = 2D;
    private static final Double SMALLER_DOUBLE_REQUIRED_BOB = 1D - 1D;

    private static final Double DEFAULT_DOUBLE_MIN_BOB = 0D;
    private static final Double UPDATED_DOUBLE_MIN_BOB = 1D;
    private static final Double SMALLER_DOUBLE_MIN_BOB = 0D - 1D;

    private static final Double DEFAULT_DOUBLE_MAX_BOB = 100D;
    private static final Double UPDATED_DOUBLE_MAX_BOB = 99D;
    private static final Double SMALLER_DOUBLE_MAX_BOB = 100D - 1D;

    private static final BigDecimal DEFAULT_BIG_DECIMAL_REQUIRED_BOB = new BigDecimal(1);
    private static final BigDecimal UPDATED_BIG_DECIMAL_REQUIRED_BOB = new BigDecimal(2);
    private static final BigDecimal SMALLER_BIG_DECIMAL_REQUIRED_BOB = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MIN_BOB = new BigDecimal(0);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MIN_BOB = new BigDecimal(1);
    private static final BigDecimal SMALLER_BIG_DECIMAL_MIN_BOB = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_BIG_DECIMAL_MAX_BOB = new BigDecimal(100);
    private static final BigDecimal UPDATED_BIG_DECIMAL_MAX_BOB = new BigDecimal(99);
    private static final BigDecimal SMALLER_BIG_DECIMAL_MAX_BOB = new BigDecimal(100 - 1);

    private static final LocalDate DEFAULT_LOCAL_DATE_BOB = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_BOB = LocalDate.parse("2023-12-25");
    private static final LocalDate SMALLER_LOCAL_DATE_BOB = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_LOCAL_DATE_REQUIRED_BOB = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LOCAL_DATE_REQUIRED_BOB = LocalDate.parse("2023-12-25");
    private static final LocalDate SMALLER_LOCAL_DATE_REQUIRED_BOB = LocalDate.ofEpochDay(-1L);

    private static final Instant DEFAULT_INSTANT_BOB = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANT_BOB = Instant.ofEpochMilli(1703469113582L);

    private static final Instant DEFAULT_INSTANTE_REQUIRED_BOB = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTANTE_REQUIRED_BOB = Instant.ofEpochMilli(1703469113582L);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_BOB = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_BOB = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_ZONED_DATE_TIME_BOB = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(0L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime UPDATED_ZONED_DATE_TIME_REQUIRED_BOB = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1703469113582L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_ZONED_DATE_TIME_REQUIRED_BOB = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(-1L),
        ZoneOffset.UTC
    );

    private static final LocalTime DEFAULT_LOCAL_TIME_BOB = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_BOB = LocalTime.MAX.withNano(0);

    private static final LocalTime DEFAULT_LOCAL_TIME_REQUIRED_BOB = LocalTime.NOON;
    private static final LocalTime UPDATED_LOCAL_TIME_REQUIRED_BOB = LocalTime.MAX.withNano(0);

    private static final Duration DEFAULT_DURATION_BOB = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_BOB = Duration.ofHours(12);
    private static final Duration SMALLER_DURATION_BOB = Duration.ofHours(5);

    private static final Duration DEFAULT_DURATION_REQUIRED_BOB = Duration.ofHours(6);
    private static final Duration UPDATED_DURATION_REQUIRED_BOB = Duration.ofHours(12);
    private static final Duration SMALLER_DURATION_REQUIRED_BOB = Duration.ofHours(5);

    private static final Boolean DEFAULT_BOOLEAN_BOB = false;
    private static final Boolean UPDATED_BOOLEAN_BOB = true;

    private static final Boolean DEFAULT_BOOLEAN_REQUIRED_BOB = false;
    private static final Boolean UPDATED_BOOLEAN_REQUIRED_BOB = true;

    private static final EnumFieldClass DEFAULT_ENUM_BOB = EnumFieldClass.ENUM_VALUE_1;
    private static final EnumFieldClass UPDATED_ENUM_BOB = EnumFieldClass.ENUM_VALUE_2;

    private static final EnumRequiredFieldClass DEFAULT_ENUM_REQUIRED_BOB = EnumRequiredFieldClass.ENUM_VALUE_1;
    private static final EnumRequiredFieldClass UPDATED_ENUM_REQUIRED_BOB = EnumRequiredFieldClass.ENUM_VALUE_2;

    private static final UUID DEFAULT_UUID_BOB = UUID.randomUUID();
    private static final UUID UPDATED_UUID_BOB = UUID.randomUUID();

    private static final UUID DEFAULT_UUID_REQUIRED_BOB = UUID.randomUUID();
    private static final UUID UPDATED_UUID_REQUIRED_BOB = UUID.randomUUID();

    private static final byte[] DEFAULT_BYTE_IMAGE_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_REQUIRED_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_REQUIRED_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MINBYTES_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MINBYTES_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_IMAGE_MAXBYTES_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_IMAGE_MAXBYTES_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_REQUIRED_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_REQUIRED_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MINBYTES_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MINBYTES_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE = "image/png";

    private static final byte[] DEFAULT_BYTE_ANY_MAXBYTES_BOB = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_BYTE_ANY_MAXBYTES_BOB = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_BYTE_TEXT_BOB = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_BOB = "BBBBBBBBBB";

    private static final String DEFAULT_BYTE_TEXT_REQUIRED_BOB = "AAAAAAAAAA";
    private static final String UPDATED_BYTE_TEXT_REQUIRED_BOB = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/field-test-service-class-and-jpa-filtering-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestServiceClassAndJpaFilteringEntityRepository fieldTestServiceClassAndJpaFilteringEntityRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestServiceClassAndJpaFilteringEntityMockMvc;

    private FieldTestServiceClassAndJpaFilteringEntity fieldTestServiceClassAndJpaFilteringEntity;

    private FieldTestServiceClassAndJpaFilteringEntity insertedFieldTestServiceClassAndJpaFilteringEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestServiceClassAndJpaFilteringEntity createEntity() {
        return new FieldTestServiceClassAndJpaFilteringEntity()
            .stringBob(DEFAULT_STRING_BOB)
            .stringRequiredBob(DEFAULT_STRING_REQUIRED_BOB)
            .stringMinlengthBob(DEFAULT_STRING_MINLENGTH_BOB)
            .stringMaxlengthBob(DEFAULT_STRING_MAXLENGTH_BOB)
            .stringPatternBob(DEFAULT_STRING_PATTERN_BOB)
            .integerBob(DEFAULT_INTEGER_BOB)
            .integerRequiredBob(DEFAULT_INTEGER_REQUIRED_BOB)
            .integerMinBob(DEFAULT_INTEGER_MIN_BOB)
            .integerMaxBob(DEFAULT_INTEGER_MAX_BOB)
            .longBob(DEFAULT_LONG_BOB)
            .longRequiredBob(DEFAULT_LONG_REQUIRED_BOB)
            .longMinBob(DEFAULT_LONG_MIN_BOB)
            .longMaxBob(DEFAULT_LONG_MAX_BOB)
            .floatBob(DEFAULT_FLOAT_BOB)
            .floatRequiredBob(DEFAULT_FLOAT_REQUIRED_BOB)
            .floatMinBob(DEFAULT_FLOAT_MIN_BOB)
            .floatMaxBob(DEFAULT_FLOAT_MAX_BOB)
            .doubleRequiredBob(DEFAULT_DOUBLE_REQUIRED_BOB)
            .doubleMinBob(DEFAULT_DOUBLE_MIN_BOB)
            .doubleMaxBob(DEFAULT_DOUBLE_MAX_BOB)
            .bigDecimalRequiredBob(DEFAULT_BIG_DECIMAL_REQUIRED_BOB)
            .bigDecimalMinBob(DEFAULT_BIG_DECIMAL_MIN_BOB)
            .bigDecimalMaxBob(DEFAULT_BIG_DECIMAL_MAX_BOB)
            .localDateBob(DEFAULT_LOCAL_DATE_BOB)
            .localDateRequiredBob(DEFAULT_LOCAL_DATE_REQUIRED_BOB)
            .instantBob(DEFAULT_INSTANT_BOB)
            .instanteRequiredBob(DEFAULT_INSTANTE_REQUIRED_BOB)
            .zonedDateTimeBob(DEFAULT_ZONED_DATE_TIME_BOB)
            .zonedDateTimeRequiredBob(DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB)
            .localTimeBob(DEFAULT_LOCAL_TIME_BOB)
            .localTimeRequiredBob(DEFAULT_LOCAL_TIME_REQUIRED_BOB)
            .durationBob(DEFAULT_DURATION_BOB)
            .durationRequiredBob(DEFAULT_DURATION_REQUIRED_BOB)
            .booleanBob(DEFAULT_BOOLEAN_BOB)
            .booleanRequiredBob(DEFAULT_BOOLEAN_REQUIRED_BOB)
            .enumBob(DEFAULT_ENUM_BOB)
            .enumRequiredBob(DEFAULT_ENUM_REQUIRED_BOB)
            .uuidBob(DEFAULT_UUID_BOB)
            .uuidRequiredBob(DEFAULT_UUID_REQUIRED_BOB)
            .byteImageBob(DEFAULT_BYTE_IMAGE_BOB)
            .byteImageBobContentType(DEFAULT_BYTE_IMAGE_BOB_CONTENT_TYPE)
            .byteImageRequiredBob(DEFAULT_BYTE_IMAGE_REQUIRED_BOB)
            .byteImageRequiredBobContentType(DEFAULT_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)
            .byteImageMinbytesBob(DEFAULT_BYTE_IMAGE_MINBYTES_BOB)
            .byteImageMinbytesBobContentType(DEFAULT_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)
            .byteImageMaxbytesBob(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB)
            .byteImageMaxbytesBobContentType(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)
            .byteAnyBob(DEFAULT_BYTE_ANY_BOB)
            .byteAnyBobContentType(DEFAULT_BYTE_ANY_BOB_CONTENT_TYPE)
            .byteAnyRequiredBob(DEFAULT_BYTE_ANY_REQUIRED_BOB)
            .byteAnyRequiredBobContentType(DEFAULT_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)
            .byteAnyMinbytesBob(DEFAULT_BYTE_ANY_MINBYTES_BOB)
            .byteAnyMinbytesBobContentType(DEFAULT_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)
            .byteAnyMaxbytesBob(DEFAULT_BYTE_ANY_MAXBYTES_BOB)
            .byteAnyMaxbytesBobContentType(DEFAULT_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)
            .byteTextBob(DEFAULT_BYTE_TEXT_BOB)
            .byteTextRequiredBob(DEFAULT_BYTE_TEXT_REQUIRED_BOB);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestServiceClassAndJpaFilteringEntity createUpdatedEntity() {
        return new FieldTestServiceClassAndJpaFilteringEntity()
            .stringBob(UPDATED_STRING_BOB)
            .stringRequiredBob(UPDATED_STRING_REQUIRED_BOB)
            .stringMinlengthBob(UPDATED_STRING_MINLENGTH_BOB)
            .stringMaxlengthBob(UPDATED_STRING_MAXLENGTH_BOB)
            .stringPatternBob(UPDATED_STRING_PATTERN_BOB)
            .integerBob(UPDATED_INTEGER_BOB)
            .integerRequiredBob(UPDATED_INTEGER_REQUIRED_BOB)
            .integerMinBob(UPDATED_INTEGER_MIN_BOB)
            .integerMaxBob(UPDATED_INTEGER_MAX_BOB)
            .longBob(UPDATED_LONG_BOB)
            .longRequiredBob(UPDATED_LONG_REQUIRED_BOB)
            .longMinBob(UPDATED_LONG_MIN_BOB)
            .longMaxBob(UPDATED_LONG_MAX_BOB)
            .floatBob(UPDATED_FLOAT_BOB)
            .floatRequiredBob(UPDATED_FLOAT_REQUIRED_BOB)
            .floatMinBob(UPDATED_FLOAT_MIN_BOB)
            .floatMaxBob(UPDATED_FLOAT_MAX_BOB)
            .doubleRequiredBob(UPDATED_DOUBLE_REQUIRED_BOB)
            .doubleMinBob(UPDATED_DOUBLE_MIN_BOB)
            .doubleMaxBob(UPDATED_DOUBLE_MAX_BOB)
            .bigDecimalRequiredBob(UPDATED_BIG_DECIMAL_REQUIRED_BOB)
            .bigDecimalMinBob(UPDATED_BIG_DECIMAL_MIN_BOB)
            .bigDecimalMaxBob(UPDATED_BIG_DECIMAL_MAX_BOB)
            .localDateBob(UPDATED_LOCAL_DATE_BOB)
            .localDateRequiredBob(UPDATED_LOCAL_DATE_REQUIRED_BOB)
            .instantBob(UPDATED_INSTANT_BOB)
            .instanteRequiredBob(UPDATED_INSTANTE_REQUIRED_BOB)
            .zonedDateTimeBob(UPDATED_ZONED_DATE_TIME_BOB)
            .zonedDateTimeRequiredBob(UPDATED_ZONED_DATE_TIME_REQUIRED_BOB)
            .localTimeBob(UPDATED_LOCAL_TIME_BOB)
            .localTimeRequiredBob(UPDATED_LOCAL_TIME_REQUIRED_BOB)
            .durationBob(UPDATED_DURATION_BOB)
            .durationRequiredBob(UPDATED_DURATION_REQUIRED_BOB)
            .booleanBob(UPDATED_BOOLEAN_BOB)
            .booleanRequiredBob(UPDATED_BOOLEAN_REQUIRED_BOB)
            .enumBob(UPDATED_ENUM_BOB)
            .enumRequiredBob(UPDATED_ENUM_REQUIRED_BOB)
            .uuidBob(UPDATED_UUID_BOB)
            .uuidRequiredBob(UPDATED_UUID_REQUIRED_BOB)
            .byteImageBob(UPDATED_BYTE_IMAGE_BOB)
            .byteImageBobContentType(UPDATED_BYTE_IMAGE_BOB_CONTENT_TYPE)
            .byteImageRequiredBob(UPDATED_BYTE_IMAGE_REQUIRED_BOB)
            .byteImageRequiredBobContentType(UPDATED_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)
            .byteImageMinbytesBob(UPDATED_BYTE_IMAGE_MINBYTES_BOB)
            .byteImageMinbytesBobContentType(UPDATED_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)
            .byteImageMaxbytesBob(UPDATED_BYTE_IMAGE_MAXBYTES_BOB)
            .byteImageMaxbytesBobContentType(UPDATED_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)
            .byteAnyBob(UPDATED_BYTE_ANY_BOB)
            .byteAnyBobContentType(UPDATED_BYTE_ANY_BOB_CONTENT_TYPE)
            .byteAnyRequiredBob(UPDATED_BYTE_ANY_REQUIRED_BOB)
            .byteAnyRequiredBobContentType(UPDATED_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)
            .byteAnyMinbytesBob(UPDATED_BYTE_ANY_MINBYTES_BOB)
            .byteAnyMinbytesBobContentType(UPDATED_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)
            .byteAnyMaxbytesBob(UPDATED_BYTE_ANY_MAXBYTES_BOB)
            .byteAnyMaxbytesBobContentType(UPDATED_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)
            .byteTextBob(UPDATED_BYTE_TEXT_BOB)
            .byteTextRequiredBob(UPDATED_BYTE_TEXT_REQUIRED_BOB);
    }

    @BeforeEach
    void initTest() {
        fieldTestServiceClassAndJpaFilteringEntity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestServiceClassAndJpaFilteringEntity != null) {
            fieldTestServiceClassAndJpaFilteringEntityRepository.delete(insertedFieldTestServiceClassAndJpaFilteringEntity);
            insertedFieldTestServiceClassAndJpaFilteringEntity = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestServiceClassAndJpaFilteringEntity
        var returnedFieldTestServiceClassAndJpaFilteringEntity = om.readValue(
            restFieldTestServiceClassAndJpaFilteringEntityMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestServiceClassAndJpaFilteringEntity.class
        );

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestServiceClassAndJpaFilteringEntityUpdatableFieldsEquals(
            returnedFieldTestServiceClassAndJpaFilteringEntity,
            getPersistedFieldTestServiceClassAndJpaFilteringEntity(returnedFieldTestServiceClassAndJpaFilteringEntity)
        );

        insertedFieldTestServiceClassAndJpaFilteringEntity = returnedFieldTestServiceClassAndJpaFilteringEntity;
    }

    @Test
    @Transactional
    void createFieldTestServiceClassAndJpaFilteringEntityWithExistingId() throws Exception {
        // Create the FieldTestServiceClassAndJpaFilteringEntity with an existing ID
        fieldTestServiceClassAndJpaFilteringEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStringRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setStringRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIntegerRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setIntegerRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLongRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setLongRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFloatRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setFloatRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoubleRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setDoubleRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBigDecimalRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setBigDecimalRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalDateRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setLocalDateRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInstanteRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setInstanteRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkZonedDateTimeRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setZonedDateTimeRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLocalTimeRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setLocalTimeRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setDurationRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBooleanRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setBooleanRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnumRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setEnumRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUuidRequiredBobIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fieldTestServiceClassAndJpaFilteringEntity.setUuidRequiredBob(null);

        // Create the FieldTestServiceClassAndJpaFilteringEntity, which fails.

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntities() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestServiceClassAndJpaFilteringEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringBob").value(hasItem(DEFAULT_STRING_BOB)))
            .andExpect(jsonPath("$.[*].stringRequiredBob").value(hasItem(DEFAULT_STRING_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].stringMinlengthBob").value(hasItem(DEFAULT_STRING_MINLENGTH_BOB)))
            .andExpect(jsonPath("$.[*].stringMaxlengthBob").value(hasItem(DEFAULT_STRING_MAXLENGTH_BOB)))
            .andExpect(jsonPath("$.[*].stringPatternBob").value(hasItem(DEFAULT_STRING_PATTERN_BOB)))
            .andExpect(jsonPath("$.[*].integerBob").value(hasItem(DEFAULT_INTEGER_BOB)))
            .andExpect(jsonPath("$.[*].integerRequiredBob").value(hasItem(DEFAULT_INTEGER_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].integerMinBob").value(hasItem(DEFAULT_INTEGER_MIN_BOB)))
            .andExpect(jsonPath("$.[*].integerMaxBob").value(hasItem(DEFAULT_INTEGER_MAX_BOB)))
            .andExpect(jsonPath("$.[*].longBob").value(hasItem(DEFAULT_LONG_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredBob").value(hasItem(DEFAULT_LONG_REQUIRED_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longMinBob").value(hasItem(DEFAULT_LONG_MIN_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longMaxBob").value(hasItem(DEFAULT_LONG_MAX_BOB.intValue())))
            .andExpect(jsonPath("$.[*].floatBob").value(hasItem(DEFAULT_FLOAT_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredBob").value(hasItem(DEFAULT_FLOAT_REQUIRED_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinBob").value(hasItem(DEFAULT_FLOAT_MIN_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxBob").value(hasItem(DEFAULT_FLOAT_MAX_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredBob").value(hasItem(DEFAULT_DOUBLE_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].doubleMinBob").value(hasItem(DEFAULT_DOUBLE_MIN_BOB)))
            .andExpect(jsonPath("$.[*].doubleMaxBob").value(hasItem(DEFAULT_DOUBLE_MAX_BOB)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_BOB))))
            .andExpect(jsonPath("$.[*].bigDecimalMinBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_BOB))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_BOB))))
            .andExpect(jsonPath("$.[*].localDateBob").value(hasItem(DEFAULT_LOCAL_DATE_BOB.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredBob").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].instantBob").value(hasItem(DEFAULT_INSTANT_BOB.toString())))
            .andExpect(jsonPath("$.[*].instanteRequiredBob").value(hasItem(DEFAULT_INSTANTE_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeBob").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_BOB))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredBob").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB))))
            .andExpect(jsonPath("$.[*].localTimeBob").value(hasItem(DEFAULT_LOCAL_TIME_BOB.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredBob").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_BOB.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationBob").value(hasItem(DEFAULT_DURATION_BOB.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredBob").value(hasItem(DEFAULT_DURATION_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].booleanBob").value(hasItem(DEFAULT_BOOLEAN_BOB)))
            .andExpect(jsonPath("$.[*].booleanRequiredBob").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].enumBob").value(hasItem(DEFAULT_ENUM_BOB.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredBob").value(hasItem(DEFAULT_ENUM_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].uuidBob").value(hasItem(DEFAULT_UUID_BOB.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredBob").value(hasItem(DEFAULT_UUID_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].byteImageBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_BOB_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_BOB))))
            .andExpect(jsonPath("$.[*].byteImageRequiredBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyBobContentType").value(hasItem(DEFAULT_BYTE_ANY_BOB_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_BOB))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredBobContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesBobContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesBobContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteTextBob").value(hasItem(DEFAULT_BYTE_TEXT_BOB)))
            .andExpect(jsonPath("$.[*].byteTextRequiredBob").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_BOB)));
    }

    @Test
    @Transactional
    void getFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get the fieldTestServiceClassAndJpaFilteringEntity
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestServiceClassAndJpaFilteringEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestServiceClassAndJpaFilteringEntity.getId().intValue()))
            .andExpect(jsonPath("$.stringBob").value(DEFAULT_STRING_BOB))
            .andExpect(jsonPath("$.stringRequiredBob").value(DEFAULT_STRING_REQUIRED_BOB))
            .andExpect(jsonPath("$.stringMinlengthBob").value(DEFAULT_STRING_MINLENGTH_BOB))
            .andExpect(jsonPath("$.stringMaxlengthBob").value(DEFAULT_STRING_MAXLENGTH_BOB))
            .andExpect(jsonPath("$.stringPatternBob").value(DEFAULT_STRING_PATTERN_BOB))
            .andExpect(jsonPath("$.integerBob").value(DEFAULT_INTEGER_BOB))
            .andExpect(jsonPath("$.integerRequiredBob").value(DEFAULT_INTEGER_REQUIRED_BOB))
            .andExpect(jsonPath("$.integerMinBob").value(DEFAULT_INTEGER_MIN_BOB))
            .andExpect(jsonPath("$.integerMaxBob").value(DEFAULT_INTEGER_MAX_BOB))
            .andExpect(jsonPath("$.longBob").value(DEFAULT_LONG_BOB.intValue()))
            .andExpect(jsonPath("$.longRequiredBob").value(DEFAULT_LONG_REQUIRED_BOB.intValue()))
            .andExpect(jsonPath("$.longMinBob").value(DEFAULT_LONG_MIN_BOB.intValue()))
            .andExpect(jsonPath("$.longMaxBob").value(DEFAULT_LONG_MAX_BOB.intValue()))
            .andExpect(jsonPath("$.floatBob").value(DEFAULT_FLOAT_BOB.doubleValue()))
            .andExpect(jsonPath("$.floatRequiredBob").value(DEFAULT_FLOAT_REQUIRED_BOB.doubleValue()))
            .andExpect(jsonPath("$.floatMinBob").value(DEFAULT_FLOAT_MIN_BOB.doubleValue()))
            .andExpect(jsonPath("$.floatMaxBob").value(DEFAULT_FLOAT_MAX_BOB.doubleValue()))
            .andExpect(jsonPath("$.doubleRequiredBob").value(DEFAULT_DOUBLE_REQUIRED_BOB))
            .andExpect(jsonPath("$.doubleMinBob").value(DEFAULT_DOUBLE_MIN_BOB))
            .andExpect(jsonPath("$.doubleMaxBob").value(DEFAULT_DOUBLE_MAX_BOB))
            .andExpect(jsonPath("$.bigDecimalRequiredBob").value(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_BOB)))
            .andExpect(jsonPath("$.bigDecimalMinBob").value(sameNumber(DEFAULT_BIG_DECIMAL_MIN_BOB)))
            .andExpect(jsonPath("$.bigDecimalMaxBob").value(sameNumber(DEFAULT_BIG_DECIMAL_MAX_BOB)))
            .andExpect(jsonPath("$.localDateBob").value(DEFAULT_LOCAL_DATE_BOB.toString()))
            .andExpect(jsonPath("$.localDateRequiredBob").value(DEFAULT_LOCAL_DATE_REQUIRED_BOB.toString()))
            .andExpect(jsonPath("$.instantBob").value(DEFAULT_INSTANT_BOB.toString()))
            .andExpect(jsonPath("$.instanteRequiredBob").value(DEFAULT_INSTANTE_REQUIRED_BOB.toString()))
            .andExpect(jsonPath("$.zonedDateTimeBob").value(sameInstant(DEFAULT_ZONED_DATE_TIME_BOB)))
            .andExpect(jsonPath("$.zonedDateTimeRequiredBob").value(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB)))
            .andExpect(jsonPath("$.localTimeBob").value(DEFAULT_LOCAL_TIME_BOB.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.localTimeRequiredBob").value(DEFAULT_LOCAL_TIME_REQUIRED_BOB.format(LOCAL_DATE_TIME_FORMAT)))
            .andExpect(jsonPath("$.durationBob").value(DEFAULT_DURATION_BOB.toString()))
            .andExpect(jsonPath("$.durationRequiredBob").value(DEFAULT_DURATION_REQUIRED_BOB.toString()))
            .andExpect(jsonPath("$.booleanBob").value(DEFAULT_BOOLEAN_BOB))
            .andExpect(jsonPath("$.booleanRequiredBob").value(DEFAULT_BOOLEAN_REQUIRED_BOB))
            .andExpect(jsonPath("$.enumBob").value(DEFAULT_ENUM_BOB.toString()))
            .andExpect(jsonPath("$.enumRequiredBob").value(DEFAULT_ENUM_REQUIRED_BOB.toString()))
            .andExpect(jsonPath("$.uuidBob").value(DEFAULT_UUID_BOB.toString()))
            .andExpect(jsonPath("$.uuidRequiredBob").value(DEFAULT_UUID_REQUIRED_BOB.toString()))
            .andExpect(jsonPath("$.byteImageBobContentType").value(DEFAULT_BYTE_IMAGE_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_BOB)))
            .andExpect(jsonPath("$.byteImageRequiredBobContentType").value(DEFAULT_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageRequiredBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_BOB)))
            .andExpect(jsonPath("$.byteImageMinbytesBobContentType").value(DEFAULT_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMinbytesBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_BOB)))
            .andExpect(jsonPath("$.byteImageMaxbytesBobContentType").value(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteImageMaxbytesBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB)))
            .andExpect(jsonPath("$.byteAnyBobContentType").value(DEFAULT_BYTE_ANY_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_BOB)))
            .andExpect(jsonPath("$.byteAnyRequiredBobContentType").value(DEFAULT_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyRequiredBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_BOB)))
            .andExpect(jsonPath("$.byteAnyMinbytesBobContentType").value(DEFAULT_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMinbytesBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_BOB)))
            .andExpect(jsonPath("$.byteAnyMaxbytesBobContentType").value(DEFAULT_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE))
            .andExpect(jsonPath("$.byteAnyMaxbytesBob").value(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_BOB)))
            .andExpect(jsonPath("$.byteTextBob").value(DEFAULT_BYTE_TEXT_BOB))
            .andExpect(jsonPath("$.byteTextRequiredBob").value(DEFAULT_BYTE_TEXT_REQUIRED_BOB));
    }

    @Test
    @Transactional
    void getFieldTestServiceClassAndJpaFilteringEntitiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        Long id = fieldTestServiceClassAndJpaFilteringEntity.getId();

        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringBob.equals=" + DEFAULT_STRING_BOB,
            "stringBob.equals=" + UPDATED_STRING_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringBob.in=" + DEFAULT_STRING_BOB + "," + UPDATED_STRING_BOB,
            "stringBob.in=" + UPDATED_STRING_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("stringBob.specified=true", "stringBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringBobContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringBob contains
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringBob.contains=" + DEFAULT_STRING_BOB,
            "stringBob.contains=" + UPDATED_STRING_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringBobNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringBob does not contain
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringBob.doesNotContain=" + UPDATED_STRING_BOB,
            "stringBob.doesNotContain=" + DEFAULT_STRING_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringRequiredBob.equals=" + DEFAULT_STRING_REQUIRED_BOB,
            "stringRequiredBob.equals=" + UPDATED_STRING_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringRequiredBob.in=" + DEFAULT_STRING_REQUIRED_BOB + "," + UPDATED_STRING_REQUIRED_BOB,
            "stringRequiredBob.in=" + UPDATED_STRING_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("stringRequiredBob.specified=true", "stringRequiredBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringRequiredBobContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringRequiredBob contains
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringRequiredBob.contains=" + DEFAULT_STRING_REQUIRED_BOB,
            "stringRequiredBob.contains=" + UPDATED_STRING_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringRequiredBobNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringRequiredBob does not contain
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringRequiredBob.doesNotContain=" + UPDATED_STRING_REQUIRED_BOB,
            "stringRequiredBob.doesNotContain=" + DEFAULT_STRING_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMinlengthBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMinlengthBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMinlengthBob.equals=" + DEFAULT_STRING_MINLENGTH_BOB,
            "stringMinlengthBob.equals=" + UPDATED_STRING_MINLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMinlengthBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMinlengthBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMinlengthBob.in=" + DEFAULT_STRING_MINLENGTH_BOB + "," + UPDATED_STRING_MINLENGTH_BOB,
            "stringMinlengthBob.in=" + UPDATED_STRING_MINLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMinlengthBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMinlengthBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMinlengthBob.specified=true",
            "stringMinlengthBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMinlengthBobContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMinlengthBob contains
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMinlengthBob.contains=" + DEFAULT_STRING_MINLENGTH_BOB,
            "stringMinlengthBob.contains=" + UPDATED_STRING_MINLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMinlengthBobNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMinlengthBob does not contain
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMinlengthBob.doesNotContain=" + UPDATED_STRING_MINLENGTH_BOB,
            "stringMinlengthBob.doesNotContain=" + DEFAULT_STRING_MINLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMaxlengthBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMaxlengthBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMaxlengthBob.equals=" + DEFAULT_STRING_MAXLENGTH_BOB,
            "stringMaxlengthBob.equals=" + UPDATED_STRING_MAXLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMaxlengthBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMaxlengthBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMaxlengthBob.in=" + DEFAULT_STRING_MAXLENGTH_BOB + "," + UPDATED_STRING_MAXLENGTH_BOB,
            "stringMaxlengthBob.in=" + UPDATED_STRING_MAXLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMaxlengthBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMaxlengthBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMaxlengthBob.specified=true",
            "stringMaxlengthBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMaxlengthBobContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMaxlengthBob contains
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMaxlengthBob.contains=" + DEFAULT_STRING_MAXLENGTH_BOB,
            "stringMaxlengthBob.contains=" + UPDATED_STRING_MAXLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringMaxlengthBobNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringMaxlengthBob does not contain
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringMaxlengthBob.doesNotContain=" + UPDATED_STRING_MAXLENGTH_BOB,
            "stringMaxlengthBob.doesNotContain=" + DEFAULT_STRING_MAXLENGTH_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringPatternBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringPatternBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringPatternBob.equals=" + DEFAULT_STRING_PATTERN_BOB,
            "stringPatternBob.equals=" + UPDATED_STRING_PATTERN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringPatternBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringPatternBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringPatternBob.in=" + DEFAULT_STRING_PATTERN_BOB + "," + UPDATED_STRING_PATTERN_BOB,
            "stringPatternBob.in=" + UPDATED_STRING_PATTERN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringPatternBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringPatternBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("stringPatternBob.specified=true", "stringPatternBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringPatternBobContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringPatternBob contains
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringPatternBob.contains=" + DEFAULT_STRING_PATTERN_BOB,
            "stringPatternBob.contains=" + UPDATED_STRING_PATTERN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByStringPatternBobNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where stringPatternBob does not contain
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "stringPatternBob.doesNotContain=" + UPDATED_STRING_PATTERN_BOB,
            "stringPatternBob.doesNotContain=" + DEFAULT_STRING_PATTERN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.equals=" + DEFAULT_INTEGER_BOB,
            "integerBob.equals=" + UPDATED_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.in=" + DEFAULT_INTEGER_BOB + "," + UPDATED_INTEGER_BOB,
            "integerBob.in=" + UPDATED_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("integerBob.specified=true", "integerBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.greaterThanOrEqual=" + DEFAULT_INTEGER_BOB,
            "integerBob.greaterThanOrEqual=" + UPDATED_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.lessThanOrEqual=" + DEFAULT_INTEGER_BOB,
            "integerBob.lessThanOrEqual=" + SMALLER_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.lessThan=" + UPDATED_INTEGER_BOB,
            "integerBob.lessThan=" + DEFAULT_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerBob.greaterThan=" + SMALLER_INTEGER_BOB,
            "integerBob.greaterThan=" + DEFAULT_INTEGER_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.equals=" + DEFAULT_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.equals=" + UPDATED_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.in=" + DEFAULT_INTEGER_REQUIRED_BOB + "," + UPDATED_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.in=" + UPDATED_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.specified=true",
            "integerRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.greaterThanOrEqual=" + DEFAULT_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.greaterThanOrEqual=" + UPDATED_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.lessThanOrEqual=" + DEFAULT_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.lessThanOrEqual=" + SMALLER_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.lessThan=" + UPDATED_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.lessThan=" + DEFAULT_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerRequiredBob.greaterThan=" + SMALLER_INTEGER_REQUIRED_BOB,
            "integerRequiredBob.greaterThan=" + DEFAULT_INTEGER_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.equals=" + DEFAULT_INTEGER_MIN_BOB,
            "integerMinBob.equals=" + UPDATED_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.in=" + DEFAULT_INTEGER_MIN_BOB + "," + UPDATED_INTEGER_MIN_BOB,
            "integerMinBob.in=" + UPDATED_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("integerMinBob.specified=true", "integerMinBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.greaterThanOrEqual=" + DEFAULT_INTEGER_MIN_BOB,
            "integerMinBob.greaterThanOrEqual=" + UPDATED_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.lessThanOrEqual=" + DEFAULT_INTEGER_MIN_BOB,
            "integerMinBob.lessThanOrEqual=" + SMALLER_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.lessThan=" + UPDATED_INTEGER_MIN_BOB,
            "integerMinBob.lessThan=" + DEFAULT_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMinBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMinBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMinBob.greaterThan=" + SMALLER_INTEGER_MIN_BOB,
            "integerMinBob.greaterThan=" + DEFAULT_INTEGER_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.equals=" + DEFAULT_INTEGER_MAX_BOB,
            "integerMaxBob.equals=" + UPDATED_INTEGER_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.in=" + DEFAULT_INTEGER_MAX_BOB + "," + UPDATED_INTEGER_MAX_BOB,
            "integerMaxBob.in=" + UPDATED_INTEGER_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("integerMaxBob.specified=true", "integerMaxBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.greaterThanOrEqual=" + DEFAULT_INTEGER_MAX_BOB,
            "integerMaxBob.greaterThanOrEqual=" + (DEFAULT_INTEGER_MAX_BOB + 1)
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.lessThanOrEqual=" + DEFAULT_INTEGER_MAX_BOB,
            "integerMaxBob.lessThanOrEqual=" + SMALLER_INTEGER_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.lessThan=" + (DEFAULT_INTEGER_MAX_BOB + 1),
            "integerMaxBob.lessThan=" + DEFAULT_INTEGER_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByIntegerMaxBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where integerMaxBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "integerMaxBob.greaterThan=" + SMALLER_INTEGER_MAX_BOB,
            "integerMaxBob.greaterThan=" + DEFAULT_INTEGER_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.equals=" + DEFAULT_LONG_BOB,
            "longBob.equals=" + UPDATED_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.in=" + DEFAULT_LONG_BOB + "," + UPDATED_LONG_BOB,
            "longBob.in=" + UPDATED_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("longBob.specified=true", "longBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.greaterThanOrEqual=" + DEFAULT_LONG_BOB,
            "longBob.greaterThanOrEqual=" + UPDATED_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.lessThanOrEqual=" + DEFAULT_LONG_BOB,
            "longBob.lessThanOrEqual=" + SMALLER_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.lessThan=" + UPDATED_LONG_BOB,
            "longBob.lessThan=" + DEFAULT_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longBob.greaterThan=" + SMALLER_LONG_BOB,
            "longBob.greaterThan=" + DEFAULT_LONG_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.equals=" + DEFAULT_LONG_REQUIRED_BOB,
            "longRequiredBob.equals=" + UPDATED_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.in=" + DEFAULT_LONG_REQUIRED_BOB + "," + UPDATED_LONG_REQUIRED_BOB,
            "longRequiredBob.in=" + UPDATED_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("longRequiredBob.specified=true", "longRequiredBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.greaterThanOrEqual=" + DEFAULT_LONG_REQUIRED_BOB,
            "longRequiredBob.greaterThanOrEqual=" + UPDATED_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.lessThanOrEqual=" + DEFAULT_LONG_REQUIRED_BOB,
            "longRequiredBob.lessThanOrEqual=" + SMALLER_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.lessThan=" + UPDATED_LONG_REQUIRED_BOB,
            "longRequiredBob.lessThan=" + DEFAULT_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longRequiredBob.greaterThan=" + SMALLER_LONG_REQUIRED_BOB,
            "longRequiredBob.greaterThan=" + DEFAULT_LONG_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.equals=" + DEFAULT_LONG_MIN_BOB,
            "longMinBob.equals=" + UPDATED_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.in=" + DEFAULT_LONG_MIN_BOB + "," + UPDATED_LONG_MIN_BOB,
            "longMinBob.in=" + UPDATED_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("longMinBob.specified=true", "longMinBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.greaterThanOrEqual=" + DEFAULT_LONG_MIN_BOB,
            "longMinBob.greaterThanOrEqual=" + UPDATED_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.lessThanOrEqual=" + DEFAULT_LONG_MIN_BOB,
            "longMinBob.lessThanOrEqual=" + SMALLER_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.lessThan=" + UPDATED_LONG_MIN_BOB,
            "longMinBob.lessThan=" + DEFAULT_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMinBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMinBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMinBob.greaterThan=" + SMALLER_LONG_MIN_BOB,
            "longMinBob.greaterThan=" + DEFAULT_LONG_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.equals=" + DEFAULT_LONG_MAX_BOB,
            "longMaxBob.equals=" + UPDATED_LONG_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.in=" + DEFAULT_LONG_MAX_BOB + "," + UPDATED_LONG_MAX_BOB,
            "longMaxBob.in=" + UPDATED_LONG_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("longMaxBob.specified=true", "longMaxBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.greaterThanOrEqual=" + DEFAULT_LONG_MAX_BOB,
            "longMaxBob.greaterThanOrEqual=" + (DEFAULT_LONG_MAX_BOB + 1)
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.lessThanOrEqual=" + DEFAULT_LONG_MAX_BOB,
            "longMaxBob.lessThanOrEqual=" + SMALLER_LONG_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.lessThan=" + (DEFAULT_LONG_MAX_BOB + 1),
            "longMaxBob.lessThan=" + DEFAULT_LONG_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLongMaxBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where longMaxBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "longMaxBob.greaterThan=" + SMALLER_LONG_MAX_BOB,
            "longMaxBob.greaterThan=" + DEFAULT_LONG_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.equals=" + DEFAULT_FLOAT_BOB,
            "floatBob.equals=" + UPDATED_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.in=" + DEFAULT_FLOAT_BOB + "," + UPDATED_FLOAT_BOB,
            "floatBob.in=" + UPDATED_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("floatBob.specified=true", "floatBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.greaterThanOrEqual=" + DEFAULT_FLOAT_BOB,
            "floatBob.greaterThanOrEqual=" + UPDATED_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.lessThanOrEqual=" + DEFAULT_FLOAT_BOB,
            "floatBob.lessThanOrEqual=" + SMALLER_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.lessThan=" + UPDATED_FLOAT_BOB,
            "floatBob.lessThan=" + DEFAULT_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatBob.greaterThan=" + SMALLER_FLOAT_BOB,
            "floatBob.greaterThan=" + DEFAULT_FLOAT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.equals=" + DEFAULT_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.equals=" + UPDATED_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.in=" + DEFAULT_FLOAT_REQUIRED_BOB + "," + UPDATED_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.in=" + UPDATED_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("floatRequiredBob.specified=true", "floatRequiredBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.greaterThanOrEqual=" + DEFAULT_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.greaterThanOrEqual=" + UPDATED_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.lessThanOrEqual=" + DEFAULT_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.lessThanOrEqual=" + SMALLER_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.lessThan=" + UPDATED_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.lessThan=" + DEFAULT_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatRequiredBob.greaterThan=" + SMALLER_FLOAT_REQUIRED_BOB,
            "floatRequiredBob.greaterThan=" + DEFAULT_FLOAT_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.equals=" + DEFAULT_FLOAT_MIN_BOB,
            "floatMinBob.equals=" + UPDATED_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.in=" + DEFAULT_FLOAT_MIN_BOB + "," + UPDATED_FLOAT_MIN_BOB,
            "floatMinBob.in=" + UPDATED_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("floatMinBob.specified=true", "floatMinBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.greaterThanOrEqual=" + DEFAULT_FLOAT_MIN_BOB,
            "floatMinBob.greaterThanOrEqual=" + UPDATED_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.lessThanOrEqual=" + DEFAULT_FLOAT_MIN_BOB,
            "floatMinBob.lessThanOrEqual=" + SMALLER_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.lessThan=" + UPDATED_FLOAT_MIN_BOB,
            "floatMinBob.lessThan=" + DEFAULT_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMinBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMinBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMinBob.greaterThan=" + SMALLER_FLOAT_MIN_BOB,
            "floatMinBob.greaterThan=" + DEFAULT_FLOAT_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.equals=" + DEFAULT_FLOAT_MAX_BOB,
            "floatMaxBob.equals=" + UPDATED_FLOAT_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.in=" + DEFAULT_FLOAT_MAX_BOB + "," + UPDATED_FLOAT_MAX_BOB,
            "floatMaxBob.in=" + UPDATED_FLOAT_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("floatMaxBob.specified=true", "floatMaxBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.greaterThanOrEqual=" + DEFAULT_FLOAT_MAX_BOB,
            "floatMaxBob.greaterThanOrEqual=" + (DEFAULT_FLOAT_MAX_BOB + 1)
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.lessThanOrEqual=" + DEFAULT_FLOAT_MAX_BOB,
            "floatMaxBob.lessThanOrEqual=" + SMALLER_FLOAT_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.lessThan=" + (DEFAULT_FLOAT_MAX_BOB + 1),
            "floatMaxBob.lessThan=" + DEFAULT_FLOAT_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByFloatMaxBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where floatMaxBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "floatMaxBob.greaterThan=" + SMALLER_FLOAT_MAX_BOB,
            "floatMaxBob.greaterThan=" + DEFAULT_FLOAT_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.equals=" + DEFAULT_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.equals=" + UPDATED_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.in=" + DEFAULT_DOUBLE_REQUIRED_BOB + "," + UPDATED_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.in=" + UPDATED_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("doubleRequiredBob.specified=true", "doubleRequiredBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.greaterThanOrEqual=" + DEFAULT_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.greaterThanOrEqual=" + UPDATED_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.lessThanOrEqual=" + DEFAULT_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.lessThanOrEqual=" + SMALLER_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.lessThan=" + UPDATED_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.lessThan=" + DEFAULT_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleRequiredBob.greaterThan=" + SMALLER_DOUBLE_REQUIRED_BOB,
            "doubleRequiredBob.greaterThan=" + DEFAULT_DOUBLE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.equals=" + DEFAULT_DOUBLE_MIN_BOB,
            "doubleMinBob.equals=" + UPDATED_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.in=" + DEFAULT_DOUBLE_MIN_BOB + "," + UPDATED_DOUBLE_MIN_BOB,
            "doubleMinBob.in=" + UPDATED_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("doubleMinBob.specified=true", "doubleMinBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.greaterThanOrEqual=" + DEFAULT_DOUBLE_MIN_BOB,
            "doubleMinBob.greaterThanOrEqual=" + UPDATED_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.lessThanOrEqual=" + DEFAULT_DOUBLE_MIN_BOB,
            "doubleMinBob.lessThanOrEqual=" + SMALLER_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.lessThan=" + UPDATED_DOUBLE_MIN_BOB,
            "doubleMinBob.lessThan=" + DEFAULT_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMinBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMinBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMinBob.greaterThan=" + SMALLER_DOUBLE_MIN_BOB,
            "doubleMinBob.greaterThan=" + DEFAULT_DOUBLE_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.equals=" + DEFAULT_DOUBLE_MAX_BOB,
            "doubleMaxBob.equals=" + UPDATED_DOUBLE_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.in=" + DEFAULT_DOUBLE_MAX_BOB + "," + UPDATED_DOUBLE_MAX_BOB,
            "doubleMaxBob.in=" + UPDATED_DOUBLE_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("doubleMaxBob.specified=true", "doubleMaxBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.greaterThanOrEqual=" + DEFAULT_DOUBLE_MAX_BOB,
            "doubleMaxBob.greaterThanOrEqual=" + (DEFAULT_DOUBLE_MAX_BOB + 1)
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.lessThanOrEqual=" + DEFAULT_DOUBLE_MAX_BOB,
            "doubleMaxBob.lessThanOrEqual=" + SMALLER_DOUBLE_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.lessThan=" + (DEFAULT_DOUBLE_MAX_BOB + 1),
            "doubleMaxBob.lessThan=" + DEFAULT_DOUBLE_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDoubleMaxBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where doubleMaxBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "doubleMaxBob.greaterThan=" + SMALLER_DOUBLE_MAX_BOB,
            "doubleMaxBob.greaterThan=" + DEFAULT_DOUBLE_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.equals=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.equals=" + UPDATED_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.in=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB + "," + UPDATED_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.in=" + UPDATED_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.specified=true",
            "bigDecimalRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.greaterThanOrEqual=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.greaterThanOrEqual=" + UPDATED_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.lessThanOrEqual=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.lessThanOrEqual=" + SMALLER_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.lessThan=" + UPDATED_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.lessThan=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalRequiredBob.greaterThan=" + SMALLER_BIG_DECIMAL_REQUIRED_BOB,
            "bigDecimalRequiredBob.greaterThan=" + DEFAULT_BIG_DECIMAL_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.equals=" + DEFAULT_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.equals=" + UPDATED_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.in=" + DEFAULT_BIG_DECIMAL_MIN_BOB + "," + UPDATED_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.in=" + UPDATED_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("bigDecimalMinBob.specified=true", "bigDecimalMinBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.greaterThanOrEqual=" + DEFAULT_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.greaterThanOrEqual=" + UPDATED_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.lessThanOrEqual=" + DEFAULT_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.lessThanOrEqual=" + SMALLER_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.lessThan=" + UPDATED_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.lessThan=" + DEFAULT_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMinBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMinBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMinBob.greaterThan=" + SMALLER_BIG_DECIMAL_MIN_BOB,
            "bigDecimalMinBob.greaterThan=" + DEFAULT_BIG_DECIMAL_MIN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.equals=" + DEFAULT_BIG_DECIMAL_MAX_BOB,
            "bigDecimalMaxBob.equals=" + UPDATED_BIG_DECIMAL_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.in=" + DEFAULT_BIG_DECIMAL_MAX_BOB + "," + UPDATED_BIG_DECIMAL_MAX_BOB,
            "bigDecimalMaxBob.in=" + UPDATED_BIG_DECIMAL_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("bigDecimalMaxBob.specified=true", "bigDecimalMaxBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.greaterThanOrEqual=" + DEFAULT_BIG_DECIMAL_MAX_BOB,
            "bigDecimalMaxBob.greaterThanOrEqual=" + DEFAULT_BIG_DECIMAL_MAX_BOB.add(BigDecimal.ONE)
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.lessThanOrEqual=" + DEFAULT_BIG_DECIMAL_MAX_BOB,
            "bigDecimalMaxBob.lessThanOrEqual=" + SMALLER_BIG_DECIMAL_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.lessThan=" + DEFAULT_BIG_DECIMAL_MAX_BOB.add(BigDecimal.ONE),
            "bigDecimalMaxBob.lessThan=" + DEFAULT_BIG_DECIMAL_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBigDecimalMaxBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where bigDecimalMaxBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "bigDecimalMaxBob.greaterThan=" + SMALLER_BIG_DECIMAL_MAX_BOB,
            "bigDecimalMaxBob.greaterThan=" + DEFAULT_BIG_DECIMAL_MAX_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.equals=" + DEFAULT_LOCAL_DATE_BOB,
            "localDateBob.equals=" + UPDATED_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.in=" + DEFAULT_LOCAL_DATE_BOB + "," + UPDATED_LOCAL_DATE_BOB,
            "localDateBob.in=" + UPDATED_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("localDateBob.specified=true", "localDateBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.greaterThanOrEqual=" + DEFAULT_LOCAL_DATE_BOB,
            "localDateBob.greaterThanOrEqual=" + UPDATED_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.lessThanOrEqual=" + DEFAULT_LOCAL_DATE_BOB,
            "localDateBob.lessThanOrEqual=" + SMALLER_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.lessThan=" + UPDATED_LOCAL_DATE_BOB,
            "localDateBob.lessThan=" + DEFAULT_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateBob.greaterThan=" + SMALLER_LOCAL_DATE_BOB,
            "localDateBob.greaterThan=" + DEFAULT_LOCAL_DATE_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.equals=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.equals=" + UPDATED_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.in=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB + "," + UPDATED_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.in=" + UPDATED_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.specified=true",
            "localDateRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.greaterThanOrEqual=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.greaterThanOrEqual=" + UPDATED_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.lessThanOrEqual=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.lessThanOrEqual=" + SMALLER_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.lessThan=" + UPDATED_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.lessThan=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalDateRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localDateRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localDateRequiredBob.greaterThan=" + SMALLER_LOCAL_DATE_REQUIRED_BOB,
            "localDateRequiredBob.greaterThan=" + DEFAULT_LOCAL_DATE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstantBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instantBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "instantBob.equals=" + DEFAULT_INSTANT_BOB,
            "instantBob.equals=" + UPDATED_INSTANT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstantBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instantBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "instantBob.in=" + DEFAULT_INSTANT_BOB + "," + UPDATED_INSTANT_BOB,
            "instantBob.in=" + UPDATED_INSTANT_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstantBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instantBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("instantBob.specified=true", "instantBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstanteRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instanteRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "instanteRequiredBob.equals=" + DEFAULT_INSTANTE_REQUIRED_BOB,
            "instanteRequiredBob.equals=" + UPDATED_INSTANTE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstanteRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instanteRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "instanteRequiredBob.in=" + DEFAULT_INSTANTE_REQUIRED_BOB + "," + UPDATED_INSTANTE_REQUIRED_BOB,
            "instanteRequiredBob.in=" + UPDATED_INSTANTE_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByInstanteRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where instanteRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "instanteRequiredBob.specified=true",
            "instanteRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.equals=" + DEFAULT_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.equals=" + UPDATED_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.in=" + DEFAULT_ZONED_DATE_TIME_BOB + "," + UPDATED_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.in=" + UPDATED_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("zonedDateTimeBob.specified=true", "zonedDateTimeBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.greaterThanOrEqual=" + DEFAULT_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.greaterThanOrEqual=" + UPDATED_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.lessThanOrEqual=" + DEFAULT_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.lessThanOrEqual=" + SMALLER_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.lessThan=" + UPDATED_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.lessThan=" + DEFAULT_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeBob.greaterThan=" + SMALLER_ZONED_DATE_TIME_BOB,
            "zonedDateTimeBob.greaterThan=" + DEFAULT_ZONED_DATE_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.equals=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.equals=" + UPDATED_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.in=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB + "," + UPDATED_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.in=" + UPDATED_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.specified=true",
            "zonedDateTimeRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.greaterThanOrEqual=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.greaterThanOrEqual=" + UPDATED_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.lessThanOrEqual=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.lessThanOrEqual=" + SMALLER_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.lessThan=" + UPDATED_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.lessThan=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByZonedDateTimeRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where zonedDateTimeRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "zonedDateTimeRequiredBob.greaterThan=" + SMALLER_ZONED_DATE_TIME_REQUIRED_BOB,
            "zonedDateTimeRequiredBob.greaterThan=" + DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localTimeBob.equals=" + DEFAULT_LOCAL_TIME_BOB,
            "localTimeBob.equals=" + UPDATED_LOCAL_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localTimeBob.in=" + DEFAULT_LOCAL_TIME_BOB + "," + UPDATED_LOCAL_TIME_BOB,
            "localTimeBob.in=" + UPDATED_LOCAL_TIME_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("localTimeBob.specified=true", "localTimeBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localTimeRequiredBob.equals=" + DEFAULT_LOCAL_TIME_REQUIRED_BOB,
            "localTimeRequiredBob.equals=" + UPDATED_LOCAL_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localTimeRequiredBob.in=" + DEFAULT_LOCAL_TIME_REQUIRED_BOB + "," + UPDATED_LOCAL_TIME_REQUIRED_BOB,
            "localTimeRequiredBob.in=" + UPDATED_LOCAL_TIME_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByLocalTimeRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where localTimeRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "localTimeRequiredBob.specified=true",
            "localTimeRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.equals=" + DEFAULT_DURATION_BOB,
            "durationBob.equals=" + UPDATED_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.in=" + DEFAULT_DURATION_BOB + "," + UPDATED_DURATION_BOB,
            "durationBob.in=" + UPDATED_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("durationBob.specified=true", "durationBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.greaterThanOrEqual=" + DEFAULT_DURATION_BOB,
            "durationBob.greaterThanOrEqual=" + UPDATED_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.lessThanOrEqual=" + DEFAULT_DURATION_BOB,
            "durationBob.lessThanOrEqual=" + SMALLER_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.lessThan=" + UPDATED_DURATION_BOB,
            "durationBob.lessThan=" + DEFAULT_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationBob.greaterThan=" + SMALLER_DURATION_BOB,
            "durationBob.greaterThan=" + DEFAULT_DURATION_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.equals=" + DEFAULT_DURATION_REQUIRED_BOB,
            "durationRequiredBob.equals=" + UPDATED_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.in=" + DEFAULT_DURATION_REQUIRED_BOB + "," + UPDATED_DURATION_REQUIRED_BOB,
            "durationRequiredBob.in=" + UPDATED_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.specified=true",
            "durationRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob is greater than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.greaterThanOrEqual=" + DEFAULT_DURATION_REQUIRED_BOB,
            "durationRequiredBob.greaterThanOrEqual=" + UPDATED_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob is less than or equal to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.lessThanOrEqual=" + DEFAULT_DURATION_REQUIRED_BOB,
            "durationRequiredBob.lessThanOrEqual=" + SMALLER_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob is less than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.lessThan=" + UPDATED_DURATION_REQUIRED_BOB,
            "durationRequiredBob.lessThan=" + DEFAULT_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByDurationRequiredBobIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where durationRequiredBob is greater than
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "durationRequiredBob.greaterThan=" + SMALLER_DURATION_REQUIRED_BOB,
            "durationRequiredBob.greaterThan=" + DEFAULT_DURATION_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "booleanBob.equals=" + DEFAULT_BOOLEAN_BOB,
            "booleanBob.equals=" + UPDATED_BOOLEAN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "booleanBob.in=" + DEFAULT_BOOLEAN_BOB + "," + UPDATED_BOOLEAN_BOB,
            "booleanBob.in=" + UPDATED_BOOLEAN_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("booleanBob.specified=true", "booleanBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "booleanRequiredBob.equals=" + DEFAULT_BOOLEAN_REQUIRED_BOB,
            "booleanRequiredBob.equals=" + UPDATED_BOOLEAN_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "booleanRequiredBob.in=" + DEFAULT_BOOLEAN_REQUIRED_BOB + "," + UPDATED_BOOLEAN_REQUIRED_BOB,
            "booleanRequiredBob.in=" + UPDATED_BOOLEAN_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByBooleanRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where booleanRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "booleanRequiredBob.specified=true",
            "booleanRequiredBob.specified=false"
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "enumBob.equals=" + DEFAULT_ENUM_BOB,
            "enumBob.equals=" + UPDATED_ENUM_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "enumBob.in=" + DEFAULT_ENUM_BOB + "," + UPDATED_ENUM_BOB,
            "enumBob.in=" + UPDATED_ENUM_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("enumBob.specified=true", "enumBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "enumRequiredBob.equals=" + DEFAULT_ENUM_REQUIRED_BOB,
            "enumRequiredBob.equals=" + UPDATED_ENUM_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "enumRequiredBob.in=" + DEFAULT_ENUM_REQUIRED_BOB + "," + UPDATED_ENUM_REQUIRED_BOB,
            "enumRequiredBob.in=" + UPDATED_ENUM_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByEnumRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where enumRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("enumRequiredBob.specified=true", "enumRequiredBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "uuidBob.equals=" + DEFAULT_UUID_BOB,
            "uuidBob.equals=" + UPDATED_UUID_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "uuidBob.in=" + DEFAULT_UUID_BOB + "," + UPDATED_UUID_BOB,
            "uuidBob.in=" + UPDATED_UUID_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("uuidBob.specified=true", "uuidBob.specified=false");
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidRequiredBobIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidRequiredBob equals to
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "uuidRequiredBob.equals=" + DEFAULT_UUID_REQUIRED_BOB,
            "uuidRequiredBob.equals=" + UPDATED_UUID_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidRequiredBobIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidRequiredBob in
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(
            "uuidRequiredBob.in=" + DEFAULT_UUID_REQUIRED_BOB + "," + UPDATED_UUID_REQUIRED_BOB,
            "uuidRequiredBob.in=" + UPDATED_UUID_REQUIRED_BOB
        );
    }

    @Test
    @Transactional
    void getAllFieldTestServiceClassAndJpaFilteringEntitiesByUuidRequiredBobIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        // Get all the fieldTestServiceClassAndJpaFilteringEntityList where uuidRequiredBob is not null
        defaultFieldTestServiceClassAndJpaFilteringEntityFiltering("uuidRequiredBob.specified=true", "uuidRequiredBob.specified=false");
    }

    private void defaultFieldTestServiceClassAndJpaFilteringEntityFiltering(String shouldBeFound, String shouldNotBeFound)
        throws Exception {
        defaultFieldTestServiceClassAndJpaFilteringEntityShouldBeFound(shouldBeFound);
        defaultFieldTestServiceClassAndJpaFilteringEntityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFieldTestServiceClassAndJpaFilteringEntityShouldBeFound(String filter) throws Exception {
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestServiceClassAndJpaFilteringEntity.getId().intValue())))
            .andExpect(jsonPath("$.[*].stringBob").value(hasItem(DEFAULT_STRING_BOB)))
            .andExpect(jsonPath("$.[*].stringRequiredBob").value(hasItem(DEFAULT_STRING_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].stringMinlengthBob").value(hasItem(DEFAULT_STRING_MINLENGTH_BOB)))
            .andExpect(jsonPath("$.[*].stringMaxlengthBob").value(hasItem(DEFAULT_STRING_MAXLENGTH_BOB)))
            .andExpect(jsonPath("$.[*].stringPatternBob").value(hasItem(DEFAULT_STRING_PATTERN_BOB)))
            .andExpect(jsonPath("$.[*].integerBob").value(hasItem(DEFAULT_INTEGER_BOB)))
            .andExpect(jsonPath("$.[*].integerRequiredBob").value(hasItem(DEFAULT_INTEGER_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].integerMinBob").value(hasItem(DEFAULT_INTEGER_MIN_BOB)))
            .andExpect(jsonPath("$.[*].integerMaxBob").value(hasItem(DEFAULT_INTEGER_MAX_BOB)))
            .andExpect(jsonPath("$.[*].longBob").value(hasItem(DEFAULT_LONG_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longRequiredBob").value(hasItem(DEFAULT_LONG_REQUIRED_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longMinBob").value(hasItem(DEFAULT_LONG_MIN_BOB.intValue())))
            .andExpect(jsonPath("$.[*].longMaxBob").value(hasItem(DEFAULT_LONG_MAX_BOB.intValue())))
            .andExpect(jsonPath("$.[*].floatBob").value(hasItem(DEFAULT_FLOAT_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatRequiredBob").value(hasItem(DEFAULT_FLOAT_REQUIRED_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMinBob").value(hasItem(DEFAULT_FLOAT_MIN_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].floatMaxBob").value(hasItem(DEFAULT_FLOAT_MAX_BOB.doubleValue())))
            .andExpect(jsonPath("$.[*].doubleRequiredBob").value(hasItem(DEFAULT_DOUBLE_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].doubleMinBob").value(hasItem(DEFAULT_DOUBLE_MIN_BOB)))
            .andExpect(jsonPath("$.[*].doubleMaxBob").value(hasItem(DEFAULT_DOUBLE_MAX_BOB)))
            .andExpect(jsonPath("$.[*].bigDecimalRequiredBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_REQUIRED_BOB))))
            .andExpect(jsonPath("$.[*].bigDecimalMinBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MIN_BOB))))
            .andExpect(jsonPath("$.[*].bigDecimalMaxBob").value(hasItem(sameNumber(DEFAULT_BIG_DECIMAL_MAX_BOB))))
            .andExpect(jsonPath("$.[*].localDateBob").value(hasItem(DEFAULT_LOCAL_DATE_BOB.toString())))
            .andExpect(jsonPath("$.[*].localDateRequiredBob").value(hasItem(DEFAULT_LOCAL_DATE_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].instantBob").value(hasItem(DEFAULT_INSTANT_BOB.toString())))
            .andExpect(jsonPath("$.[*].instanteRequiredBob").value(hasItem(DEFAULT_INSTANTE_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].zonedDateTimeBob").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_BOB))))
            .andExpect(jsonPath("$.[*].zonedDateTimeRequiredBob").value(hasItem(sameInstant(DEFAULT_ZONED_DATE_TIME_REQUIRED_BOB))))
            .andExpect(jsonPath("$.[*].localTimeBob").value(hasItem(DEFAULT_LOCAL_TIME_BOB.format(LOCAL_DATE_TIME_FORMAT))))
            .andExpect(
                jsonPath("$.[*].localTimeRequiredBob").value(hasItem(DEFAULT_LOCAL_TIME_REQUIRED_BOB.format(LOCAL_DATE_TIME_FORMAT)))
            )
            .andExpect(jsonPath("$.[*].durationBob").value(hasItem(DEFAULT_DURATION_BOB.toString())))
            .andExpect(jsonPath("$.[*].durationRequiredBob").value(hasItem(DEFAULT_DURATION_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].booleanBob").value(hasItem(DEFAULT_BOOLEAN_BOB)))
            .andExpect(jsonPath("$.[*].booleanRequiredBob").value(hasItem(DEFAULT_BOOLEAN_REQUIRED_BOB)))
            .andExpect(jsonPath("$.[*].enumBob").value(hasItem(DEFAULT_ENUM_BOB.toString())))
            .andExpect(jsonPath("$.[*].enumRequiredBob").value(hasItem(DEFAULT_ENUM_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].uuidBob").value(hasItem(DEFAULT_UUID_BOB.toString())))
            .andExpect(jsonPath("$.[*].uuidRequiredBob").value(hasItem(DEFAULT_UUID_REQUIRED_BOB.toString())))
            .andExpect(jsonPath("$.[*].byteImageBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_BOB_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteImageBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_BOB))))
            .andExpect(jsonPath("$.[*].byteImageRequiredBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageRequiredBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_REQUIRED_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteImageMinbytesBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMinbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MINBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteImageMaxbytesBobContentType").value(hasItem(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteImageMaxbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_IMAGE_MAXBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyBobContentType").value(hasItem(DEFAULT_BYTE_ANY_BOB_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].byteAnyBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_BOB))))
            .andExpect(jsonPath("$.[*].byteAnyRequiredBobContentType").value(hasItem(DEFAULT_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyRequiredBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_REQUIRED_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMinbytesBobContentType").value(hasItem(DEFAULT_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMinbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MINBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteAnyMaxbytesBobContentType").value(hasItem(DEFAULT_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].byteAnyMaxbytesBob").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_BYTE_ANY_MAXBYTES_BOB)))
            )
            .andExpect(jsonPath("$.[*].byteTextBob").value(hasItem(DEFAULT_BYTE_TEXT_BOB)))
            .andExpect(jsonPath("$.[*].byteTextRequiredBob").value(hasItem(DEFAULT_BYTE_TEXT_REQUIRED_BOB)));

        // Check, that the count call also returns 1
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFieldTestServiceClassAndJpaFilteringEntityShouldNotBeFound(String filter) throws Exception {
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        // Get the fieldTestServiceClassAndJpaFilteringEntity
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceClassAndJpaFilteringEntity
        FieldTestServiceClassAndJpaFilteringEntity updatedFieldTestServiceClassAndJpaFilteringEntity =
            fieldTestServiceClassAndJpaFilteringEntityRepository.findById(fieldTestServiceClassAndJpaFilteringEntity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestServiceClassAndJpaFilteringEntity are not directly saved in db
        em.detach(updatedFieldTestServiceClassAndJpaFilteringEntity);
        updatedFieldTestServiceClassAndJpaFilteringEntity
            .stringBob(UPDATED_STRING_BOB)
            .stringRequiredBob(UPDATED_STRING_REQUIRED_BOB)
            .stringMinlengthBob(UPDATED_STRING_MINLENGTH_BOB)
            .stringMaxlengthBob(UPDATED_STRING_MAXLENGTH_BOB)
            .stringPatternBob(UPDATED_STRING_PATTERN_BOB)
            .integerBob(UPDATED_INTEGER_BOB)
            .integerRequiredBob(UPDATED_INTEGER_REQUIRED_BOB)
            .integerMinBob(UPDATED_INTEGER_MIN_BOB)
            .integerMaxBob(UPDATED_INTEGER_MAX_BOB)
            .longBob(UPDATED_LONG_BOB)
            .longRequiredBob(UPDATED_LONG_REQUIRED_BOB)
            .longMinBob(UPDATED_LONG_MIN_BOB)
            .longMaxBob(UPDATED_LONG_MAX_BOB)
            .floatBob(UPDATED_FLOAT_BOB)
            .floatRequiredBob(UPDATED_FLOAT_REQUIRED_BOB)
            .floatMinBob(UPDATED_FLOAT_MIN_BOB)
            .floatMaxBob(UPDATED_FLOAT_MAX_BOB)
            .doubleRequiredBob(UPDATED_DOUBLE_REQUIRED_BOB)
            .doubleMinBob(UPDATED_DOUBLE_MIN_BOB)
            .doubleMaxBob(UPDATED_DOUBLE_MAX_BOB)
            .bigDecimalRequiredBob(UPDATED_BIG_DECIMAL_REQUIRED_BOB)
            .bigDecimalMinBob(UPDATED_BIG_DECIMAL_MIN_BOB)
            .bigDecimalMaxBob(UPDATED_BIG_DECIMAL_MAX_BOB)
            .localDateBob(UPDATED_LOCAL_DATE_BOB)
            .localDateRequiredBob(UPDATED_LOCAL_DATE_REQUIRED_BOB)
            .instantBob(UPDATED_INSTANT_BOB)
            .instanteRequiredBob(UPDATED_INSTANTE_REQUIRED_BOB)
            .zonedDateTimeBob(UPDATED_ZONED_DATE_TIME_BOB)
            .zonedDateTimeRequiredBob(UPDATED_ZONED_DATE_TIME_REQUIRED_BOB)
            .localTimeBob(UPDATED_LOCAL_TIME_BOB)
            .localTimeRequiredBob(UPDATED_LOCAL_TIME_REQUIRED_BOB)
            .durationBob(UPDATED_DURATION_BOB)
            .durationRequiredBob(UPDATED_DURATION_REQUIRED_BOB)
            .booleanBob(UPDATED_BOOLEAN_BOB)
            .booleanRequiredBob(UPDATED_BOOLEAN_REQUIRED_BOB)
            .enumBob(UPDATED_ENUM_BOB)
            .enumRequiredBob(UPDATED_ENUM_REQUIRED_BOB)
            .uuidBob(UPDATED_UUID_BOB)
            .uuidRequiredBob(UPDATED_UUID_REQUIRED_BOB)
            .byteImageBob(UPDATED_BYTE_IMAGE_BOB)
            .byteImageBobContentType(UPDATED_BYTE_IMAGE_BOB_CONTENT_TYPE)
            .byteImageRequiredBob(UPDATED_BYTE_IMAGE_REQUIRED_BOB)
            .byteImageRequiredBobContentType(UPDATED_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)
            .byteImageMinbytesBob(UPDATED_BYTE_IMAGE_MINBYTES_BOB)
            .byteImageMinbytesBobContentType(UPDATED_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)
            .byteImageMaxbytesBob(UPDATED_BYTE_IMAGE_MAXBYTES_BOB)
            .byteImageMaxbytesBobContentType(UPDATED_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)
            .byteAnyBob(UPDATED_BYTE_ANY_BOB)
            .byteAnyBobContentType(UPDATED_BYTE_ANY_BOB_CONTENT_TYPE)
            .byteAnyRequiredBob(UPDATED_BYTE_ANY_REQUIRED_BOB)
            .byteAnyRequiredBobContentType(UPDATED_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)
            .byteAnyMinbytesBob(UPDATED_BYTE_ANY_MINBYTES_BOB)
            .byteAnyMinbytesBobContentType(UPDATED_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)
            .byteAnyMaxbytesBob(UPDATED_BYTE_ANY_MAXBYTES_BOB)
            .byteAnyMaxbytesBobContentType(UPDATED_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)
            .byteTextBob(UPDATED_BYTE_TEXT_BOB)
            .byteTextRequiredBob(UPDATED_BYTE_TEXT_REQUIRED_BOB);

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestServiceClassAndJpaFilteringEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestServiceClassAndJpaFilteringEntityToMatchAllProperties(updatedFieldTestServiceClassAndJpaFilteringEntity);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestServiceClassAndJpaFilteringEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestServiceClassAndJpaFilteringEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceClassAndJpaFilteringEntity using partial update
        FieldTestServiceClassAndJpaFilteringEntity partialUpdatedFieldTestServiceClassAndJpaFilteringEntity =
            new FieldTestServiceClassAndJpaFilteringEntity();
        partialUpdatedFieldTestServiceClassAndJpaFilteringEntity.setId(fieldTestServiceClassAndJpaFilteringEntity.getId());

        partialUpdatedFieldTestServiceClassAndJpaFilteringEntity
            .stringRequiredBob(UPDATED_STRING_REQUIRED_BOB)
            .stringPatternBob(UPDATED_STRING_PATTERN_BOB)
            .integerMinBob(UPDATED_INTEGER_MIN_BOB)
            .integerMaxBob(UPDATED_INTEGER_MAX_BOB)
            .longBob(UPDATED_LONG_BOB)
            .longMaxBob(UPDATED_LONG_MAX_BOB)
            .floatBob(UPDATED_FLOAT_BOB)
            .floatRequiredBob(UPDATED_FLOAT_REQUIRED_BOB)
            .floatMinBob(UPDATED_FLOAT_MIN_BOB)
            .doubleMinBob(UPDATED_DOUBLE_MIN_BOB)
            .bigDecimalRequiredBob(UPDATED_BIG_DECIMAL_REQUIRED_BOB)
            .bigDecimalMinBob(UPDATED_BIG_DECIMAL_MIN_BOB)
            .instanteRequiredBob(UPDATED_INSTANTE_REQUIRED_BOB)
            .zonedDateTimeBob(UPDATED_ZONED_DATE_TIME_BOB)
            .zonedDateTimeRequiredBob(UPDATED_ZONED_DATE_TIME_REQUIRED_BOB)
            .localTimeBob(UPDATED_LOCAL_TIME_BOB)
            .localTimeRequiredBob(UPDATED_LOCAL_TIME_REQUIRED_BOB)
            .durationBob(UPDATED_DURATION_BOB)
            .durationRequiredBob(UPDATED_DURATION_REQUIRED_BOB)
            .booleanRequiredBob(UPDATED_BOOLEAN_REQUIRED_BOB)
            .enumBob(UPDATED_ENUM_BOB)
            .uuidBob(UPDATED_UUID_BOB)
            .byteImageBob(UPDATED_BYTE_IMAGE_BOB)
            .byteImageBobContentType(UPDATED_BYTE_IMAGE_BOB_CONTENT_TYPE)
            .byteImageRequiredBob(UPDATED_BYTE_IMAGE_REQUIRED_BOB)
            .byteImageRequiredBobContentType(UPDATED_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)
            .byteImageMinbytesBob(UPDATED_BYTE_IMAGE_MINBYTES_BOB)
            .byteImageMinbytesBobContentType(UPDATED_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)
            .byteAnyBob(UPDATED_BYTE_ANY_BOB)
            .byteAnyBobContentType(UPDATED_BYTE_ANY_BOB_CONTENT_TYPE)
            .byteAnyRequiredBob(UPDATED_BYTE_ANY_REQUIRED_BOB)
            .byteAnyRequiredBobContentType(UPDATED_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)
            .byteAnyMinbytesBob(UPDATED_BYTE_ANY_MINBYTES_BOB)
            .byteAnyMinbytesBobContentType(UPDATED_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE);

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestServiceClassAndJpaFilteringEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestServiceClassAndJpaFilteringEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestServiceClassAndJpaFilteringEntity, fieldTestServiceClassAndJpaFilteringEntity),
            getPersistedFieldTestServiceClassAndJpaFilteringEntity(fieldTestServiceClassAndJpaFilteringEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestServiceClassAndJpaFilteringEntityWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestServiceClassAndJpaFilteringEntity using partial update
        FieldTestServiceClassAndJpaFilteringEntity partialUpdatedFieldTestServiceClassAndJpaFilteringEntity =
            new FieldTestServiceClassAndJpaFilteringEntity();
        partialUpdatedFieldTestServiceClassAndJpaFilteringEntity.setId(fieldTestServiceClassAndJpaFilteringEntity.getId());

        partialUpdatedFieldTestServiceClassAndJpaFilteringEntity
            .stringBob(UPDATED_STRING_BOB)
            .stringRequiredBob(UPDATED_STRING_REQUIRED_BOB)
            .stringMinlengthBob(UPDATED_STRING_MINLENGTH_BOB)
            .stringMaxlengthBob(UPDATED_STRING_MAXLENGTH_BOB)
            .stringPatternBob(UPDATED_STRING_PATTERN_BOB)
            .integerBob(UPDATED_INTEGER_BOB)
            .integerRequiredBob(UPDATED_INTEGER_REQUIRED_BOB)
            .integerMinBob(UPDATED_INTEGER_MIN_BOB)
            .integerMaxBob(UPDATED_INTEGER_MAX_BOB)
            .longBob(UPDATED_LONG_BOB)
            .longRequiredBob(UPDATED_LONG_REQUIRED_BOB)
            .longMinBob(UPDATED_LONG_MIN_BOB)
            .longMaxBob(UPDATED_LONG_MAX_BOB)
            .floatBob(UPDATED_FLOAT_BOB)
            .floatRequiredBob(UPDATED_FLOAT_REQUIRED_BOB)
            .floatMinBob(UPDATED_FLOAT_MIN_BOB)
            .floatMaxBob(UPDATED_FLOAT_MAX_BOB)
            .doubleRequiredBob(UPDATED_DOUBLE_REQUIRED_BOB)
            .doubleMinBob(UPDATED_DOUBLE_MIN_BOB)
            .doubleMaxBob(UPDATED_DOUBLE_MAX_BOB)
            .bigDecimalRequiredBob(UPDATED_BIG_DECIMAL_REQUIRED_BOB)
            .bigDecimalMinBob(UPDATED_BIG_DECIMAL_MIN_BOB)
            .bigDecimalMaxBob(UPDATED_BIG_DECIMAL_MAX_BOB)
            .localDateBob(UPDATED_LOCAL_DATE_BOB)
            .localDateRequiredBob(UPDATED_LOCAL_DATE_REQUIRED_BOB)
            .instantBob(UPDATED_INSTANT_BOB)
            .instanteRequiredBob(UPDATED_INSTANTE_REQUIRED_BOB)
            .zonedDateTimeBob(UPDATED_ZONED_DATE_TIME_BOB)
            .zonedDateTimeRequiredBob(UPDATED_ZONED_DATE_TIME_REQUIRED_BOB)
            .localTimeBob(UPDATED_LOCAL_TIME_BOB)
            .localTimeRequiredBob(UPDATED_LOCAL_TIME_REQUIRED_BOB)
            .durationBob(UPDATED_DURATION_BOB)
            .durationRequiredBob(UPDATED_DURATION_REQUIRED_BOB)
            .booleanBob(UPDATED_BOOLEAN_BOB)
            .booleanRequiredBob(UPDATED_BOOLEAN_REQUIRED_BOB)
            .enumBob(UPDATED_ENUM_BOB)
            .enumRequiredBob(UPDATED_ENUM_REQUIRED_BOB)
            .uuidBob(UPDATED_UUID_BOB)
            .uuidRequiredBob(UPDATED_UUID_REQUIRED_BOB)
            .byteImageBob(UPDATED_BYTE_IMAGE_BOB)
            .byteImageBobContentType(UPDATED_BYTE_IMAGE_BOB_CONTENT_TYPE)
            .byteImageRequiredBob(UPDATED_BYTE_IMAGE_REQUIRED_BOB)
            .byteImageRequiredBobContentType(UPDATED_BYTE_IMAGE_REQUIRED_BOB_CONTENT_TYPE)
            .byteImageMinbytesBob(UPDATED_BYTE_IMAGE_MINBYTES_BOB)
            .byteImageMinbytesBobContentType(UPDATED_BYTE_IMAGE_MINBYTES_BOB_CONTENT_TYPE)
            .byteImageMaxbytesBob(UPDATED_BYTE_IMAGE_MAXBYTES_BOB)
            .byteImageMaxbytesBobContentType(UPDATED_BYTE_IMAGE_MAXBYTES_BOB_CONTENT_TYPE)
            .byteAnyBob(UPDATED_BYTE_ANY_BOB)
            .byteAnyBobContentType(UPDATED_BYTE_ANY_BOB_CONTENT_TYPE)
            .byteAnyRequiredBob(UPDATED_BYTE_ANY_REQUIRED_BOB)
            .byteAnyRequiredBobContentType(UPDATED_BYTE_ANY_REQUIRED_BOB_CONTENT_TYPE)
            .byteAnyMinbytesBob(UPDATED_BYTE_ANY_MINBYTES_BOB)
            .byteAnyMinbytesBobContentType(UPDATED_BYTE_ANY_MINBYTES_BOB_CONTENT_TYPE)
            .byteAnyMaxbytesBob(UPDATED_BYTE_ANY_MAXBYTES_BOB)
            .byteAnyMaxbytesBobContentType(UPDATED_BYTE_ANY_MAXBYTES_BOB_CONTENT_TYPE)
            .byteTextBob(UPDATED_BYTE_TEXT_BOB)
            .byteTextRequiredBob(UPDATED_BYTE_TEXT_REQUIRED_BOB);

        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestServiceClassAndJpaFilteringEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestServiceClassAndJpaFilteringEntityUpdatableFieldsEquals(
            partialUpdatedFieldTestServiceClassAndJpaFilteringEntity,
            getPersistedFieldTestServiceClassAndJpaFilteringEntity(partialUpdatedFieldTestServiceClassAndJpaFilteringEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestServiceClassAndJpaFilteringEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestServiceClassAndJpaFilteringEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestServiceClassAndJpaFilteringEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestServiceClassAndJpaFilteringEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestServiceClassAndJpaFilteringEntity() throws Exception {
        // Initialize the database
        insertedFieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityRepository.saveAndFlush(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestServiceClassAndJpaFilteringEntity
        restFieldTestServiceClassAndJpaFilteringEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestServiceClassAndJpaFilteringEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestServiceClassAndJpaFilteringEntityRepository.count();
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

    protected FieldTestServiceClassAndJpaFilteringEntity getPersistedFieldTestServiceClassAndJpaFilteringEntity(
        FieldTestServiceClassAndJpaFilteringEntity fieldTestServiceClassAndJpaFilteringEntity
    ) {
        return fieldTestServiceClassAndJpaFilteringEntityRepository
            .findById(fieldTestServiceClassAndJpaFilteringEntity.getId())
            .orElseThrow();
    }

    protected void assertPersistedFieldTestServiceClassAndJpaFilteringEntityToMatchAllProperties(
        FieldTestServiceClassAndJpaFilteringEntity expectedFieldTestServiceClassAndJpaFilteringEntity
    ) {
        assertFieldTestServiceClassAndJpaFilteringEntityAllPropertiesEquals(
            expectedFieldTestServiceClassAndJpaFilteringEntity,
            getPersistedFieldTestServiceClassAndJpaFilteringEntity(expectedFieldTestServiceClassAndJpaFilteringEntity)
        );
    }

    protected void assertPersistedFieldTestServiceClassAndJpaFilteringEntityToMatchUpdatableProperties(
        FieldTestServiceClassAndJpaFilteringEntity expectedFieldTestServiceClassAndJpaFilteringEntity
    ) {
        assertFieldTestServiceClassAndJpaFilteringEntityAllUpdatablePropertiesEquals(
            expectedFieldTestServiceClassAndJpaFilteringEntity,
            getPersistedFieldTestServiceClassAndJpaFilteringEntity(expectedFieldTestServiceClassAndJpaFilteringEntity)
        );
    }
}
