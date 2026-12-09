package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO;
import com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithoutDTORepository;
import com.mycompany.myapp.repository.MapsIdParentEntityWithoutDTORepository;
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
 * Integration tests for the {@link MapsIdChildEntityWithoutDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdChildEntityWithoutDTOResourceIT {

    private static final Instant DEFAULT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/maps-id-child-entity-without-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository;

    @Autowired
    private MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdChildEntityWithoutDTOMockMvc;

    private MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO;

    private MapsIdChildEntityWithoutDTO insertedMapsIdChildEntityWithoutDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdChildEntityWithoutDTO createEntity(EntityManager em) {
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO = new MapsIdChildEntityWithoutDTO().date(DEFAULT_DATE);
        // Add required entity
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO;
        if (TestUtil.findAll(em, MapsIdParentEntityWithoutDTO.class).isEmpty()) {
            mapsIdParentEntityWithoutDTO = MapsIdParentEntityWithoutDTOResourceIT.createEntity();
            em.persist(mapsIdParentEntityWithoutDTO);
            em.flush();
        } else {
            mapsIdParentEntityWithoutDTO = TestUtil.findAll(em, MapsIdParentEntityWithoutDTO.class).getFirst();
        }
        mapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTO);
        return mapsIdChildEntityWithoutDTO;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdChildEntityWithoutDTO createUpdatedEntity(EntityManager em) {
        MapsIdChildEntityWithoutDTO updatedMapsIdChildEntityWithoutDTO = new MapsIdChildEntityWithoutDTO().date(UPDATED_DATE);
        // Add required entity
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO;
        mapsIdParentEntityWithoutDTO = MapsIdParentEntityWithoutDTOResourceIT.createUpdatedEntity();
        em.persist(mapsIdParentEntityWithoutDTO);
        em.flush();
        updatedMapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTO);
        return updatedMapsIdChildEntityWithoutDTO;
    }

    @BeforeEach
    void initTest() {
        mapsIdChildEntityWithoutDTO = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdChildEntityWithoutDTO != null) {
            mapsIdChildEntityWithoutDTORepository.delete(insertedMapsIdChildEntityWithoutDTO);
            insertedMapsIdChildEntityWithoutDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdChildEntityWithoutDTO
        var returnedMapsIdChildEntityWithoutDTO = om.readValue(
            restMapsIdChildEntityWithoutDTOMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdChildEntityWithoutDTO.class
        );

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMapsIdChildEntityWithoutDTOUpdatableFieldsEquals(
            returnedMapsIdChildEntityWithoutDTO,
            getPersistedMapsIdChildEntityWithoutDTO(returnedMapsIdChildEntityWithoutDTO)
        );

        assertMapsIdChildEntityWithoutDTOMapsIdRelationshipPersistedValue(mapsIdChildEntityWithoutDTO, returnedMapsIdChildEntityWithoutDTO);

        insertedMapsIdChildEntityWithoutDTO = returnedMapsIdChildEntityWithoutDTO;
    }

    @Test
    @Transactional
    void createMapsIdChildEntityWithoutDTOWithExistingId() throws Exception {
        // Create the MapsIdChildEntityWithoutDTO with an existing ID
        mapsIdChildEntityWithoutDTO.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void updateMapsIdChildEntityWithoutDTOMapsIdAssociationWithNewId() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Add a new parent entity
        MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO = MapsIdParentEntityWithoutDTOResourceIT.createUpdatedEntity();
        em.persist(mapsIdParentEntityWithoutDTO);
        em.flush();

        // Load the mapsIdChildEntityWithoutDTO
        MapsIdChildEntityWithoutDTO updatedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository
            .findById(mapsIdChildEntityWithoutDTO.getId())
            .orElseThrow();
        assertThat(updatedMapsIdChildEntityWithoutDTO).isNotNull();
        // Disconnect from session so that the updates on updatedMapsIdChildEntityWithoutDTO are not directly saved in db
        em.detach(updatedMapsIdChildEntityWithoutDTO);

        // Update the MapsIdParentEntityWithoutDTO with new association value
        updatedMapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTO);

        // Update the entity
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdChildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);

        /**
         * Validate the id for MapsId, the ids must be same
         * Uncomment the following line for assertion. However, please note that there is a known issue and uncommenting will fail the test.
         * Please look at https://github.com/jhipster/generator-jhipster/issues/9100. You can modify this test as necessary.
         * assertThat(testMapsIdChildEntityWithoutDTO.getId()).isEqualTo(testMapsIdChildEntityWithoutDTO.getMapsIdParentEntityWithoutDTO().getId());
         */
    }

    @Test
    @Transactional
    void getAllMapsIdChildEntityWithoutDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        // Get all the mapsIdChildEntityWithoutDTOList
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdChildEntityWithoutDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
    }

    @Test
    @Transactional
    void getMapsIdChildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        // Get the mapsIdChildEntityWithoutDTO
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdChildEntityWithoutDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdChildEntityWithoutDTO.getId().intValue()))
            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdChildEntityWithoutDTO() throws Exception {
        // Get the mapsIdChildEntityWithoutDTO
        restMapsIdChildEntityWithoutDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdChildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithoutDTO
        MapsIdChildEntityWithoutDTO updatedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository
            .findById(mapsIdChildEntityWithoutDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdChildEntityWithoutDTO are not directly saved in db
        em.detach(updatedMapsIdChildEntityWithoutDTO);
        updatedMapsIdChildEntityWithoutDTO.date(UPDATED_DATE);

        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdChildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdChildEntityWithoutDTOToMatchAllProperties(updatedMapsIdChildEntityWithoutDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdChildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdChildEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithoutDTO using partial update
        MapsIdChildEntityWithoutDTO partialUpdatedMapsIdChildEntityWithoutDTO = new MapsIdChildEntityWithoutDTO();
        partialUpdatedMapsIdChildEntityWithoutDTO.setId(mapsIdChildEntityWithoutDTO.getId());

        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdChildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdChildEntityWithoutDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdChildEntityWithoutDTO, mapsIdChildEntityWithoutDTO),
            getPersistedMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdChildEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdChildEntityWithoutDTO using partial update
        MapsIdChildEntityWithoutDTO partialUpdatedMapsIdChildEntityWithoutDTO = new MapsIdChildEntityWithoutDTO();
        partialUpdatedMapsIdChildEntityWithoutDTO.setId(mapsIdChildEntityWithoutDTO.getId());

        partialUpdatedMapsIdChildEntityWithoutDTO.date(UPDATED_DATE);

        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdChildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdChildEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdChildEntityWithoutDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdChildEntityWithoutDTO,
            getPersistedMapsIdChildEntityWithoutDTO(partialUpdatedMapsIdChildEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdChildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdChildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdChildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mapsIdChildEntityWithoutDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdChildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdChildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.saveAndFlush(mapsIdChildEntityWithoutDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdChildEntityWithoutDTO
        restMapsIdChildEntityWithoutDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdChildEntityWithoutDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdChildEntityWithoutDTORepository.count();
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

    protected MapsIdChildEntityWithoutDTO getPersistedMapsIdChildEntityWithoutDTO(MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO) {
        return mapsIdChildEntityWithoutDTORepository.findById(mapsIdChildEntityWithoutDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdChildEntityWithoutDTOToMatchAllProperties(
        MapsIdChildEntityWithoutDTO expectedMapsIdChildEntityWithoutDTO
    ) {
        assertMapsIdChildEntityWithoutDTOAllPropertiesEquals(
            expectedMapsIdChildEntityWithoutDTO,
            getPersistedMapsIdChildEntityWithoutDTO(expectedMapsIdChildEntityWithoutDTO)
        );
    }

    protected void assertPersistedMapsIdChildEntityWithoutDTOToMatchUpdatableProperties(
        MapsIdChildEntityWithoutDTO expectedMapsIdChildEntityWithoutDTO
    ) {
        assertMapsIdChildEntityWithoutDTOAllUpdatablePropertiesEquals(
            expectedMapsIdChildEntityWithoutDTO,
            getPersistedMapsIdChildEntityWithoutDTO(expectedMapsIdChildEntityWithoutDTO)
        );
    }
}
