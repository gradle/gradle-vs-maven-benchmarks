package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestMapstructAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestMapstruct;
import com.mycompany.myapp.repository.TestMapstructRepository;
import com.mycompany.myapp.repository.UserRepository;
import com.mycompany.myapp.service.dto.TestMapstructDTO;
import com.mycompany.myapp.service.mapper.TestMapstructMapper;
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
 * Integration tests for the {@link TestMapstructResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestMapstructResourceIT {

    private static final String ENTITY_API_URL = "/api/test-mapstructs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestMapstructRepository testMapstructRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestMapstructRepository testMapstructRepositoryMock;

    @Autowired
    private TestMapstructMapper testMapstructMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestMapstructMockMvc;

    private TestMapstruct testMapstruct;

    private TestMapstruct insertedTestMapstruct;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestMapstruct createEntity() {
        return new TestMapstruct();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestMapstruct createUpdatedEntity() {
        return new TestMapstruct();
    }

    @BeforeEach
    void initTest() {
        testMapstruct = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestMapstruct != null) {
            testMapstructRepository.delete(insertedTestMapstruct);
            insertedTestMapstruct = null;
        }
    }

    @Test
    @Transactional
    void createTestMapstruct() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);
        var returnedTestMapstructDTO = om.readValue(
            restTestMapstructMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testMapstructDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestMapstructDTO.class
        );

        // Validate the TestMapstruct in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTestMapstruct = testMapstructMapper.toEntity(returnedTestMapstructDTO);
        assertTestMapstructUpdatableFieldsEquals(returnedTestMapstruct, getPersistedTestMapstruct(returnedTestMapstruct));

        insertedTestMapstruct = returnedTestMapstruct;
    }

    @Test
    @Transactional
    void createTestMapstructWithExistingId() throws Exception {
        // Create the TestMapstruct with an existing ID
        testMapstruct.setId(1L);
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestMapstructMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testMapstructDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestMapstructs() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        // Get all the testMapstructList
        restTestMapstructMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testMapstruct.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestMapstructsWithEagerRelationshipsIsEnabled() throws Exception {
        when(testMapstructRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestMapstructMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testMapstructRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestMapstructsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testMapstructRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestMapstructMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testMapstructRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestMapstruct() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        // Get the testMapstruct
        restTestMapstructMockMvc
            .perform(get(ENTITY_API_URL_ID, testMapstruct.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testMapstruct.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestMapstruct() throws Exception {
        // Get the testMapstruct
        restTestMapstructMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestMapstruct() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testMapstruct
        TestMapstruct updatedTestMapstruct = testMapstructRepository.findById(testMapstruct.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestMapstruct are not directly saved in db
        em.detach(updatedTestMapstruct);
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(updatedTestMapstruct);

        restTestMapstructMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testMapstructDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testMapstructDTO))
            )
            .andExpect(status().isOk());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestMapstructToMatchAllProperties(updatedTestMapstruct);
    }

    @Test
    @Transactional
    void putNonExistingTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testMapstructDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testMapstructDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testMapstructDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testMapstructDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestMapstructWithPatch() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testMapstruct using partial update
        TestMapstruct partialUpdatedTestMapstruct = new TestMapstruct();
        partialUpdatedTestMapstruct.setId(testMapstruct.getId());

        restTestMapstructMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestMapstruct.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestMapstruct))
            )
            .andExpect(status().isOk());

        // Validate the TestMapstruct in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestMapstructUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestMapstruct, testMapstruct),
            getPersistedTestMapstruct(testMapstruct)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestMapstructWithPatch() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testMapstruct using partial update
        TestMapstruct partialUpdatedTestMapstruct = new TestMapstruct();
        partialUpdatedTestMapstruct.setId(testMapstruct.getId());

        restTestMapstructMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestMapstruct.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestMapstruct))
            )
            .andExpect(status().isOk());

        // Validate the TestMapstruct in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestMapstructUpdatableFieldsEquals(partialUpdatedTestMapstruct, getPersistedTestMapstruct(partialUpdatedTestMapstruct));
    }

    @Test
    @Transactional
    void patchNonExistingTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testMapstructDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testMapstructDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testMapstructDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestMapstruct() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testMapstruct.setId(longCount.incrementAndGet());

        // Create the TestMapstruct
        TestMapstructDTO testMapstructDTO = testMapstructMapper.toDto(testMapstruct);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestMapstructMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testMapstructDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestMapstruct in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestMapstruct() throws Exception {
        // Initialize the database
        insertedTestMapstruct = testMapstructRepository.saveAndFlush(testMapstruct);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testMapstruct
        restTestMapstructMockMvc
            .perform(delete(ENTITY_API_URL_ID, testMapstruct.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testMapstructRepository.count();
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

    protected TestMapstruct getPersistedTestMapstruct(TestMapstruct testMapstruct) {
        return testMapstructRepository.findById(testMapstruct.getId()).orElseThrow();
    }

    protected void assertPersistedTestMapstructToMatchAllProperties(TestMapstruct expectedTestMapstruct) {
        assertTestMapstructAllPropertiesEquals(expectedTestMapstruct, getPersistedTestMapstruct(expectedTestMapstruct));
    }

    protected void assertPersistedTestMapstructToMatchUpdatableProperties(TestMapstruct expectedTestMapstruct) {
        assertTestMapstructAllUpdatablePropertiesEquals(expectedTestMapstruct, getPersistedTestMapstruct(expectedTestMapstruct));
    }
}
