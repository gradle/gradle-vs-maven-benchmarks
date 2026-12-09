package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithDTO;
import com.mycompany.myapp.repository.EntityWithDTORepository;
import com.mycompany.myapp.service.dto.EntityWithDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithDTOMapper;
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
 * Integration tests for the {@link EntityWithDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithDTOResourceIT {

    private static final String DEFAULT_EMMA = "AAAAAAAAAA";
    private static final String UPDATED_EMMA = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithDTORepository entityWithDTORepository;

    @Autowired
    private EntityWithDTOMapper entityWithDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithDTOMockMvc;

    private EntityWithDTO entityWithDTO;

    private EntityWithDTO insertedEntityWithDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithDTO createEntity() {
        return new EntityWithDTO().emma(DEFAULT_EMMA);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithDTO createUpdatedEntity() {
        return new EntityWithDTO().emma(UPDATED_EMMA);
    }

    @BeforeEach
    void initTest() {
        entityWithDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithDTO != null) {
            entityWithDTORepository.delete(insertedEntityWithDTO);
            insertedEntityWithDTO = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);
        var returnedEntityWithDTODTO = om.readValue(
            restEntityWithDTOMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithDTODTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithDTODTO.class
        );

        // Validate the EntityWithDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEntityWithDTO = entityWithDTOMapper.toEntity(returnedEntityWithDTODTO);
        assertEntityWithDTOUpdatableFieldsEquals(returnedEntityWithDTO, getPersistedEntityWithDTO(returnedEntityWithDTO));

        insertedEntityWithDTO = returnedEntityWithDTO;
    }

    @Test
    @Transactional
    void createEntityWithDTOWithExistingId() throws Exception {
        // Create the EntityWithDTO with an existing ID
        entityWithDTO.setId(1L);
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithDTOMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithDTODTO)))
            .andExpect(status().isBadRequest());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithDTOS() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        // Get all the entityWithDTOList
        restEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].emma").value(hasItem(DEFAULT_EMMA)));
    }

    @Test
    @Transactional
    void getEntityWithDTO() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        // Get the entityWithDTO
        restEntityWithDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithDTO.getId().intValue()))
            .andExpect(jsonPath("$.emma").value(DEFAULT_EMMA));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithDTO() throws Exception {
        // Get the entityWithDTO
        restEntityWithDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithDTO() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithDTO
        EntityWithDTO updatedEntityWithDTO = entityWithDTORepository.findById(entityWithDTO.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithDTO are not directly saved in db
        em.detach(updatedEntityWithDTO);
        updatedEntityWithDTO.emma(UPDATED_EMMA);
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(updatedEntityWithDTO);

        restEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithDTOToMatchAllProperties(updatedEntityWithDTO);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithDTODTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithDTO using partial update
        EntityWithDTO partialUpdatedEntityWithDTO = new EntityWithDTO();
        partialUpdatedEntityWithDTO.setId(entityWithDTO.getId());

        restEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithDTO, entityWithDTO),
            getPersistedEntityWithDTO(entityWithDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithDTO using partial update
        EntityWithDTO partialUpdatedEntityWithDTO = new EntityWithDTO();
        partialUpdatedEntityWithDTO.setId(entityWithDTO.getId());

        partialUpdatedEntityWithDTO.emma(UPDATED_EMMA);

        restEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithDTOUpdatableFieldsEquals(partialUpdatedEntityWithDTO, getPersistedEntityWithDTO(partialUpdatedEntityWithDTO));
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithDTO
        EntityWithDTODTO entityWithDTODTO = entityWithDTOMapper.toDto(entityWithDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithDTOMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(entityWithDTODTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithDTO() throws Exception {
        // Initialize the database
        insertedEntityWithDTO = entityWithDTORepository.saveAndFlush(entityWithDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithDTO
        restEntityWithDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithDTORepository.count();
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

    protected EntityWithDTO getPersistedEntityWithDTO(EntityWithDTO entityWithDTO) {
        return entityWithDTORepository.findById(entityWithDTO.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithDTOToMatchAllProperties(EntityWithDTO expectedEntityWithDTO) {
        assertEntityWithDTOAllPropertiesEquals(expectedEntityWithDTO, getPersistedEntityWithDTO(expectedEntityWithDTO));
    }

    protected void assertPersistedEntityWithDTOToMatchUpdatableProperties(EntityWithDTO expectedEntityWithDTO) {
        assertEntityWithDTOAllUpdatablePropertiesEquals(expectedEntityWithDTO, getPersistedEntityWithDTO(expectedEntityWithDTO));
    }
}
