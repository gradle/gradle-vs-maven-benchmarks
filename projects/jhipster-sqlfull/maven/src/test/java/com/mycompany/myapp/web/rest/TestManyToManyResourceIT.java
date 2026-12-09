package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestManyToManyAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestManyToMany;
import com.mycompany.myapp.repository.TestManyToManyRepository;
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
 * Integration tests for the {@link TestManyToManyResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestManyToManyResourceIT {

    private static final String ENTITY_API_URL = "/api/test-many-to-manies";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestManyToManyRepository testManyToManyRepository;

    @Mock
    private TestManyToManyRepository testManyToManyRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestManyToManyMockMvc;

    private TestManyToMany testManyToMany;

    private TestManyToMany insertedTestManyToMany;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyToMany createEntity() {
        return new TestManyToMany();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyToMany createUpdatedEntity() {
        return new TestManyToMany();
    }

    @BeforeEach
    void initTest() {
        testManyToMany = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestManyToMany != null) {
            testManyToManyRepository.delete(insertedTestManyToMany);
            insertedTestManyToMany = null;
        }
    }

    @Test
    @Transactional
    void createTestManyToMany() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestManyToMany
        var returnedTestManyToMany = om.readValue(
            restTestManyToManyMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToMany)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestManyToMany.class
        );

        // Validate the TestManyToMany in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestManyToManyUpdatableFieldsEquals(returnedTestManyToMany, getPersistedTestManyToMany(returnedTestManyToMany));

        insertedTestManyToMany = returnedTestManyToMany;
    }

    @Test
    @Transactional
    void createTestManyToManyWithExistingId() throws Exception {
        // Create the TestManyToMany with an existing ID
        testManyToMany.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestManyToManyMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToMany)))
            .andExpect(status().isBadRequest());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestManyToManies() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        // Get all the testManyToManyList
        restTestManyToManyMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testManyToMany.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestManyToManiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(testManyToManyRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestManyToManyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testManyToManyRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestManyToManiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testManyToManyRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestManyToManyMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testManyToManyRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestManyToMany() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        // Get the testManyToMany
        restTestManyToManyMockMvc
            .perform(get(ENTITY_API_URL_ID, testManyToMany.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testManyToMany.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestManyToMany() throws Exception {
        // Get the testManyToMany
        restTestManyToManyMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestManyToMany() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToMany
        TestManyToMany updatedTestManyToMany = testManyToManyRepository.findById(testManyToMany.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestManyToMany are not directly saved in db
        em.detach(updatedTestManyToMany);

        restTestManyToManyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestManyToMany.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestManyToMany))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestManyToManyToMatchAllProperties(updatedTestManyToMany);
    }

    @Test
    @Transactional
    void putNonExistingTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testManyToMany.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyToMany))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyToMany))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToMany)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestManyToManyWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToMany using partial update
        TestManyToMany partialUpdatedTestManyToMany = new TestManyToMany();
        partialUpdatedTestManyToMany.setId(testManyToMany.getId());

        restTestManyToManyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyToMany.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyToMany))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToMany in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyToManyUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestManyToMany, testManyToMany),
            getPersistedTestManyToMany(testManyToMany)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestManyToManyWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToMany using partial update
        TestManyToMany partialUpdatedTestManyToMany = new TestManyToMany();
        partialUpdatedTestManyToMany.setId(testManyToMany.getId());

        restTestManyToManyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyToMany.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyToMany))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToMany in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyToManyUpdatableFieldsEquals(partialUpdatedTestManyToMany, getPersistedTestManyToMany(partialUpdatedTestManyToMany));
    }

    @Test
    @Transactional
    void patchNonExistingTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testManyToMany.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyToMany))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyToMany))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestManyToMany() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToMany.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToManyMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testManyToMany)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyToMany in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestManyToMany() throws Exception {
        // Initialize the database
        insertedTestManyToMany = testManyToManyRepository.saveAndFlush(testManyToMany);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testManyToMany
        restTestManyToManyMockMvc
            .perform(delete(ENTITY_API_URL_ID, testManyToMany.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testManyToManyRepository.count();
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

    protected TestManyToMany getPersistedTestManyToMany(TestManyToMany testManyToMany) {
        return testManyToManyRepository.findById(testManyToMany.getId()).orElseThrow();
    }

    protected void assertPersistedTestManyToManyToMatchAllProperties(TestManyToMany expectedTestManyToMany) {
        assertTestManyToManyAllPropertiesEquals(expectedTestManyToMany, getPersistedTestManyToMany(expectedTestManyToMany));
    }

    protected void assertPersistedTestManyToManyToMatchUpdatableProperties(TestManyToMany expectedTestManyToMany) {
        assertTestManyToManyAllUpdatablePropertiesEquals(expectedTestManyToMany, getPersistedTestManyToMany(expectedTestManyToMany));
    }
}
