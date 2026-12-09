package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestManyRelPaginDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestManyRelPaginDTO;
import com.mycompany.myapp.repository.TestManyRelPaginDTORepository;
import com.mycompany.myapp.service.TestManyRelPaginDTOService;
import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
import com.mycompany.myapp.service.mapper.TestManyRelPaginDTOMapper;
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
 * Integration tests for the {@link TestManyRelPaginDTOResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestManyRelPaginDTOResourceIT {

    private static final String ENTITY_API_URL = "/api/test-many-rel-pagin-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestManyRelPaginDTORepository testManyRelPaginDTORepository;

    @Mock
    private TestManyRelPaginDTORepository testManyRelPaginDTORepositoryMock;

    @Autowired
    private TestManyRelPaginDTOMapper testManyRelPaginDTOMapper;

    @Mock
    private TestManyRelPaginDTOService testManyRelPaginDTOServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestManyRelPaginDTOMockMvc;

    private TestManyRelPaginDTO testManyRelPaginDTO;

    private TestManyRelPaginDTO insertedTestManyRelPaginDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyRelPaginDTO createEntity() {
        return new TestManyRelPaginDTO();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestManyRelPaginDTO createUpdatedEntity() {
        return new TestManyRelPaginDTO();
    }

    @BeforeEach
    void initTest() {
        testManyRelPaginDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestManyRelPaginDTO != null) {
            testManyRelPaginDTORepository.delete(insertedTestManyRelPaginDTO);
            insertedTestManyRelPaginDTO = null;
        }
    }

    @Test
    @Transactional
    void createTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);
        var returnedTestManyRelPaginDTODTO = om.readValue(
            restTestManyRelPaginDTOMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyRelPaginDTODTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestManyRelPaginDTODTO.class
        );

        // Validate the TestManyRelPaginDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTestManyRelPaginDTO = testManyRelPaginDTOMapper.toEntity(returnedTestManyRelPaginDTODTO);
        assertTestManyRelPaginDTOUpdatableFieldsEquals(
            returnedTestManyRelPaginDTO,
            getPersistedTestManyRelPaginDTO(returnedTestManyRelPaginDTO)
        );

        insertedTestManyRelPaginDTO = returnedTestManyRelPaginDTO;
    }

    @Test
    @Transactional
    void createTestManyRelPaginDTOWithExistingId() throws Exception {
        // Create the TestManyRelPaginDTO with an existing ID
        testManyRelPaginDTO.setId(1L);
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestManyRelPaginDTOMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyRelPaginDTODTO)))
            .andExpect(status().isBadRequest());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestManyRelPaginDTOS() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        // Get all the testManyRelPaginDTOList
        restTestManyRelPaginDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testManyRelPaginDTO.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestManyRelPaginDTOSWithEagerRelationshipsIsEnabled() throws Exception {
        when(testManyRelPaginDTOServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestManyRelPaginDTOMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testManyRelPaginDTOServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestManyRelPaginDTOSWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testManyRelPaginDTOServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTestManyRelPaginDTOMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testManyRelPaginDTORepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestManyRelPaginDTO() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        // Get the testManyRelPaginDTO
        restTestManyRelPaginDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, testManyRelPaginDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testManyRelPaginDTO.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTestManyRelPaginDTO() throws Exception {
        // Get the testManyRelPaginDTO
        restTestManyRelPaginDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestManyRelPaginDTO() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyRelPaginDTO
        TestManyRelPaginDTO updatedTestManyRelPaginDTO = testManyRelPaginDTORepository.findById(testManyRelPaginDTO.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestManyRelPaginDTO are not directly saved in db
        em.detach(updatedTestManyRelPaginDTO);
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(updatedTestManyRelPaginDTO);

        restTestManyRelPaginDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testManyRelPaginDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestManyRelPaginDTOToMatchAllProperties(updatedTestManyRelPaginDTO);
    }

    @Test
    @Transactional
    void putNonExistingTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testManyRelPaginDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testManyRelPaginDTODTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestManyRelPaginDTOWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyRelPaginDTO using partial update
        TestManyRelPaginDTO partialUpdatedTestManyRelPaginDTO = new TestManyRelPaginDTO();
        partialUpdatedTestManyRelPaginDTO.setId(testManyRelPaginDTO.getId());

        restTestManyRelPaginDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyRelPaginDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyRelPaginDTO))
            )
            .andExpect(status().isOk());

        // Validate the TestManyRelPaginDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyRelPaginDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestManyRelPaginDTO, testManyRelPaginDTO),
            getPersistedTestManyRelPaginDTO(testManyRelPaginDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestManyRelPaginDTOWithPatch() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testManyRelPaginDTO using partial update
        TestManyRelPaginDTO partialUpdatedTestManyRelPaginDTO = new TestManyRelPaginDTO();
        partialUpdatedTestManyRelPaginDTO.setId(testManyRelPaginDTO.getId());

        restTestManyRelPaginDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestManyRelPaginDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestManyRelPaginDTO))
            )
            .andExpect(status().isOk());

        // Validate the TestManyRelPaginDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestManyRelPaginDTOUpdatableFieldsEquals(
            partialUpdatedTestManyRelPaginDTO,
            getPersistedTestManyRelPaginDTO(partialUpdatedTestManyRelPaginDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testManyRelPaginDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestManyRelPaginDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testManyRelPaginDTO.setId(longCount.incrementAndGet());

        // Create the TestManyRelPaginDTO
        TestManyRelPaginDTODTO testManyRelPaginDTODTO = testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestManyRelPaginDTOMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testManyRelPaginDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestManyRelPaginDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestManyRelPaginDTO() throws Exception {
        // Initialize the database
        insertedTestManyRelPaginDTO = testManyRelPaginDTORepository.saveAndFlush(testManyRelPaginDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testManyRelPaginDTO
        restTestManyRelPaginDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, testManyRelPaginDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testManyRelPaginDTORepository.count();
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

    protected TestManyRelPaginDTO getPersistedTestManyRelPaginDTO(TestManyRelPaginDTO testManyRelPaginDTO) {
        return testManyRelPaginDTORepository.findById(testManyRelPaginDTO.getId()).orElseThrow();
    }

    protected void assertPersistedTestManyRelPaginDTOToMatchAllProperties(TestManyRelPaginDTO expectedTestManyRelPaginDTO) {
        assertTestManyRelPaginDTOAllPropertiesEquals(
            expectedTestManyRelPaginDTO,
            getPersistedTestManyRelPaginDTO(expectedTestManyRelPaginDTO)
        );
    }

    protected void assertPersistedTestManyRelPaginDTOToMatchUpdatableProperties(TestManyRelPaginDTO expectedTestManyRelPaginDTO) {
        assertTestManyRelPaginDTOAllUpdatablePropertiesEquals(
            expectedTestManyRelPaginDTO,
            getPersistedTestManyRelPaginDTO(expectedTestManyRelPaginDTO)
        );
    }
}
