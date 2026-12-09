package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestManyToOneAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestManyToOne;
import com.mycompany.myapp.repository.TestManyToOneRepository;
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
 * Integration tests for the {@link TestManyToOneResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TestManyToOneResourceIT {

    private static final String ENTITY_API_URL = "/api/test-many-to-ones";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestManyToOneRepository testManyToOneRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestManyToOneMockMvc;

    private TestManyToOne testManyToOne;

    private TestManyToOne insertedTestManyToOne;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyToOne createEntity() {
        return new TestManyToOne();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyToOne createUpdatedEntity() {
        return new TestManyToOne();
    }

    @BeforeEach
    void initTest() {
        testManyToOne = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestManyToOne != null) {
            testManyToOneRepository.delete(insertedTestManyToOne);
            insertedTestManyToOne = null;
        }
    }

    @Test
    @Transactional
    void createTestManyToOne() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestManyToOne
        var returnedTestManyToOne = om.readValue(
            restTestManyToOneMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToOne)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestManyToOne.class
        );

        // Validate the TestManyToOne in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestManyToOneUpdatableFieldsEquals(returnedTestManyToOne, getPersistedTestManyToOne(returnedTestManyToOne));

        insertedTestManyToOne = returnedTestManyToOne;
    }

    @Test
    @Transactional
    void createTestManyToOneWithExistingId() throws Exception {
        // Create the TestManyToOne with an existing ID
        testManyToOne.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestManyToOneMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToOne)))
            .andExpect(status().isBadRequest());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestManyToOnes() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        // Get all the testManyToOneList
        restTestManyToOneMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testManyToOne.getId().intValue())));
    }

    @Test
    @Transactional
    void getTestManyToOne() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        // Get the testManyToOne
        restTestManyToOneMockMvc
            .perform(get(ENTITY_API_URL_ID, testManyToOne.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testManyToOne.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestManyToOne() throws Exception {
        // Get the testManyToOne
        restTestManyToOneMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestManyToOne() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToOne
        TestManyToOne updatedTestManyToOne = testManyToOneRepository.findById(testManyToOne.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestManyToOne are not directly saved in db
        em.detach(updatedTestManyToOne);

        restTestManyToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestManyToOne.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestManyToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestManyToOneToMatchAllProperties(updatedTestManyToOne);
    }

    @Test
    @Transactional
    void putNonExistingTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testManyToOne.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyToOne)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestManyToOneWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToOne using partial update
        TestManyToOne partialUpdatedTestManyToOne = new TestManyToOne();
        partialUpdatedTestManyToOne.setId(testManyToOne.getId());

        restTestManyToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToOne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyToOneUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestManyToOne, testManyToOne),
            getPersistedTestManyToOne(testManyToOne)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestManyToOneWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyToOne using partial update
        TestManyToOne partialUpdatedTestManyToOne = new TestManyToOne();
        partialUpdatedTestManyToOne.setId(testManyToOne.getId());

        restTestManyToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestManyToOne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyToOneUpdatableFieldsEquals(partialUpdatedTestManyToOne, getPersistedTestManyToOne(partialUpdatedTestManyToOne));
    }

    @Test
    @Transactional
    void patchNonExistingTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testManyToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestManyToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyToOneMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testManyToOne)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestManyToOne() throws Exception {
        // Initialize the database
        insertedTestManyToOne = testManyToOneRepository.saveAndFlush(testManyToOne);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testManyToOne
        restTestManyToOneMockMvc
            .perform(delete(ENTITY_API_URL_ID, testManyToOne.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testManyToOneRepository.count();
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

    protected TestManyToOne getPersistedTestManyToOne(TestManyToOne testManyToOne) {
        return testManyToOneRepository.findById(testManyToOne.getId()).orElseThrow();
    }

    protected void assertPersistedTestManyToOneToMatchAllProperties(TestManyToOne expectedTestManyToOne) {
        assertTestManyToOneAllPropertiesEquals(expectedTestManyToOne, getPersistedTestManyToOne(expectedTestManyToOne));
    }

    protected void assertPersistedTestManyToOneToMatchUpdatableProperties(TestManyToOne expectedTestManyToOne) {
        assertTestManyToOneAllUpdatablePropertiesEquals(expectedTestManyToOne, getPersistedTestManyToOne(expectedTestManyToOne));
    }
}
