package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestCustomTableNameAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
import com.mycompany.myapp.domain.TestCustomTableName;
import com.mycompany.myapp.domain.TestEntity;
import com.mycompany.myapp.repository.TestCustomTableNameRepository;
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
 * Integration tests for the {@link TestCustomTableNameResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestCustomTableNameResourceIT {

    private static final String ENTITY_API_URL = "/api/test-custom-table-names";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestCustomTableNameRepository testCustomTableNameRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestCustomTableNameRepository testCustomTableNameRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestCustomTableNameMockMvc;

    private TestCustomTableName testCustomTableName;

    private TestCustomTableName insertedTestCustomTableName;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestCustomTableName createEntity(EntityManager em) {
        TestCustomTableName testCustomTableName = new TestCustomTableName();
        // Add required entity
        TestEntity testEntity;
        if (TestUtil.findAll(em, TestEntity.class).isEmpty()) {
            testEntity = TestEntityResourceIT.createEntity(em);
            em.persist(testEntity);
            em.flush();
        } else {
            testEntity = TestUtil.findAll(em, TestEntity.class).getFirst();
        }
        testCustomTableName.setTestEntity(testEntity);
        // Add required entity
        SuperMegaLargeTestEntity superMegaLargeTestEntity;
        if (TestUtil.findAll(em, SuperMegaLargeTestEntity.class).isEmpty()) {
            superMegaLargeTestEntity = SuperMegaLargeTestEntityResourceIT.createEntity(em);
            em.persist(superMegaLargeTestEntity);
            em.flush();
        } else {
            superMegaLargeTestEntity = TestUtil.findAll(em, SuperMegaLargeTestEntity.class).getFirst();
        }
        testCustomTableName.setSuperMegaLargeTestEntity(superMegaLargeTestEntity);
        return testCustomTableName;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestCustomTableName createUpdatedEntity(EntityManager em) {
        TestCustomTableName updatedTestCustomTableName = new TestCustomTableName();
        // Add required entity
        TestEntity testEntity;
        if (TestUtil.findAll(em, TestEntity.class).isEmpty()) {
            testEntity = TestEntityResourceIT.createUpdatedEntity(em);
            em.persist(testEntity);
            em.flush();
        } else {
            testEntity = TestUtil.findAll(em, TestEntity.class).getFirst();
        }
        updatedTestCustomTableName.setTestEntity(testEntity);
        // Add required entity
        SuperMegaLargeTestEntity superMegaLargeTestEntity;
        if (TestUtil.findAll(em, SuperMegaLargeTestEntity.class).isEmpty()) {
            superMegaLargeTestEntity = SuperMegaLargeTestEntityResourceIT.createUpdatedEntity(em);
            em.persist(superMegaLargeTestEntity);
            em.flush();
        } else {
            superMegaLargeTestEntity = TestUtil.findAll(em, SuperMegaLargeTestEntity.class).getFirst();
        }
        updatedTestCustomTableName.setSuperMegaLargeTestEntity(superMegaLargeTestEntity);
        return updatedTestCustomTableName;
    }

    @BeforeEach
    void initTest() {
        testCustomTableName = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTestCustomTableName != null) {
            testCustomTableNameRepository.delete(insertedTestCustomTableName);
            insertedTestCustomTableName = null;
        }
    }

    @Test
    @Transactional
    void createTestCustomTableName() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestCustomTableName
        var returnedTestCustomTableName = om.readValue(
            restTestCustomTableNameMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testCustomTableName)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestCustomTableName.class
        );

        // Validate the TestCustomTableName in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestCustomTableNameUpdatableFieldsEquals(
            returnedTestCustomTableName,
            getPersistedTestCustomTableName(returnedTestCustomTableName)
        );

        insertedTestCustomTableName = returnedTestCustomTableName;
    }

    @Test
    @Transactional
    void createTestCustomTableNameWithExistingId() throws Exception {
        // Create the TestCustomTableName with an existing ID
        testCustomTableName.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestCustomTableNameMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testCustomTableName)))
            .andExpect(status().isBadRequest());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestCustomTableNames() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        // Get all the testCustomTableNameList
        restTestCustomTableNameMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testCustomTableName.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestCustomTableNamesWithEagerRelationshipsIsEnabled() throws Exception {
        when(testCustomTableNameRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestCustomTableNameMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testCustomTableNameRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestCustomTableNamesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testCustomTableNameRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestCustomTableNameMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testCustomTableNameRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestCustomTableName() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        // Get the testCustomTableName
        restTestCustomTableNameMockMvc
            .perform(get(ENTITY_API_URL_ID, testCustomTableName.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testCustomTableName.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestCustomTableName() throws Exception {
        // Get the testCustomTableName
        restTestCustomTableNameMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestCustomTableName() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testCustomTableName
        TestCustomTableName updatedTestCustomTableName = testCustomTableNameRepository.findById(testCustomTableName.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestCustomTableName are not directly saved in db
        em.detach(updatedTestCustomTableName);

        restTestCustomTableNameMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestCustomTableName.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestCustomTableName))
            )
            .andExpect(status().isOk());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestCustomTableNameToMatchAllProperties(updatedTestCustomTableName);
    }

    @Test
    @Transactional
    void putNonExistingTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testCustomTableName.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testCustomTableName))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testCustomTableName))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testCustomTableName)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestCustomTableNameWithPatch() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testCustomTableName using partial update
        TestCustomTableName partialUpdatedTestCustomTableName = new TestCustomTableName();
        partialUpdatedTestCustomTableName.setId(testCustomTableName.getId());

        restTestCustomTableNameMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestCustomTableName.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestCustomTableName))
            )
            .andExpect(status().isOk());

        // Validate the TestCustomTableName in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestCustomTableNameUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestCustomTableName, testCustomTableName),
            getPersistedTestCustomTableName(testCustomTableName)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestCustomTableNameWithPatch() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testCustomTableName using partial update
        TestCustomTableName partialUpdatedTestCustomTableName = new TestCustomTableName();
        partialUpdatedTestCustomTableName.setId(testCustomTableName.getId());

        restTestCustomTableNameMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestCustomTableName.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestCustomTableName))
            )
            .andExpect(status().isOk());

        // Validate the TestCustomTableName in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestCustomTableNameUpdatableFieldsEquals(
            partialUpdatedTestCustomTableName,
            getPersistedTestCustomTableName(partialUpdatedTestCustomTableName)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testCustomTableName.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testCustomTableName))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testCustomTableName))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestCustomTableName() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testCustomTableName.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestCustomTableNameMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testCustomTableName)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestCustomTableName in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestCustomTableName() throws Exception {
        // Initialize the database
        insertedTestCustomTableName = testCustomTableNameRepository.saveAndFlush(testCustomTableName);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testCustomTableName
        restTestCustomTableNameMockMvc
            .perform(delete(ENTITY_API_URL_ID, testCustomTableName.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testCustomTableNameRepository.count();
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

    protected TestCustomTableName getPersistedTestCustomTableName(TestCustomTableName testCustomTableName) {
        return testCustomTableNameRepository.findById(testCustomTableName.getId()).orElseThrow();
    }

    protected void assertPersistedTestCustomTableNameToMatchAllProperties(TestCustomTableName expectedTestCustomTableName) {
        assertTestCustomTableNameAllPropertiesEquals(
            expectedTestCustomTableName,
            getPersistedTestCustomTableName(expectedTestCustomTableName)
        );
    }

    protected void assertPersistedTestCustomTableNameToMatchUpdatableProperties(TestCustomTableName expectedTestCustomTableName) {
        assertTestCustomTableNameAllUpdatablePropertiesEquals(
            expectedTestCustomTableName,
            getPersistedTestCustomTableName(expectedTestCustomTableName)
        );
    }
}
