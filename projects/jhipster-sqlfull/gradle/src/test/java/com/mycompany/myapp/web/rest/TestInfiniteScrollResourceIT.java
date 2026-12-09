package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestInfiniteScrollAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestInfiniteScroll;
import com.mycompany.myapp.repository.TestInfiniteScrollRepository;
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
 * Integration tests for the {@link TestInfiniteScrollResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestInfiniteScrollResourceIT {

    private static final String ENTITY_API_URL = "/api/test-infinite-scrolls";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestInfiniteScrollRepository testInfiniteScrollRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestInfiniteScrollRepository testInfiniteScrollRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestInfiniteScrollMockMvc;

    private TestInfiniteScroll testInfiniteScroll;

    private TestInfiniteScroll insertedTestInfiniteScroll;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestInfiniteScroll createEntity() {
        return new TestInfiniteScroll();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestInfiniteScroll createUpdatedEntity() {
        return new TestInfiniteScroll();
    }

    @BeforeEach
    void initTest() {
        testInfiniteScroll = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestInfiniteScroll != null) {
            testInfiniteScrollRepository.delete(insertedTestInfiniteScroll);
            insertedTestInfiniteScroll = null;
        }
    }

    @Test
    @Transactional
    void createTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestInfiniteScroll
        var returnedTestInfiniteScroll = om.readValue(
            restTestInfiniteScrollMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testInfiniteScroll)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestInfiniteScroll.class
        );

        // Validate the TestInfiniteScroll in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestInfiniteScrollUpdatableFieldsEquals(
            returnedTestInfiniteScroll,
            getPersistedTestInfiniteScroll(returnedTestInfiniteScroll)
        );

        insertedTestInfiniteScroll = returnedTestInfiniteScroll;
    }

    @Test
    @Transactional
    void createTestInfiniteScrollWithExistingId() throws Exception {
        // Create the TestInfiniteScroll with an existing ID
        testInfiniteScroll.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestInfiniteScrollMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testInfiniteScroll)))
            .andExpect(status().isBadRequest());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestInfiniteScrolls() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        // Get all the testInfiniteScrollList
        restTestInfiniteScrollMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testInfiniteScroll.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestInfiniteScrollsWithEagerRelationshipsIsEnabled() throws Exception {
        when(testInfiniteScrollRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestInfiniteScrollMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testInfiniteScrollRepositoryMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestInfiniteScrollsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testInfiniteScrollRepositoryMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestInfiniteScrollMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testInfiniteScrollRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestInfiniteScroll() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        // Get the testInfiniteScroll
        restTestInfiniteScrollMockMvc
            .perform(get(ENTITY_API_URL_ID, testInfiniteScroll.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testInfiniteScroll.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestInfiniteScroll() throws Exception {
        // Get the testInfiniteScroll
        restTestInfiniteScrollMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestInfiniteScroll() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testInfiniteScroll
        TestInfiniteScroll updatedTestInfiniteScroll = testInfiniteScrollRepository.findById(testInfiniteScroll.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestInfiniteScroll are not directly saved in db
        em.detach(updatedTestInfiniteScroll);

        restTestInfiniteScrollMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestInfiniteScroll.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestInfiniteScroll))
            )
            .andExpect(status().isOk());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestInfiniteScrollToMatchAllProperties(updatedTestInfiniteScroll);
    }

    @Test
    @Transactional
    void putNonExistingTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testInfiniteScroll.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testInfiniteScroll))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testInfiniteScroll))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testInfiniteScroll)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestInfiniteScrollWithPatch() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testInfiniteScroll using partial update
        TestInfiniteScroll partialUpdatedTestInfiniteScroll = new TestInfiniteScroll();
        partialUpdatedTestInfiniteScroll.setId(testInfiniteScroll.getId());

        restTestInfiniteScrollMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestInfiniteScroll.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestInfiniteScroll))
            )
            .andExpect(status().isOk());

        // Validate the TestInfiniteScroll in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestInfiniteScrollUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestInfiniteScroll, testInfiniteScroll),
            getPersistedTestInfiniteScroll(testInfiniteScroll)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestInfiniteScrollWithPatch() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testInfiniteScroll using partial update
        TestInfiniteScroll partialUpdatedTestInfiniteScroll = new TestInfiniteScroll();
        partialUpdatedTestInfiniteScroll.setId(testInfiniteScroll.getId());

        restTestInfiniteScrollMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestInfiniteScroll.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestInfiniteScroll))
            )
            .andExpect(status().isOk());

        // Validate the TestInfiniteScroll in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestInfiniteScrollUpdatableFieldsEquals(
            partialUpdatedTestInfiniteScroll,
            getPersistedTestInfiniteScroll(partialUpdatedTestInfiniteScroll)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testInfiniteScroll.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testInfiniteScroll))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testInfiniteScroll))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestInfiniteScroll() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testInfiniteScroll.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestInfiniteScrollMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testInfiniteScroll)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestInfiniteScroll in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestInfiniteScroll() throws Exception {
        // Initialize the database
        insertedTestInfiniteScroll = testInfiniteScrollRepository.saveAndFlush(testInfiniteScroll);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testInfiniteScroll
        restTestInfiniteScrollMockMvc
            .perform(delete(ENTITY_API_URL_ID, testInfiniteScroll.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testInfiniteScrollRepository.count();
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

    protected TestInfiniteScroll getPersistedTestInfiniteScroll(TestInfiniteScroll testInfiniteScroll) {
        return testInfiniteScrollRepository.findById(testInfiniteScroll.getId()).orElseThrow();
    }

    protected void assertPersistedTestInfiniteScrollToMatchAllProperties(TestInfiniteScroll expectedTestInfiniteScroll) {
        assertTestInfiniteScrollAllPropertiesEquals(expectedTestInfiniteScroll, getPersistedTestInfiniteScroll(expectedTestInfiniteScroll));
    }

    protected void assertPersistedTestInfiniteScrollToMatchUpdatableProperties(TestInfiniteScroll expectedTestInfiniteScroll) {
        assertTestInfiniteScrollAllUpdatablePropertiesEquals(
            expectedTestInfiniteScroll,
            getPersistedTestInfiniteScroll(expectedTestInfiniteScroll)
        );
    }
}
