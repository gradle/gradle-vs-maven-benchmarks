package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestPaginationAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestPagination;
import com.mycompany.myapp.repository.TestPaginationRepository;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TestPaginationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestPaginationResourceIT {

    private static final String ENTITY_API_URL = "/api/test-paginations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestPaginationRepository testPaginationRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestPaginationRepository testPaginationRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestPaginationMockMvc;

    private TestPagination testPagination;

    private TestPagination insertedTestPagination;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestPagination createEntity() {
        return new TestPagination();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestPagination createUpdatedEntity() {
        return new TestPagination();
    }

    @BeforeEach
    void initTest() {
        testPagination = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestPagination != null) {
            testPaginationRepository.delete(insertedTestPagination);
            insertedTestPagination = null;
        }
    }

    @Test
    @Transactional
    void createTestPagination() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestPagination
        var returnedTestPagination = om.readValue(
            restTestPaginationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testPagination)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestPagination.class
        );

        // Validate the TestPagination in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestPaginationUpdatableFieldsEquals(returnedTestPagination, getPersistedTestPagination(returnedTestPagination));

        insertedTestPagination = returnedTestPagination;
    }

    @Test
    @Transactional
    void createTestPaginationWithExistingId() throws Exception {
        // Create the TestPagination with an existing ID
        testPagination.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestPaginationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testPagination)))
            .andExpect(status().isBadRequest());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestPaginations() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        // Get all the testPaginationList
        restTestPaginationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testPagination.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestPaginationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(testPaginationRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestPaginationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testPaginationRepositoryMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestPaginationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testPaginationRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestPaginationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testPaginationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestPagination() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        // Get the testPagination
        restTestPaginationMockMvc
            .perform(get(ENTITY_API_URL_ID, testPagination.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testPagination.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestPagination() throws Exception {
        // Get the testPagination
        restTestPaginationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestPagination() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testPagination
        TestPagination updatedTestPagination = testPaginationRepository.findById(testPagination.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestPagination are not directly saved in db
        em.detach(updatedTestPagination);

        restTestPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestPagination))
            )
            .andExpect(status().isOk());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestPaginationToMatchAllProperties(updatedTestPagination);
    }

    @Test
    @Transactional
    void putNonExistingTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testPagination)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testPagination using partial update
        TestPagination partialUpdatedTestPagination = new TestPagination();
        partialUpdatedTestPagination.setId(testPagination.getId());

        restTestPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestPagination))
            )
            .andExpect(status().isOk());

        // Validate the TestPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestPaginationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestPagination, testPagination),
            getPersistedTestPagination(testPagination)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testPagination using partial update
        TestPagination partialUpdatedTestPagination = new TestPagination();
        partialUpdatedTestPagination.setId(testPagination.getId());

        restTestPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestPagination))
            )
            .andExpect(status().isOk());

        // Validate the TestPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestPaginationUpdatableFieldsEquals(partialUpdatedTestPagination, getPersistedTestPagination(partialUpdatedTestPagination));
    }

    @Test
    @Transactional
    void patchNonExistingTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestPaginationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testPagination)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestPagination() throws Exception {
        // Initialize the database
        insertedTestPagination = testPaginationRepository.saveAndFlush(testPagination);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testPagination
        restTestPaginationMockMvc
            .perform(delete(ENTITY_API_URL_ID, testPagination.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testPaginationRepository.count();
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

    protected TestPagination getPersistedTestPagination(TestPagination testPagination) {
        return testPaginationRepository.findById(testPagination.getId()).orElseThrow();
    }

    protected void assertPersistedTestPaginationToMatchAllProperties(TestPagination expectedTestPagination) {
        assertTestPaginationAllPropertiesEquals(expectedTestPagination, getPersistedTestPagination(expectedTestPagination));
    }

    protected void assertPersistedTestPaginationToMatchUpdatableProperties(TestPagination expectedTestPagination) {
        assertTestPaginationAllUpdatablePropertiesEquals(expectedTestPagination, getPersistedTestPagination(expectedTestPagination));
    }
}
