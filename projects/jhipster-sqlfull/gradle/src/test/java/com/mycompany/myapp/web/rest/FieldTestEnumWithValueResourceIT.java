package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.FieldTestEnumWithValueAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.FieldTestEnumWithValue;
import com.mycompany.myapp.domain.enumeration.MyEnumA;
import com.mycompany.myapp.domain.enumeration.MyEnumB;
import com.mycompany.myapp.domain.enumeration.MyEnumC;
import com.mycompany.myapp.domain.enumeration.MyEnumD;
import com.mycompany.myapp.domain.enumeration.MyEnumE;
import com.mycompany.myapp.repository.FieldTestEnumWithValueRepository;
import jakarta.persistence.EntityManager;
import java.util.Random;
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
 * Integration tests for the {@link FieldTestEnumWithValueResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FieldTestEnumWithValueResourceIT {

    private static final MyEnumA DEFAULT_MY_FIELD_A = MyEnumA.AAA;
    private static final MyEnumA UPDATED_MY_FIELD_A = MyEnumA.BBB;

    private static final MyEnumB DEFAULT_MY_FIELD_B = MyEnumB.AAA;
    private static final MyEnumB UPDATED_MY_FIELD_B = MyEnumB.BBB;

    private static final MyEnumC DEFAULT_MY_FIELD_C = MyEnumC.AAA;
    private static final MyEnumC UPDATED_MY_FIELD_C = MyEnumC.BBB;

    private static final MyEnumD DEFAULT_MY_FIELD_D = MyEnumD.AAA;
    private static final MyEnumD UPDATED_MY_FIELD_D = MyEnumD.BBB;

    private static final MyEnumE DEFAULT_MY_FIELD_E = MyEnumE.AAA;
    private static final MyEnumE UPDATED_MY_FIELD_E = MyEnumE.BBB;

    private static final String ENTITY_API_URL = "/api/field-test-enum-with-values";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FieldTestEnumWithValueRepository fieldTestEnumWithValueRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFieldTestEnumWithValueMockMvc;

    private FieldTestEnumWithValue fieldTestEnumWithValue;

    private FieldTestEnumWithValue insertedFieldTestEnumWithValue;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestEnumWithValue createEntity() {
        return new FieldTestEnumWithValue()
            .myFieldA(DEFAULT_MY_FIELD_A)
            .myFieldB(DEFAULT_MY_FIELD_B)
            .myFieldC(DEFAULT_MY_FIELD_C)
            .myFieldD(DEFAULT_MY_FIELD_D)
            .myFieldE(DEFAULT_MY_FIELD_E);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FieldTestEnumWithValue createUpdatedEntity() {
        return new FieldTestEnumWithValue()
            .myFieldA(UPDATED_MY_FIELD_A)
            .myFieldB(UPDATED_MY_FIELD_B)
            .myFieldC(UPDATED_MY_FIELD_C)
            .myFieldD(UPDATED_MY_FIELD_D)
            .myFieldE(UPDATED_MY_FIELD_E);
    }

    @BeforeEach
    void initTest() {
        fieldTestEnumWithValue = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFieldTestEnumWithValue != null) {
            fieldTestEnumWithValueRepository.delete(insertedFieldTestEnumWithValue);
            insertedFieldTestEnumWithValue = null;
        }
    }

    @Test
    @Transactional
    void createFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FieldTestEnumWithValue
        var returnedFieldTestEnumWithValue = om.readValue(
            restFieldTestEnumWithValueMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEnumWithValue)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FieldTestEnumWithValue.class
        );

        // Validate the FieldTestEnumWithValue in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertFieldTestEnumWithValueUpdatableFieldsEquals(
            returnedFieldTestEnumWithValue,
            getPersistedFieldTestEnumWithValue(returnedFieldTestEnumWithValue)
        );

        insertedFieldTestEnumWithValue = returnedFieldTestEnumWithValue;
    }

    @Test
    @Transactional
    void createFieldTestEnumWithValueWithExistingId() throws Exception {
        // Create the FieldTestEnumWithValue with an existing ID
        fieldTestEnumWithValue.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFieldTestEnumWithValueMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEnumWithValue)))
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllFieldTestEnumWithValues() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        // Get all the fieldTestEnumWithValueList
        restFieldTestEnumWithValueMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fieldTestEnumWithValue.getId().intValue())))
            .andExpect(jsonPath("$.[*].myFieldA").value(hasItem(DEFAULT_MY_FIELD_A.toString())))
            .andExpect(jsonPath("$.[*].myFieldB").value(hasItem(DEFAULT_MY_FIELD_B.toString())))
            .andExpect(jsonPath("$.[*].myFieldC").value(hasItem(DEFAULT_MY_FIELD_C.toString())))
            .andExpect(jsonPath("$.[*].myFieldD").value(hasItem(DEFAULT_MY_FIELD_D.toString())))
            .andExpect(jsonPath("$.[*].myFieldE").value(hasItem(DEFAULT_MY_FIELD_E.toString())));
    }

    @Test
    @Transactional
    void getFieldTestEnumWithValue() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        // Get the fieldTestEnumWithValue
        restFieldTestEnumWithValueMockMvc
            .perform(get(ENTITY_API_URL_ID, fieldTestEnumWithValue.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fieldTestEnumWithValue.getId().intValue()))
            .andExpect(jsonPath("$.myFieldA").value(DEFAULT_MY_FIELD_A.toString()))
            .andExpect(jsonPath("$.myFieldB").value(DEFAULT_MY_FIELD_B.toString()))
            .andExpect(jsonPath("$.myFieldC").value(DEFAULT_MY_FIELD_C.toString()))
            .andExpect(jsonPath("$.myFieldD").value(DEFAULT_MY_FIELD_D.toString()))
            .andExpect(jsonPath("$.myFieldE").value(DEFAULT_MY_FIELD_E.toString()));
    }

    @Test
    @Transactional
    void getNonExistingFieldTestEnumWithValue() throws Exception {
        // Get the fieldTestEnumWithValue
        restFieldTestEnumWithValueMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFieldTestEnumWithValue() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEnumWithValue
        FieldTestEnumWithValue updatedFieldTestEnumWithValue = fieldTestEnumWithValueRepository
            .findById(fieldTestEnumWithValue.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFieldTestEnumWithValue are not directly saved in db
        em.detach(updatedFieldTestEnumWithValue);
        updatedFieldTestEnumWithValue
            .myFieldA(UPDATED_MY_FIELD_A)
            .myFieldB(UPDATED_MY_FIELD_B)
            .myFieldC(UPDATED_MY_FIELD_C)
            .myFieldD(UPDATED_MY_FIELD_D)
            .myFieldE(UPDATED_MY_FIELD_E);

        restFieldTestEnumWithValueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedFieldTestEnumWithValue.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedFieldTestEnumWithValue))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFieldTestEnumWithValueToMatchAllProperties(updatedFieldTestEnumWithValue);
    }

    @Test
    @Transactional
    void putNonExistingFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fieldTestEnumWithValue.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestEnumWithValue))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fieldTestEnumWithValue))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fieldTestEnumWithValue)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFieldTestEnumWithValueWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEnumWithValue using partial update
        FieldTestEnumWithValue partialUpdatedFieldTestEnumWithValue = new FieldTestEnumWithValue();
        partialUpdatedFieldTestEnumWithValue.setId(fieldTestEnumWithValue.getId());

        partialUpdatedFieldTestEnumWithValue.myFieldB(UPDATED_MY_FIELD_B);

        restFieldTestEnumWithValueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestEnumWithValue.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestEnumWithValue))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEnumWithValue in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestEnumWithValueUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFieldTestEnumWithValue, fieldTestEnumWithValue),
            getPersistedFieldTestEnumWithValue(fieldTestEnumWithValue)
        );
    }

    @Test
    @Transactional
    void fullUpdateFieldTestEnumWithValueWithPatch() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fieldTestEnumWithValue using partial update
        FieldTestEnumWithValue partialUpdatedFieldTestEnumWithValue = new FieldTestEnumWithValue();
        partialUpdatedFieldTestEnumWithValue.setId(fieldTestEnumWithValue.getId());

        partialUpdatedFieldTestEnumWithValue
            .myFieldA(UPDATED_MY_FIELD_A)
            .myFieldB(UPDATED_MY_FIELD_B)
            .myFieldC(UPDATED_MY_FIELD_C)
            .myFieldD(UPDATED_MY_FIELD_D)
            .myFieldE(UPDATED_MY_FIELD_E);

        restFieldTestEnumWithValueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFieldTestEnumWithValue.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFieldTestEnumWithValue))
            )
            .andExpect(status().isOk());

        // Validate the FieldTestEnumWithValue in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFieldTestEnumWithValueUpdatableFieldsEquals(
            partialUpdatedFieldTestEnumWithValue,
            getPersistedFieldTestEnumWithValue(partialUpdatedFieldTestEnumWithValue)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fieldTestEnumWithValue.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestEnumWithValue))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fieldTestEnumWithValue))
            )
            .andExpect(status().isBadRequest());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFieldTestEnumWithValue() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fieldTestEnumWithValue.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFieldTestEnumWithValueMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fieldTestEnumWithValue))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FieldTestEnumWithValue in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFieldTestEnumWithValue() throws Exception {
        // Initialize the database
        insertedFieldTestEnumWithValue = fieldTestEnumWithValueRepository.saveAndFlush(fieldTestEnumWithValue);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fieldTestEnumWithValue
        restFieldTestEnumWithValueMockMvc
            .perform(delete(ENTITY_API_URL_ID, fieldTestEnumWithValue.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fieldTestEnumWithValueRepository.count();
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

    protected FieldTestEnumWithValue getPersistedFieldTestEnumWithValue(FieldTestEnumWithValue fieldTestEnumWithValue) {
        return fieldTestEnumWithValueRepository.findById(fieldTestEnumWithValue.getId()).orElseThrow();
    }

    protected void assertPersistedFieldTestEnumWithValueToMatchAllProperties(FieldTestEnumWithValue expectedFieldTestEnumWithValue) {
        assertFieldTestEnumWithValueAllPropertiesEquals(
            expectedFieldTestEnumWithValue,
            getPersistedFieldTestEnumWithValue(expectedFieldTestEnumWithValue)
        );
    }

    protected void assertPersistedFieldTestEnumWithValueToMatchUpdatableProperties(FieldTestEnumWithValue expectedFieldTestEnumWithValue) {
        assertFieldTestEnumWithValueAllUpdatablePropertiesEquals(
            expectedFieldTestEnumWithValue,
            getPersistedFieldTestEnumWithValue(expectedFieldTestEnumWithValue)
        );
    }
}
