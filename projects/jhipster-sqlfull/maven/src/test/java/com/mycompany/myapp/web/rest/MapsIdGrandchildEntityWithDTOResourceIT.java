package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdGrandchildEntityWithDTORepository;
import com.mycompany.myapp.service.dto.MapsIdGrandchildEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdGrandchildEntityWithDTOMapper;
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
 * Integration tests for the {@link MapsIdGrandchildEntityWithDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MapsIdGrandchildEntityWithDTOResourceIT {

    private static final Instant DEFAULT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/maps-id-grandchild-entity-with-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdGrandchildEntityWithDTORepository mapsIdGrandchildEntityWithDTORepository;

    @Autowired
    private MapsIdGrandchildEntityWithDTOMapper mapsIdGrandchildEntityWithDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdGrandchildEntityWithDTOMockMvc;

    private MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO;

    private MapsIdGrandchildEntityWithDTO insertedMapsIdGrandchildEntityWithDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdGrandchildEntityWithDTO createEntity(EntityManager em) {
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO = new MapsIdGrandchildEntityWithDTO().date(DEFAULT_DATE);
        // Add required entity
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO;
        if (TestUtil.findAll(em, MapsIdChildEntityWithDTO.class).isEmpty()) {
            mapsIdChildEntityWithDTO = MapsIdChildEntityWithDTOResourceIT.createEntity(em);
            em.persist(mapsIdChildEntityWithDTO);
            em.flush();
        } else {
            mapsIdChildEntityWithDTO = TestUtil.findAll(em, MapsIdChildEntityWithDTO.class).getFirst();
        }
        mapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTO);
        return mapsIdGrandchildEntityWithDTO;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdGrandchildEntityWithDTO createUpdatedEntity(EntityManager em) {
        MapsIdGrandchildEntityWithDTO updatedMapsIdGrandchildEntityWithDTO = new MapsIdGrandchildEntityWithDTO().date(UPDATED_DATE);
        // Add required entity
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO;
        mapsIdChildEntityWithDTO = MapsIdChildEntityWithDTOResourceIT.createUpdatedEntity(em);
        em.persist(mapsIdChildEntityWithDTO);
        em.flush();
        updatedMapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTO);
        return updatedMapsIdGrandchildEntityWithDTO;
    }

    @BeforeEach
    void initTest() {
        mapsIdGrandchildEntityWithDTO = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdGrandchildEntityWithDTO != null) {
            mapsIdGrandchildEntityWithDTORepository.delete(insertedMapsIdGrandchildEntityWithDTO);
            insertedMapsIdGrandchildEntityWithDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );
        var returnedMapsIdGrandchildEntityWithDTODTO = om.readValue(
            restMapsIdGrandchildEntityWithDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdGrandchildEntityWithDTODTO.class
        );

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTOMapper.toEntity(returnedMapsIdGrandchildEntityWithDTODTO);
        assertMapsIdGrandchildEntityWithDTOUpdatableFieldsEquals(
            returnedMapsIdGrandchildEntityWithDTO,
            getPersistedMapsIdGrandchildEntityWithDTO(returnedMapsIdGrandchildEntityWithDTO)
        );

        assertMapsIdGrandchildEntityWithDTOMapsIdRelationshipPersistedValue(
            mapsIdGrandchildEntityWithDTO,
            returnedMapsIdGrandchildEntityWithDTO
        );

        insertedMapsIdGrandchildEntityWithDTO = returnedMapsIdGrandchildEntityWithDTO;
    }

    @Test
    @Transactional
    void createMapsIdGrandchildEntityWithDTOWithExistingId() throws Exception {
        // Create the MapsIdGrandchildEntityWithDTO with an existing ID
        mapsIdGrandchildEntityWithDTO.setId(1L);
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void updateMapsIdGrandchildEntityWithDTOMapsIdAssociationWithNewId() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Add a new parent entity
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = MapsIdChildEntityWithDTOResourceIT.createUpdatedEntity(em);
        em.persist(mapsIdChildEntityWithDTO);
        em.flush();

        // Load the mapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTO updatedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository
            .findById(mapsIdGrandchildEntityWithDTO.getId())
            .orElseThrow();
        assertThat(updatedMapsIdGrandchildEntityWithDTO).isNotNull();
        // Disconnect from session so that the updates on updatedMapsIdGrandchildEntityWithDTO are not directly saved in db
        em.detach(updatedMapsIdGrandchildEntityWithDTO);

        // Update the MapsIdChildEntityWithDTO with new association value
        updatedMapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTO);
        MapsIdGrandchildEntityWithDTODTO updatedMapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            updatedMapsIdGrandchildEntityWithDTO
        );
        assertThat(updatedMapsIdGrandchildEntityWithDTODTO).isNotNull();

        // Update the entity
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdGrandchildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);

        /**
         * Validate the id for MapsId, the ids must be same
         * Uncomment the following line for assertion. However, please note that there is a known issue and uncommenting will fail the test.
         * Please look at https://github.com/jhipster/generator-jhipster/issues/9100. You can modify this test as necessary.
         * assertThat(testMapsIdGrandchildEntityWithDTO.getId()).isEqualTo(testMapsIdGrandchildEntityWithDTO.getMapsIdChildEntityWithDTO().getId());
         */
    }

    @Test
    @Transactional
    void getAllMapsIdGrandchildEntityWithDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        // Get all the mapsIdGrandchildEntityWithDTOList
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdGrandchildEntityWithDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
    }

    @Test
    @Transactional
    void getMapsIdGrandchildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        // Get the mapsIdGrandchildEntityWithDTO
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdGrandchildEntityWithDTO.getId().intValue()))
            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdGrandchildEntityWithDTO() throws Exception {
        // Get the mapsIdGrandchildEntityWithDTO
        restMapsIdGrandchildEntityWithDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdGrandchildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTO updatedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository
            .findById(mapsIdGrandchildEntityWithDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdGrandchildEntityWithDTO are not directly saved in db
        em.detach(updatedMapsIdGrandchildEntityWithDTO);
        updatedMapsIdGrandchildEntityWithDTO.date(UPDATED_DATE);
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            updatedMapsIdGrandchildEntityWithDTO
        );

        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdGrandchildEntityWithDTOToMatchAllProperties(updatedMapsIdGrandchildEntityWithDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdGrandchildEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithDTO using partial update
        MapsIdGrandchildEntityWithDTO partialUpdatedMapsIdGrandchildEntityWithDTO = new MapsIdGrandchildEntityWithDTO();
        partialUpdatedMapsIdGrandchildEntityWithDTO.setId(mapsIdGrandchildEntityWithDTO.getId());

        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdGrandchildEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdGrandchildEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdGrandchildEntityWithDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdGrandchildEntityWithDTO, mapsIdGrandchildEntityWithDTO),
            getPersistedMapsIdGrandchildEntityWithDTO(mapsIdGrandchildEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdGrandchildEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdGrandchildEntityWithDTO using partial update
        MapsIdGrandchildEntityWithDTO partialUpdatedMapsIdGrandchildEntityWithDTO = new MapsIdGrandchildEntityWithDTO();
        partialUpdatedMapsIdGrandchildEntityWithDTO.setId(mapsIdGrandchildEntityWithDTO.getId());

        partialUpdatedMapsIdGrandchildEntityWithDTO.date(UPDATED_DATE);

        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdGrandchildEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdGrandchildEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdGrandchildEntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdGrandchildEntityWithDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdGrandchildEntityWithDTO,
            getPersistedMapsIdGrandchildEntityWithDTO(partialUpdatedMapsIdGrandchildEntityWithDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdGrandchildEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdGrandchildEntityWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdGrandchildEntityWithDTO
        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOMapper.toDto(
            mapsIdGrandchildEntityWithDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdGrandchildEntityWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdGrandchildEntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdGrandchildEntityWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.saveAndFlush(mapsIdGrandchildEntityWithDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdGrandchildEntityWithDTO
        restMapsIdGrandchildEntityWithDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdGrandchildEntityWithDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdGrandchildEntityWithDTORepository.count();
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

    protected MapsIdGrandchildEntityWithDTO getPersistedMapsIdGrandchildEntityWithDTO(
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO
    ) {
        return mapsIdGrandchildEntityWithDTORepository.findById(mapsIdGrandchildEntityWithDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdGrandchildEntityWithDTOToMatchAllProperties(
        MapsIdGrandchildEntityWithDTO expectedMapsIdGrandchildEntityWithDTO
    ) {
        assertMapsIdGrandchildEntityWithDTOAllPropertiesEquals(
            expectedMapsIdGrandchildEntityWithDTO,
            getPersistedMapsIdGrandchildEntityWithDTO(expectedMapsIdGrandchildEntityWithDTO)
        );
    }

    protected void assertPersistedMapsIdGrandchildEntityWithDTOToMatchUpdatableProperties(
        MapsIdGrandchildEntityWithDTO expectedMapsIdGrandchildEntityWithDTO
    ) {
        assertMapsIdGrandchildEntityWithDTOAllUpdatablePropertiesEquals(
            expectedMapsIdGrandchildEntityWithDTO,
            getPersistedMapsIdGrandchildEntityWithDTO(expectedMapsIdGrandchildEntityWithDTO)
        );
    }
}
