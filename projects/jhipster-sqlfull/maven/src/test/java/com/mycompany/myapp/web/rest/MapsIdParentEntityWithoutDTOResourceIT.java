package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdParentEntityWithoutDTORepository;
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
 * Integration tests for the {@link MapsIdParentEntityWithoutDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdParentEntityWithoutDTOResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/maps-id-parent-entity-without-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdParentEntityWithoutDTOMockMvc;

    private MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO;

    private MapsIdParentEntityWithoutDTO insertedMapsIdParentEntityWithoutDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdParentEntityWithoutDTO createEntity() {
        return new MapsIdParentEntityWithoutDTO().name(DEFAULT_NAME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdParentEntityWithoutDTO createUpdatedEntity() {
        return new MapsIdParentEntityWithoutDTO().name(UPDATED_NAME);
    }

    @BeforeEach
    void initTest() {
        mapsIdParentEntityWithoutDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdParentEntityWithoutDTO != null) {
            mapsIdParentEntityWithoutDTORepository.delete(insertedMapsIdParentEntityWithoutDTO);
            insertedMapsIdParentEntityWithoutDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdParentEntityWithoutDTO
        var returnedMapsIdParentEntityWithoutDTO = om.readValue(
            restMapsIdParentEntityWithoutDTOMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdParentEntityWithoutDTO.class
        );

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMapsIdParentEntityWithoutDTOUpdatableFieldsEquals(
            returnedMapsIdParentEntityWithoutDTO,
            getPersistedMapsIdParentEntityWithoutDTO(returnedMapsIdParentEntityWithoutDTO)
        );

        insertedMapsIdParentEntityWithoutDTO = returnedMapsIdParentEntityWithoutDTO;
    }

    @Test
    @Transactional
    void createMapsIdParentEntityWithoutDTOWithExistingId() throws Exception {
        // Create the MapsIdParentEntityWithoutDTO with an existing ID
        mapsIdParentEntityWithoutDTO.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMapsIdParentEntityWithoutDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        // Get all the mapsIdParentEntityWithoutDTOList
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdParentEntityWithoutDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)));
    }

    @Test
    @Transactional
    void getMapsIdParentEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        // Get the mapsIdParentEntityWithoutDTO
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdParentEntityWithoutDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdParentEntityWithoutDTO.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdParentEntityWithoutDTO() throws Exception {
        // Get the mapsIdParentEntityWithoutDTO
        restMapsIdParentEntityWithoutDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdParentEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithoutDTO
        MapsIdParentEntityWithoutDTO updatedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository
            .findById(mapsIdParentEntityWithoutDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdParentEntityWithoutDTO are not directly saved in db
        em.detach(updatedMapsIdParentEntityWithoutDTO);
        updatedMapsIdParentEntityWithoutDTO.name(UPDATED_NAME);

        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdParentEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdParentEntityWithoutDTOToMatchAllProperties(updatedMapsIdParentEntityWithoutDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdParentEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdParentEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithoutDTO using partial update
        MapsIdParentEntityWithoutDTO partialUpdatedMapsIdParentEntityWithoutDTO = new MapsIdParentEntityWithoutDTO();
        partialUpdatedMapsIdParentEntityWithoutDTO.setId(mapsIdParentEntityWithoutDTO.getId());

        partialUpdatedMapsIdParentEntityWithoutDTO.name(UPDATED_NAME);

        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdParentEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdParentEntityWithoutDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdParentEntityWithoutDTO, mapsIdParentEntityWithoutDTO),
            getPersistedMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdParentEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdParentEntityWithoutDTO using partial update
        MapsIdParentEntityWithoutDTO partialUpdatedMapsIdParentEntityWithoutDTO = new MapsIdParentEntityWithoutDTO();
        partialUpdatedMapsIdParentEntityWithoutDTO.setId(mapsIdParentEntityWithoutDTO.getId());

        partialUpdatedMapsIdParentEntityWithoutDTO.name(UPDATED_NAME);

        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdParentEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdParentEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdParentEntityWithoutDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdParentEntityWithoutDTO,
            getPersistedMapsIdParentEntityWithoutDTO(partialUpdatedMapsIdParentEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdParentEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdParentEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdParentEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdParentEntityWithoutDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdParentEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdParentEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.saveAndFlush(mapsIdParentEntityWithoutDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdParentEntityWithoutDTO
        restMapsIdParentEntityWithoutDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdParentEntityWithoutDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdParentEntityWithoutDTORepository.count();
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

    protected MapsIdParentEntityWithoutDTO getPersistedMapsIdParentEntityWithoutDTO(
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO
    ) {
        return mapsIdParentEntityWithoutDTORepository.findById(mapsIdParentEntityWithoutDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdParentEntityWithoutDTOToMatchAllProperties(
        MapsIdParentEntityWithoutDTO expectedMapsIdParentEntityWithoutDTO
    ) {
        assertMapsIdParentEntityWithoutDTOAllPropertiesEquals(
            expectedMapsIdParentEntityWithoutDTO,
            getPersistedMapsIdParentEntityWithoutDTO(expectedMapsIdParentEntityWithoutDTO)
        );
    }

    protected void assertPersistedMapsIdParentEntityWithoutDTOToMatchUpdatableProperties(
        MapsIdParentEntityWithoutDTO expectedMapsIdParentEntityWithoutDTO
    ) {
        assertMapsIdParentEntityWithoutDTOAllUpdatablePropertiesEquals(
            expectedMapsIdParentEntityWithoutDTO,
            getPersistedMapsIdParentEntityWithoutDTO(expectedMapsIdParentEntityWithoutDTO)
        );
    }
}
