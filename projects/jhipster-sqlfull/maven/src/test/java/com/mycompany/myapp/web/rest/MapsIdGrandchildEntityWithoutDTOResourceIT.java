package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO;
import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithoutDTORepository;
import com.mycompany.myapp.repository.MapsIdGrandchildEntityWithoutDTORepository;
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
 * Integration tests for the {@link MapsIdGrandchildEntityWithoutDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdGrandchildEntityWithoutDTOResourceIT {

    private static final Instant DEFAULT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/maps-id-grandchild-entity-without-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdGrandchildEntityWithoutDTORepository mapsIdGrandchildEntityWithoutDTORepository;

    @Autowired
    private MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdGrandchildEntityWithoutDTOMockMvc;

    private MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO;

    private MapsIdGrandchildEntityWithoutDTO insertedMapsIdGrandchildEntityWithoutDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdGrandchildEntityWithoutDTO createEntity(EntityManager em) {
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO = new MapsIdGrandchildEntityWithoutDTO().date(DEFAULT_DATE);
        // Add required entity
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO;
        if (TestUtil.findAll(em, MapsIdChildEntityWithoutDTO.class).isEmpty()) {
            mapsIdChildEntityWithoutDTO = MapsIdChildEntityWithoutDTOResourceIT.createEntity(em);
            em.persist(mapsIdChildEntityWithoutDTO);
            em.flush();
        } else {
            mapsIdChildEntityWithoutDTO = TestUtil.findAll(em, MapsIdChildEntityWithoutDTO.class).getFirst();
        }
        mapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO);
        return mapsIdGrandchildEntityWithoutDTO;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdGrandchildEntityWithoutDTO createUpdatedEntity(EntityManager em) {
        MapsIdGrandchildEntityWithoutDTO updatedMapsIdGrandchildEntityWithoutDTO = new MapsIdGrandchildEntityWithoutDTO().date(
            UPDATED_DATE
        );
        // Add required entity
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO;
        mapsIdChildEntityWithoutDTO = MapsIdChildEntityWithoutDTOResourceIT.createUpdatedEntity(em);
        em.persist(mapsIdChildEntityWithoutDTO);
        em.flush();
        updatedMapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO);
        return updatedMapsIdGrandchildEntityWithoutDTO;
    }

    @BeforeEach
    void initTest() {
        mapsIdGrandchildEntityWithoutDTO = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdGrandchildEntityWithoutDTO != null) {
            mapsIdGrandchildEntityWithoutDTORepository.delete(insertedMapsIdGrandchildEntityWithoutDTO);
            insertedMapsIdGrandchildEntityWithoutDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdGrandchildEntityWithoutDTO
        var returnedMapsIdGrandchildEntityWithoutDTO = om.readValue(
            restMapsIdGrandchildEntityWithoutDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdGrandchildEntityWithoutDTO.class
        );

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMapsIdGrandchildEntityWithoutDTOUpdatableFieldsEquals(
            returnedMapsIdGrandchildEntityWithoutDTO,
            getPersistedMapsIdGrandchildEntityWithoutDTO(returnedMapsIdGrandchildEntityWithoutDTO)
        );

        assertMapsIdGrandchildEntityWithoutDTOMapsIdRelationshipPersistedValue(
            mapsIdGrandchildEntityWithoutDTO,
            returnedMapsIdGrandchildEntityWithoutDTO
        );

        insertedMapsIdGrandchildEntityWithoutDTO = returnedMapsIdGrandchildEntityWithoutDTO;
    }

    @Test
    @Transactional
    void createMapsIdGrandchildEntityWithoutDTOWithExistingId() throws Exception {
        // Create the MapsIdGrandchildEntityWithoutDTO with an existing ID
        mapsIdGrandchildEntityWithoutDTO.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void updateMapsIdGrandchildEntityWithoutDTOMapsIdAssociationWithNewId() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Add a new parent entity
        MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO = MapsIdChildEntityWithoutDTOResourceIT.createUpdatedEntity(em);
        em.persist(mapsIdChildEntityWithoutDTO);
        em.flush();

        // Load the mapsIdGrandchildEntityWithoutDTO
        MapsIdGrandchildEntityWithoutDTO updatedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository
            .findById(mapsIdGrandchildEntityWithoutDTO.getId())
            .orElseThrow();
        assertThat(updatedMapsIdGrandchildEntityWithoutDTO).isNotNull();
        // Disconnect from session so that the updates on updatedMapsIdGrandchildEntityWithoutDTO are not directly saved in db
        em.detach(updatedMapsIdGrandchildEntityWithoutDTO);

        // Update the MapsIdChildEntityWithoutDTO with new association value
        updatedMapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO);

        // Update the entity
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);

        /**
         * Validate the id for MapsId, the ids must be same
         * Uncomment the following line for assertion. However, please note that there is a known issue and uncommenting will fail the test.
         * Please look at https://github.com/jhipster/generator-jhipster/issues/9100. You can modify this test as necessary.
         * assertThat(testMapsIdGrandchildEntityWithoutDTO.getId()).isEqualTo(testMapsIdGrandchildEntityWithoutDTO.getMapsIdChildEntityWithoutDTO().getId());
         */
    }

    @Test
    @Transactional
    void getAllMapsIdGrandchildEntityWithoutDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        // Get all the mapsIdGrandchildEntityWithoutDTOList
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdGrandchildEntityWithoutDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
    }

    @Test
    @Transactional
    void getMapsIdGrandchildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        // Get the mapsIdGrandchildEntityWithoutDTO
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithoutDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdGrandchildEntityWithoutDTO.getId().intValue()))
            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdGrandchildEntityWithoutDTO() throws Exception {
        // Get the mapsIdGrandchildEntityWithoutDTO
        restMapsIdGrandchildEntityWithoutDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdGrandchildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithoutDTO
        MapsIdGrandchildEntityWithoutDTO updatedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository
            .findById(mapsIdGrandchildEntityWithoutDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdGrandchildEntityWithoutDTO are not directly saved in db
        em.detach(updatedMapsIdGrandchildEntityWithoutDTO);
        updatedMapsIdGrandchildEntityWithoutDTO.date(UPDATED_DATE);

        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdGrandchildEntityWithoutDTOToMatchAllProperties(updatedMapsIdGrandchildEntityWithoutDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdGrandchildEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithoutDTO using partial update
        MapsIdGrandchildEntityWithoutDTO partialUpdatedMapsIdGrandchildEntityWithoutDTO = new MapsIdGrandchildEntityWithoutDTO();
        partialUpdatedMapsIdGrandchildEntityWithoutDTO.setId(mapsIdGrandchildEntityWithoutDTO.getId());

        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdGrandchildEntityWithoutDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdGrandchildEntityWithoutDTO, mapsIdGrandchildEntityWithoutDTO),
            getPersistedMapsIdGrandchildEntityWithoutDTO(mapsIdGrandchildEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdGrandchildEntityWithoutDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithoutDTO using partial update
        MapsIdGrandchildEntityWithoutDTO partialUpdatedMapsIdGrandchildEntityWithoutDTO = new MapsIdGrandchildEntityWithoutDTO();
        partialUpdatedMapsIdGrandchildEntityWithoutDTO.setId(mapsIdGrandchildEntityWithoutDTO.getId());

        partialUpdatedMapsIdGrandchildEntityWithoutDTO.date(UPDATED_DATE);

        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdGrandchildEntityWithoutDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdGrandchildEntityWithoutDTO,
            getPersistedMapsIdGrandchildEntityWithoutDTO(partialUpdatedMapsIdGrandchildEntityWithoutDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithoutDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdGrandchildEntityWithoutDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithoutDTO.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithoutDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdGrandchildEntityWithoutDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdGrandchildEntityWithoutDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.saveAndFlush(
            mapsIdGrandchildEntityWithoutDTO
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdGrandchildEntityWithoutDTO
        restMapsIdGrandchildEntityWithoutDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithoutDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdGrandchildEntityWithoutDTORepository.count();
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

    protected MapsIdGrandchildEntityWithoutDTO getPersistedMapsIdGrandchildEntityWithoutDTO(
        MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO
    ) {
        return mapsIdGrandchildEntityWithoutDTORepository.findById(mapsIdGrandchildEntityWithoutDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdGrandchildEntityWithoutDTOToMatchAllProperties(
        MapsIdGrandchildEntityWithoutDTO expectedMapsIdGrandchildEntityWithoutDTO
    ) {
        assertMapsIdGrandchildEntityWithoutDTOAllPropertiesEquals(
            expectedMapsIdGrandchildEntityWithoutDTO,
            getPersistedMapsIdGrandchildEntityWithoutDTO(expectedMapsIdGrandchildEntityWithoutDTO)
        );
    }

    protected void assertPersistedMapsIdGrandchildEntityWithoutDTOToMatchUpdatableProperties(
        MapsIdGrandchildEntityWithoutDTO expectedMapsIdGrandchildEntityWithoutDTO
    ) {
        assertMapsIdGrandchildEntityWithoutDTOAllUpdatablePropertiesEquals(
            expectedMapsIdGrandchildEntityWithoutDTO,
            getPersistedMapsIdGrandchildEntityWithoutDTO(expectedMapsIdGrandchildEntityWithoutDTO)
        );
    }
}
