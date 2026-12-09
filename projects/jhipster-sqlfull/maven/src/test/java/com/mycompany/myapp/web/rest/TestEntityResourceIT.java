package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestEntity;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.TestEntityRepository;
import com.mycompany.myapp.repository.UserRepository;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TestEntityResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestEntityResourceIT {

    private static final String ENTITY_API_URL = "/api/test-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestEntityRepository testEntityRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestEntityRepository testEntityRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestEntityMockMvc;

    private TestEntity testEntity;

    private TestEntity insertedTestEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestEntity createEntity(EntityManager em) {
        TestEntity testEntity = new TestEntity();
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        testEntity.setUserOneToMany(user);
        return testEntity;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestEntity createUpdatedEntity(EntityManager em) {
        TestEntity updatedTestEntity = new TestEntity();
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedTestEntity.setUserOneToMany(user);
        return updatedTestEntity;
    }

    @BeforeEach
    void initTest() {
        testEntity = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTestEntity != null) {
            testEntityRepository.delete(insertedTestEntity);
            insertedTestEntity = null;
        }
    }

    @Test
    @Transactional
    void createTestEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestEntity
        var returnedTestEntity = om.readValue(
            restTestEntityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testEntity)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestEntity.class
        );

        // Validate the TestEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestEntityUpdatableFieldsEquals(returnedTestEntity, getPersistedTestEntity(returnedTestEntity));

        insertedTestEntity = returnedTestEntity;
    }

    @Test
    @Transactional
    void createTestEntityWithExistingId() throws Exception {
        // Create the TestEntity with an existing ID
        testEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testEntity)))
            .andExpect(status().isBadRequest());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestEntities() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        // Get all the testEntityList
        restTestEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testEntity.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestEntitiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(testEntityRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestEntityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testEntityRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestEntitiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testEntityRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestEntityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testEntityRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestEntity() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        // Get the testEntity
        restTestEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, testEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testEntity.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestEntity() throws Exception {
        // Get the testEntity
        restTestEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestEntity() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testEntity
        TestEntity updatedTestEntity = testEntityRepository.findById(testEntity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestEntity are not directly saved in db
        em.detach(updatedTestEntity);

        restTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestEntityToMatchAllProperties(updatedTestEntity);
    }

    @Test
    @Transactional
    void putNonExistingTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testEntity.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testEntity using partial update
        TestEntity partialUpdatedTestEntity = new TestEntity();
        partialUpdatedTestEntity.setId(testEntity.getId());

        restTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestEntity, testEntity),
            getPersistedTestEntity(testEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testEntity using partial update
        TestEntity partialUpdatedTestEntity = new TestEntity();
        partialUpdatedTestEntity.setId(testEntity.getId());

        restTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the TestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestEntityUpdatableFieldsEquals(partialUpdatedTestEntity, getPersistedTestEntity(partialUpdatedTestEntity));
    }

    @Test
    @Transactional
    void patchNonExistingTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestEntityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestEntity() throws Exception {
        // Initialize the database
        insertedTestEntity = testEntityRepository.saveAndFlush(testEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testEntity
        restTestEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, testEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testEntityRepository.count();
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

    protected TestEntity getPersistedTestEntity(TestEntity testEntity) {
        return testEntityRepository.findById(testEntity.getId()).orElseThrow();
    }

    protected void assertPersistedTestEntityToMatchAllProperties(TestEntity expectedTestEntity) {
        assertTestEntityAllPropertiesEquals(expectedTestEntity, getPersistedTestEntity(expectedTestEntity));
    }

    protected void assertPersistedTestEntityToMatchUpdatableProperties(TestEntity expectedTestEntity) {
        assertTestEntityAllUpdatablePropertiesEquals(expectedTestEntity, getPersistedTestEntity(expectedTestEntity));
    }
}
