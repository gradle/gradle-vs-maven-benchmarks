package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithDTORepository;
import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdChildEntityWithDTOMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link MapsIdChildEntityWithDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdChildEntityWithDTOResourceIT {

    private static final Instant DEFAULT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/maps-id-child-entity-with-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository;

    @Autowired
    private MapsIdChildEntityWithDTOMapper mapsIdChildEntityWithDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdChildEntityWithDTOMockMvc;

    private MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO;

    private MapsIdChildEntityWithDTO insertedMapsIdChildEntityWithDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdChildEntityWithDTO createEntity(EntityManager em) {
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = new MapsIdChildEntityWithDTO().date(DEFAULT_DATE);
        // Add required entity
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO;
        if (TestUtil.findAll(em, MapsIdParentEntityWithDTO.class).isEmpty()) {
            mapsIdParentEntityWithDTO = MapsIdParentEntityWithDTOResourceIT.createEntity();
            em.persist(mapsIdParentEntityWithDTO);
            em.flush();
        } else {
            mapsIdParentEntityWithDTO = TestUtil.findAll(em, MapsIdParentEntityWithDTO.class).getFirst();
        }
        mapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTO);
        return mapsIdChildEntityWithDTO;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdChildEntityWithDTO createUpdatedEntity(EntityManager em) {
        MapsIdChildEntityWithDTO updatedMapsIdChildEntityWithDTO = new MapsIdChildEntityWithDTO().date(UPDATED_DATE);
        // Add required entity
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO;
        mapsIdParentEntityWithDTO = MapsIdParentEntityWithDTOResourceIT.createUpdatedEntity();
        em.persist(mapsIdParentEntityWithDTO);
        em.flush();
        updatedMapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTO);
        return updatedMapsIdChildEntityWithDTO;
    }

    @BeforeEach
    void initTest() {
        mapsIdChildEntityWithDTO = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdChildEntityWithDTO != null) {
            mapsIdChildEntityWithDTORepository.delete(insertedMapsIdChildEntityWithDTO);
            insertedMapsIdChildEntityWithDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);
        var returnedMapsIdChildEntityWithDTODTO = om.readValue(
            restMapsIdChildEntityWithDTOMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdChildEntityWithDTODTO.class
        );

        // Validate the MapsIdChildEntityWithDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTOMapper.toEntity(returnedMapsIdChildEntityWithDTODTO);
        assertMapsIdChildEntityWithDTOUpdatableFieldsEquals(
            returnedMapsIdChildEntityWithDTO,
            getPersistedMapsIdChildEntityWithDTO(returnedMapsIdChildEntityWithDTO)
        );

        assertMapsIdChildEntityWithDTOMapsIdRelationshipPersistedValue(mapsIdChildEntityWithDTO, returnedMapsIdChildEntityWithDTO);

        insertedMapsIdChildEntityWithDTO = returnedMapsIdChildEntityWithDTO;
    }

    @Test
    @Transactional
    void createMapsIdChildEntityWithDTOWithExistingId() throws Exception {
        // Create the MapsIdChildEntityWithDTO with an existing ID
        mapsIdChildEntityWithDTO.setId(1L);
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void updateMapsIdChildEntityWithDTOMapsIdAssociationWithNewId() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Add a new parent entity
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO = MapsIdParentEntityWithDTOResourceIT.createUpdatedEntity();
        em.persist(mapsIdParentEntityWithDTO);
        em.flush();

        // Load the mapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTO updatedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository
            .findById(mapsIdChildEntityWithDTO.getId())
            .orElseThrow();
        assertThat(updatedMapsIdChildEntityWithDTO).isNotNull();
        // Disconnect from session so that the updates on updatedMapsIdChildEntityWithDTO are not directly saved in db
        em.detach(updatedMapsIdChildEntityWithDTO);

        // Update the MapsIdParentEntityWithDTO with new association value
        updatedMapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTO);
        MapsIdChildEntityWithDTODTO updatedMapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(
            updatedMapsIdChildEntityWithDTO
        );
        assertThat(updatedMapsIdChildEntityWithDTODTO).isNotNull();

        // Update the entity
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdChildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);

        /**
         * Validate the id for MapsId, the ids must be same
         * Uncomment the following line for assertion. However, please note that there is a known issue and uncommenting will fail the test.
         * Please look at https://github.com/jhipster/generator-jhipster/issues/9100. You can modify this test as necessary.
         * assertThat(testMapsIdChildEntityWithDTO.getId()).isEqualTo(testMapsIdChildEntityWithDTO.getMapsIdParentEntityWithDTO().getId());
         */
    }

    @Test
    @Transactional
    void getAllMapsIdChildEntityWithDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        // Get all the mapsIdChildEntityWithDTOList
        restMapsIdChildEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdChildEntityWithDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
    }

    @Test
    @Transactional
    void getMapsIdChildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        // Get the mapsIdChildEntityWithDTO
        restMapsIdChildEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdChildEntityWithDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdChildEntityWithDTO.getId().intValue()))
            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdChildEntityWithDTO() throws Exception {
        // Get the mapsIdChildEntityWithDTO
        restMapsIdChildEntityWithDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdChildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTO updatedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository
            .findById(mapsIdChildEntityWithDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdChildEntityWithDTO are not directly saved in db
        em.detach(updatedMapsIdChildEntityWithDTO);
        updatedMapsIdChildEntityWithDTO.date(UPDATED_DATE);
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(updatedMapsIdChildEntityWithDTO);

        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdChildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdChildEntityWithDTOToMatchAllProperties(updatedMapsIdChildEntityWithDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdChildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdChildEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithDTO using partial update
        MapsIdChildEntityWithDTO partialUpdatedMapsIdChildEntityWithDTO = new MapsIdChildEntityWithDTO();
        partialUpdatedMapsIdChildEntityWithDTO.setId(mapsIdChildEntityWithDTO.getId());

        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdChildEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdChildEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdChildEntityWithDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdChildEntityWithDTO, mapsIdChildEntityWithDTO),
            getPersistedMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdChildEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithDTO using partial update
        MapsIdChildEntityWithDTO partialUpdatedMapsIdChildEntityWithDTO = new MapsIdChildEntityWithDTO();
        partialUpdatedMapsIdChildEntityWithDTO.setId(mapsIdChildEntityWithDTO.getId());

        partialUpdatedMapsIdChildEntityWithDTO.date(UPDATED_DATE);

        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdChildEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdChildEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdChildEntityWithDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdChildEntityWithDTO,
            getPersistedMapsIdChildEntityWithDTO(partialUpdatedMapsIdChildEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdChildEntityWithDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdChildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdChildEntityWithDTO
        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mapsIdChildEntityWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdChildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdChildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.saveAndFlush(mapsIdChildEntityWithDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdChildEntityWithDTO
        restMapsIdChildEntityWithDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdChildEntityWithDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdChildEntityWithDTORepository.count();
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

    protected MapsIdChildEntityWithDTO getPersistedMapsIdChildEntityWithDTO(MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO) {
        return mapsIdChildEntityWithDTORepository.findById(mapsIdChildEntityWithDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdChildEntityWithDTOToMatchAllProperties(MapsIdChildEntityWithDTO expectedMapsIdChildEntityWithDTO) {
        assertMapsIdChildEntityWithDTOAllPropertiesEquals(
            expectedMapsIdChildEntityWithDTO,
            getPersistedMapsIdChildEntityWithDTO(expectedMapsIdChildEntityWithDTO)
        );
    }

    protected void assertPersistedMapsIdChildEntityWithDTOToMatchUpdatableProperties(
        MapsIdChildEntityWithDTO expectedMapsIdChildEntityWithDTO
    ) {
        assertMapsIdChildEntityWithDTOAllUpdatablePropertiesEquals(
            expectedMapsIdChildEntityWithDTO,
            getPersistedMapsIdChildEntityWithDTO(expectedMapsIdChildEntityWithDTO)
        );
    }
}
