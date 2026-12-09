package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MapsIdUserProfileWithDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MapsIdUserProfileWithDTO;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.MapsIdUserProfileWithDTORepository;
import com.mycompany.myapp.repository.UserRepository;
import com.mycompany.myapp.service.MapsIdUserProfileWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdUserProfileWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdUserProfileWithDTOMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link MapsIdUserProfileWithDTOResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MapsIdUserProfileWithDTOResourceIT {

    private static final Instant DEFAULT_DATE_OF_BIRTH = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_OF_BIRTH = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/maps-id-user-profile-with-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepositoryMock;

    @Autowired
    private MapsIdUserProfileWithDTOMapper mapsIdUserProfileWithDTOMapper;

    @Mock
    private MapsIdUserProfileWithDTOService mapsIdUserProfileWithDTOServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMapsIdUserProfileWithDTOMockMvc;

    private MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO;

    private MapsIdUserProfileWithDTO insertedMapsIdUserProfileWithDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdUserProfileWithDTO createEntity(EntityManager em) {
        MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO = new MapsIdUserProfileWithDTO().dateOfBirth(DEFAULT_DATE_OF_BIRTH);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        mapsIdUserProfileWithDTO.setUser(user);
        return mapsIdUserProfileWithDTO;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MapsIdUserProfileWithDTO createUpdatedEntity(EntityManager em) {
        MapsIdUserProfileWithDTO updatedMapsIdUserProfileWithDTO = new MapsIdUserProfileWithDTO().dateOfBirth(UPDATED_DATE_OF_BIRTH);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedMapsIdUserProfileWithDTO.setUser(user);
        return updatedMapsIdUserProfileWithDTO;
    }

    @BeforeEach
    void initTest() {
        mapsIdUserProfileWithDTO = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMapsIdUserProfileWithDTO != null) {
            mapsIdUserProfileWithDTORepository.delete(insertedMapsIdUserProfileWithDTO);
            insertedMapsIdUserProfileWithDTO = null;
        }
    }

    @Test
    @Transactional
    void createMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);
        var returnedMapsIdUserProfileWithDTODTO = om.readValue(
            restMapsIdUserProfileWithDTOMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MapsIdUserProfileWithDTODTO.class
        );

        // Validate the MapsIdUserProfileWithDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTOMapper.toEntity(returnedMapsIdUserProfileWithDTODTO);
        assertMapsIdUserProfileWithDTOUpdatableFieldsEquals(
            returnedMapsIdUserProfileWithDTO,
            getPersistedMapsIdUserProfileWithDTO(returnedMapsIdUserProfileWithDTO)
        );

        assertMapsIdUserProfileWithDTOMapsIdRelationshipPersistedValue(mapsIdUserProfileWithDTO, returnedMapsIdUserProfileWithDTO);

        insertedMapsIdUserProfileWithDTO = returnedMapsIdUserProfileWithDTO;
    }

    @Test
    @Transactional
    void createMapsIdUserProfileWithDTOWithExistingId() throws Exception {
        // Create the MapsIdUserProfileWithDTO with an existing ID
        mapsIdUserProfileWithDTO.setId(1L);
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void updateMapsIdUserProfileWithDTOMapsIdAssociationWithNewId() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Add a new parent entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();

        // Load the mapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTO updatedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository
            .findById(mapsIdUserProfileWithDTO.getId())
            .orElseThrow();
        assertThat(updatedMapsIdUserProfileWithDTO).isNotNull();
        // Disconnect from session so that the updates on updatedMapsIdUserProfileWithDTO are not directly saved in db
        em.detach(updatedMapsIdUserProfileWithDTO);

        // Update the User with new association value
        updatedMapsIdUserProfileWithDTO.setUser(user);
        MapsIdUserProfileWithDTODTO updatedMapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(
            updatedMapsIdUserProfileWithDTO
        );
        assertThat(updatedMapsIdUserProfileWithDTODTO).isNotNull();

        // Update the entity
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMapsIdUserProfileWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);

        /**
         * Validate the id for MapsId, the ids must be same
         * Uncomment the following line for assertion. However, please note that there is a known issue and uncommenting will fail the test.
         * Please look at https://github.com/jhipster/generator-jhipster/issues/9100. You can modify this test as necessary.
         * assertThat(testMapsIdUserProfileWithDTO.getId()).isEqualTo(testMapsIdUserProfileWithDTO.getUser().getId());
         */
    }

    @Test
    @Transactional
    void getAllMapsIdUserProfileWithDTOS() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        // Get all the mapsIdUserProfileWithDTOList
        restMapsIdUserProfileWithDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mapsIdUserProfileWithDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].dateOfBirth").value(hasItem(DEFAULT_DATE_OF_BIRTH.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMapsIdUserProfileWithDTOSWithEagerRelationshipsIsEnabled() throws Exception {
        when(mapsIdUserProfileWithDTOServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMapsIdUserProfileWithDTOMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(mapsIdUserProfileWithDTOServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMapsIdUserProfileWithDTOSWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(mapsIdUserProfileWithDTOServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMapsIdUserProfileWithDTOMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(mapsIdUserProfileWithDTORepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMapsIdUserProfileWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        // Get the mapsIdUserProfileWithDTO
        restMapsIdUserProfileWithDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, mapsIdUserProfileWithDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mapsIdUserProfileWithDTO.getId().intValue()))
            .andExpect(jsonPath("$.dateOfBirth").value(DEFAULT_DATE_OF_BIRTH.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMapsIdUserProfileWithDTO() throws Exception {
        // Get the mapsIdUserProfileWithDTO
        restMapsIdUserProfileWithDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMapsIdUserProfileWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTO updatedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository
            .findById(mapsIdUserProfileWithDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMapsIdUserProfileWithDTO are not directly saved in db
        em.detach(updatedMapsIdUserProfileWithDTO);
        updatedMapsIdUserProfileWithDTO.dateOfBirth(UPDATED_DATE_OF_BIRTH);
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(updatedMapsIdUserProfileWithDTO);

        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdUserProfileWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMapsIdUserProfileWithDTOToMatchAllProperties(updatedMapsIdUserProfileWithDTO);
    }

    @Test
    @Transactional
    void putNonExistingMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mapsIdUserProfileWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMapsIdUserProfileWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdUserProfileWithDTO using partial update
        MapsIdUserProfileWithDTO partialUpdatedMapsIdUserProfileWithDTO = new MapsIdUserProfileWithDTO();
        partialUpdatedMapsIdUserProfileWithDTO.setId(mapsIdUserProfileWithDTO.getId());

        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdUserProfileWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdUserProfileWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdUserProfileWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdUserProfileWithDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMapsIdUserProfileWithDTO, mapsIdUserProfileWithDTO),
            getPersistedMapsIdUserProfileWithDTO(mapsIdUserProfileWithDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateMapsIdUserProfileWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mapsIdUserProfileWithDTO using partial update
        MapsIdUserProfileWithDTO partialUpdatedMapsIdUserProfileWithDTO = new MapsIdUserProfileWithDTO();
        partialUpdatedMapsIdUserProfileWithDTO.setId(mapsIdUserProfileWithDTO.getId());

        partialUpdatedMapsIdUserProfileWithDTO.dateOfBirth(UPDATED_DATE_OF_BIRTH);

        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMapsIdUserProfileWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMapsIdUserProfileWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the MapsIdUserProfileWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMapsIdUserProfileWithDTOUpdatableFieldsEquals(
            partialUpdatedMapsIdUserProfileWithDTO,
            getPersistedMapsIdUserProfileWithDTO(partialUpdatedMapsIdUserProfileWithDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mapsIdUserProfileWithDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMapsIdUserProfileWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mapsIdUserProfileWithDTO.setId(longCount.incrementAndGet());

        // Create the MapsIdUserProfileWithDTO
        MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMapsIdUserProfileWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mapsIdUserProfileWithDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MapsIdUserProfileWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMapsIdUserProfileWithDTO() throws Exception {
        // Initialize the database
        insertedMapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.saveAndFlush(mapsIdUserProfileWithDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mapsIdUserProfileWithDTO
        restMapsIdUserProfileWithDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, mapsIdUserProfileWithDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mapsIdUserProfileWithDTORepository.count();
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

    protected MapsIdUserProfileWithDTO getPersistedMapsIdUserProfileWithDTO(MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO) {
        return mapsIdUserProfileWithDTORepository.findById(mapsIdUserProfileWithDTO.getId()).orElseThrow();
    }

    protected void assertPersistedMapsIdUserProfileWithDTOToMatchAllProperties(MapsIdUserProfileWithDTO expectedMapsIdUserProfileWithDTO) {
        assertMapsIdUserProfileWithDTOAllPropertiesEquals(
            expectedMapsIdUserProfileWithDTO,
            getPersistedMapsIdUserProfileWithDTO(expectedMapsIdUserProfileWithDTO)
        );
    }

    protected void assertPersistedMapsIdUserProfileWithDTOToMatchUpdatableProperties(
        MapsIdUserProfileWithDTO expectedMapsIdUserProfileWithDTO
    ) {
        assertMapsIdUserProfileWithDTOAllUpdatablePropertiesEquals(
            expectedMapsIdUserProfileWithDTO,
            getPersistedMapsIdUserProfileWithDTO(expectedMapsIdUserProfileWithDTO)
        );
    }
}
