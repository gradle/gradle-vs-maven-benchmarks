package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestTwoRelationshipsSameEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Division;
import com.mycompany.myapp.domain.TestTwoRelationshipsSameEntity;
import com.mycompany.myapp.repository.TestTwoRelationshipsSameEntityRepository;
import com.mycompany.myapp.repository.UserRepository;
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
 * Integration tests for the {@link TestTwoRelationshipsSameEntityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TestTwoRelationshipsSameEntityResourceIT {

    private static final String ENTITY_API_URL = "/api/test-two-relationships-same-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestTwoRelationshipsSameEntityRepository testTwoRelationshipsSameEntityRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestTwoRelationshipsSameEntityMockMvc;

    private TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity;

    private TestTwoRelationshipsSameEntity insertedTestTwoRelationshipsSameEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestTwoRelationshipsSameEntity createEntity(EntityManager em) {
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity = new TestTwoRelationshipsSameEntity();
        // Add required entity
        Division division;
        if (TestUtil.findAll(em, Division.class).isEmpty()) {
            division = DivisionResourceIT.createEntity();
            em.persist(division);
            em.flush();
        } else {
            division = TestUtil.findAll(em, Division.class).getFirst();
        }
        testTwoRelationshipsSameEntity.setFirstUniqueRequiredRelation(division);
        // Add required entity
        testTwoRelationshipsSameEntity.setSecondUniqueRequiredRelation(division);
        return testTwoRelationshipsSameEntity;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestTwoRelationshipsSameEntity createUpdatedEntity(EntityManager em) {
        TestTwoRelationshipsSameEntity updatedTestTwoRelationshipsSameEntity = new TestTwoRelationshipsSameEntity();
        // Add required entity
        Division division;
        if (TestUtil.findAll(em, Division.class).isEmpty()) {
            division = DivisionResourceIT.createUpdatedEntity();
            em.persist(division);
            em.flush();
        } else {
            division = TestUtil.findAll(em, Division.class).getFirst();
        }
        updatedTestTwoRelationshipsSameEntity.setFirstUniqueRequiredRelation(division);
        // Add required entity
        updatedTestTwoRelationshipsSameEntity.setSecondUniqueRequiredRelation(division);
        return updatedTestTwoRelationshipsSameEntity;
    }

    @BeforeEach
    void initTest() {
        testTwoRelationshipsSameEntity = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTestTwoRelationshipsSameEntity != null) {
            testTwoRelationshipsSameEntityRepository.delete(insertedTestTwoRelationshipsSameEntity);
            insertedTestTwoRelationshipsSameEntity = null;
        }
    }

    @Test
    @Transactional
    void createTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestTwoRelationshipsSameEntity
        var returnedTestTwoRelationshipsSameEntity = om.readValue(
            restTestTwoRelationshipsSameEntityMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestTwoRelationshipsSameEntity.class
        );

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestTwoRelationshipsSameEntityUpdatableFieldsEquals(
            returnedTestTwoRelationshipsSameEntity,
            getPersistedTestTwoRelationshipsSameEntity(returnedTestTwoRelationshipsSameEntity)
        );

        insertedTestTwoRelationshipsSameEntity = returnedTestTwoRelationshipsSameEntity;
    }

    @Test
    @Transactional
    void createTestTwoRelationshipsSameEntityWithExistingId() throws Exception {
        // Create the TestTwoRelationshipsSameEntity with an existing ID
        testTwoRelationshipsSameEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestTwoRelationshipsSameEntities() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        // Get all the testTwoRelationshipsSameEntityList
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testTwoRelationshipsSameEntity.getId().intValue())));
    }

    @Test
    @Transactional
    void getTestTwoRelationshipsSameEntity() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        // Get the testTwoRelationshipsSameEntity
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, testTwoRelationshipsSameEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testTwoRelationshipsSameEntity.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestTwoRelationshipsSameEntity() throws Exception {
        // Get the testTwoRelationshipsSameEntity
        restTestTwoRelationshipsSameEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestTwoRelationshipsSameEntity() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testTwoRelationshipsSameEntity
        TestTwoRelationshipsSameEntity updatedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository
            .findById(testTwoRelationshipsSameEntity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedTestTwoRelationshipsSameEntity are not directly saved in db
        em.detach(updatedTestTwoRelationshipsSameEntity);

        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestTwoRelationshipsSameEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestTwoRelationshipsSameEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestTwoRelationshipsSameEntityToMatchAllProperties(updatedTestTwoRelationshipsSameEntity);
    }

    @Test
    @Transactional
    void putNonExistingTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testTwoRelationshipsSameEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestTwoRelationshipsSameEntityWithPatch() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testTwoRelationshipsSameEntity using partial update
        TestTwoRelationshipsSameEntity partialUpdatedTestTwoRelationshipsSameEntity = new TestTwoRelationshipsSameEntity();
        partialUpdatedTestTwoRelationshipsSameEntity.setId(testTwoRelationshipsSameEntity.getId());

        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestTwoRelationshipsSameEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestTwoRelationshipsSameEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestTwoRelationshipsSameEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestTwoRelationshipsSameEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestTwoRelationshipsSameEntity, testTwoRelationshipsSameEntity),
            getPersistedTestTwoRelationshipsSameEntity(testTwoRelationshipsSameEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestTwoRelationshipsSameEntityWithPatch() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testTwoRelationshipsSameEntity using partial update
        TestTwoRelationshipsSameEntity partialUpdatedTestTwoRelationshipsSameEntity = new TestTwoRelationshipsSameEntity();
        partialUpdatedTestTwoRelationshipsSameEntity.setId(testTwoRelationshipsSameEntity.getId());

        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestTwoRelationshipsSameEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestTwoRelationshipsSameEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestTwoRelationshipsSameEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestTwoRelationshipsSameEntityUpdatableFieldsEquals(
            partialUpdatedTestTwoRelationshipsSameEntity,
            getPersistedTestTwoRelationshipsSameEntity(partialUpdatedTestTwoRelationshipsSameEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testTwoRelationshipsSameEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestTwoRelationshipsSameEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testTwoRelationshipsSameEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testTwoRelationshipsSameEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestTwoRelationshipsSameEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestTwoRelationshipsSameEntity() throws Exception {
        // Initialize the database
        insertedTestTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.saveAndFlush(testTwoRelationshipsSameEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testTwoRelationshipsSameEntity
        restTestTwoRelationshipsSameEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, testTwoRelationshipsSameEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testTwoRelationshipsSameEntityRepository.count();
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

    protected TestTwoRelationshipsSameEntity getPersistedTestTwoRelationshipsSameEntity(
        TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity
    ) {
        return testTwoRelationshipsSameEntityRepository.findById(testTwoRelationshipsSameEntity.getId()).orElseThrow();
    }

    protected void assertPersistedTestTwoRelationshipsSameEntityToMatchAllProperties(
        TestTwoRelationshipsSameEntity expectedTestTwoRelationshipsSameEntity
    ) {
        assertTestTwoRelationshipsSameEntityAllPropertiesEquals(
            expectedTestTwoRelationshipsSameEntity,
            getPersistedTestTwoRelationshipsSameEntity(expectedTestTwoRelationshipsSameEntity)
        );
    }

    protected void assertPersistedTestTwoRelationshipsSameEntityToMatchUpdatableProperties(
        TestTwoRelationshipsSameEntity expectedTestTwoRelationshipsSameEntity
    ) {
        assertTestTwoRelationshipsSameEntityAllUpdatablePropertiesEquals(
            expectedTestTwoRelationshipsSameEntity,
            getPersistedTestTwoRelationshipsSameEntity(expectedTestTwoRelationshipsSameEntity)
        );
    }
}
