package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestOneToOneAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestOneToOne;
import com.mycompany.myapp.repository.TestOneToOneRepository;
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
 * Integration tests for the {@link TestOneToOneResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TestOneToOneResourceIT {

    private static final String ENTITY_API_URL = "/api/test-one-to-ones";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestOneToOneRepository testOneToOneRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestOneToOneMockMvc;

    private TestOneToOne testOneToOne;

    private TestOneToOne insertedTestOneToOne;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestOneToOne createEntity() {
        return new TestOneToOne();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestOneToOne createUpdatedEntity() {
        return new TestOneToOne();
    }

    @BeforeEach
    void initTest() {
        testOneToOne = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestOneToOne != null) {
            testOneToOneRepository.delete(insertedTestOneToOne);
            insertedTestOneToOne = null;
        }
    }

    @Test
    @Transactional
    void createTestOneToOne() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestOneToOne
        var returnedTestOneToOne = om.readValue(
            restTestOneToOneMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testOneToOne)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestOneToOne.class
        );

        // Validate the TestOneToOne in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestOneToOneUpdatableFieldsEquals(returnedTestOneToOne, getPersistedTestOneToOne(returnedTestOneToOne));

        insertedTestOneToOne = returnedTestOneToOne;
    }

    @Test
    @Transactional
    void createTestOneToOneWithExistingId() throws Exception {
        // Create the TestOneToOne with an existing ID
        testOneToOne.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestOneToOneMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testOneToOne)))
            .andExpect(status().isBadRequest());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestOneToOnes() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        // Get all the testOneToOneList
        restTestOneToOneMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testOneToOne.getId().intValue())));
    }

    @Test
    @Transactional
    void getTestOneToOne() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        // Get the testOneToOne
        restTestOneToOneMockMvc
            .perform(get(ENTITY_API_URL_ID, testOneToOne.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testOneToOne.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestOneToOne() throws Exception {
        // Get the testOneToOne
        restTestOneToOneMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestOneToOne() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testOneToOne
        TestOneToOne updatedTestOneToOne = testOneToOneRepository.findById(testOneToOne.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestOneToOne are not directly saved in db
        em.detach(updatedTestOneToOne);

        restTestOneToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestOneToOne.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestOneToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestOneToOneToMatchAllProperties(updatedTestOneToOne);
    }

    @Test
    @Transactional
    void putNonExistingTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testOneToOne.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testOneToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testOneToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testOneToOne)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestOneToOneWithPatch() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testOneToOne using partial update
        TestOneToOne partialUpdatedTestOneToOne = new TestOneToOne();
        partialUpdatedTestOneToOne.setId(testOneToOne.getId());

        restTestOneToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestOneToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestOneToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestOneToOne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestOneToOneUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestOneToOne, testOneToOne),
            getPersistedTestOneToOne(testOneToOne)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestOneToOneWithPatch() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testOneToOne using partial update
        TestOneToOne partialUpdatedTestOneToOne = new TestOneToOne();
        partialUpdatedTestOneToOne.setId(testOneToOne.getId());

        restTestOneToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestOneToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestOneToOne))
            )
            .andExpect(status().isOk());

        // Validate the TestOneToOne in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestOneToOneUpdatableFieldsEquals(partialUpdatedTestOneToOne, getPersistedTestOneToOne(partialUpdatedTestOneToOne));
    }

    @Test
    @Transactional
    void patchNonExistingTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testOneToOne.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testOneToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testOneToOne))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestOneToOne() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testOneToOne.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestOneToOneMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testOneToOne)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestOneToOne in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestOneToOne() throws Exception {
        // Initialize the database
        insertedTestOneToOne = testOneToOneRepository.saveAndFlush(testOneToOne);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testOneToOne
        restTestOneToOneMockMvc
            .perform(delete(ENTITY_API_URL_ID, testOneToOne.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testOneToOneRepository.count();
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

    protected TestOneToOne getPersistedTestOneToOne(TestOneToOne testOneToOne) {
        return testOneToOneRepository.findById(testOneToOne.getId()).orElseThrow();
    }

    protected void assertPersistedTestOneToOneToMatchAllProperties(TestOneToOne expectedTestOneToOne) {
        assertTestOneToOneAllPropertiesEquals(expectedTestOneToOne, getPersistedTestOneToOne(expectedTestOneToOne));
    }

    protected void assertPersistedTestOneToOneToMatchUpdatableProperties(TestOneToOne expectedTestOneToOne) {
        assertTestOneToOneAllUpdatablePropertiesEquals(expectedTestOneToOne, getPersistedTestOneToOne(expectedTestOneToOne));
    }
}
