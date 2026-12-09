package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdParentEntityWithDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdParentEntityWithDTORepository;
import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdParentEntityWithDTOMapper;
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
 * Integration tests for the {@link MapsIdParentEntityWithDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdParentEntityWithDTOResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/maps-id-parent-entity-with-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository;

    @Autowired
    private MapsIdParentEntityWithDTOMapper mapsIdParentEntityWithDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdParentEntityWithDTOMockMvc;

    private MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO;

    private MapsIdParentEntityWithDTO insertedMapsIdParentEntityWithDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdParentEntityWithDTO createEntity() {
        return new MapsIdParentEntityWithDTO().name(DEFAULT_NAME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdParentEntityWithDTO createUpdatedEntity() {
        return new MapsIdParentEntityWithDTO().name(UPDATED_NAME);
    }

    @BeforeEach
    void initTest() {
        mapsIdParentEntityWithDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdParentEntityWithDTO != null) {
            mapsIdParentEntityWithDTORepository.delete(insertedMapsIdParentEntityWithDTO);
            insertedMapsIdParentEntityWithDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);
        var returnedMapsIdParentEntityWithDTODTO = om.readValue(
            restMapsIdParentEntityWithDTOMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdParentEntityWithDTODTO.class
        );

        // Validate the MapsIdParentEntityWithDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTOMapper.toEntity(returnedMapsIdParentEntityWithDTODTO);
        assertMapsIdParentEntityWithDTOUpdatableFieldsEquals(
            returnedMapsIdParentEntityWithDTO,
            getPersistedMapsIdParentEntityWithDTO(returnedMapsIdParentEntityWithDTO)
        );

        insertedMapsIdParentEntityWithDTO = returnedMapsIdParentEntityWithDTO;
    }

    @Test
    @Transactional
    void createMapsIdParentEntityWithDTOWithExistingId() throws Exception {
        // Create the MapsIdParentEntityWithDTO with an existing ID
        mapsIdParentEntityWithDTO.setId(1L);
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMapsIdParentEntityWithDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        // Get all the mapsIdParentEntityWithDTOList
        restMapsIdParentEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdParentEntityWithDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)));
    }

    @Test
    @Transactional
    void getMapsIdParentEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        // Get the mapsIdParentEntityWithDTO
        restMapsIdParentEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdParentEntityWithDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdParentEntityWithDTO.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdParentEntityWithDTO() throws Exception {
        // Get the mapsIdParentEntityWithDTO
        restMapsIdParentEntityWithDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdParentEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTO updatedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository
            .findById(mapsIdParentEntityWithDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdParentEntityWithDTO are not directly saved in db
        em.detach(updatedMapsIdParentEntityWithDTO);
        updatedMapsIdParentEntityWithDTO.name(UPDATED_NAME);
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(updatedMapsIdParentEntityWithDTO);

        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdParentEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdParentEntityWithDTOToMatchAllProperties(updatedMapsIdParentEntityWithDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdParentEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdParentEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithDTO using partial update
        MapsIdParentEntityWithDTO partialUpdatedMapsIdParentEntityWithDTO = new MapsIdParentEntityWithDTO();
        partialUpdatedMapsIdParentEntityWithDTO.setId(mapsIdParentEntityWithDTO.getId());

        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdParentEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdParentEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdParentEntityWithDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdParentEntityWithDTO, mapsIdParentEntityWithDTO),
            getPersistedMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdParentEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithDTO using partial update
        MapsIdParentEntityWithDTO partialUpdatedMapsIdParentEntityWithDTO = new MapsIdParentEntityWithDTO();
        partialUpdatedMapsIdParentEntityWithDTO.setId(mapsIdParentEntityWithDTO.getId());

        partialUpdatedMapsIdParentEntityWithDTO.name(UPDATED_NAME);

        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdParentEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdParentEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdParentEntityWithDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdParentEntityWithDTO,
            getPersistedMapsIdParentEntityWithDTO(partialUpdatedMapsIdParentEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdParentEntityWithDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdParentEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdParentEntityWithDTO
        MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdParentEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdParentEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.saveAndFlush(mapsIdParentEntityWithDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdParentEntityWithDTO
        restMapsIdParentEntityWithDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdParentEntityWithDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdParentEntityWithDTORepository.count();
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

    protected MapsIdParentEntityWithDTO getPersistedMapsIdParentEntityWithDTO(MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO) {
        return mapsIdParentEntityWithDTORepository.findById(mapsIdParentEntityWithDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdParentEntityWithDTOToMatchAllProperties(
        MapsIdParentEntityWithDTO expectedMapsIdParentEntityWithDTO
    ) {
        assertMapsIdParentEntityWithDTOAllPropertiesEquals(
            expectedMapsIdParentEntityWithDTO,
            getPersistedMapsIdParentEntityWithDTO(expectedMapsIdParentEntityWithDTO)
        );
    }

    protected void assertPersistedMapsIdParentEntityWithDTOToMatchUpdatableProperties(
        MapsIdParentEntityWithDTO expectedMapsIdParentEntityWithDTO
    ) {
        assertMapsIdParentEntityWithDTOAllUpdatablePropertiesEquals(
            expectedMapsIdParentEntityWithDTO,
            getPersistedMapsIdParentEntityWithDTO(expectedMapsIdParentEntityWithDTO)
        );
    }
}
