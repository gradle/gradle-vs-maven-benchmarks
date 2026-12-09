package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithPaginationAndDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithPaginationAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithPaginationAndDTOMapper;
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
 * Integration tests for the {@link EntityWithPaginationAndDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithPaginationAndDTOResourceIT {

    private static final String DEFAULT_LEA = "AAAAAAAAAA";
    private static final String UPDATED_LEA = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-pagination-and-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithPaginationAndDTORepository entityWithPaginationAndDTORepository;

    @Autowired
    private EntityWithPaginationAndDTOMapper entityWithPaginationAndDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithPaginationAndDTOMockMvc;

    private EntityWithPaginationAndDTO entityWithPaginationAndDTO;

    private EntityWithPaginationAndDTO insertedEntityWithPaginationAndDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithPaginationAndDTO createEntity() {
        return new EntityWithPaginationAndDTO().lea(DEFAULT_LEA);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithPaginationAndDTO createUpdatedEntity() {
        return new EntityWithPaginationAndDTO().lea(UPDATED_LEA);
    }

    @BeforeEach
    void initTest() {
        entityWithPaginationAndDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithPaginationAndDTO != null) {
            entityWithPaginationAndDTORepository.delete(insertedEntityWithPaginationAndDTO);
            insertedEntityWithPaginationAndDTO = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);
        var returnedEntityWithPaginationAndDTODTO = om.readValue(
            restEntityWithPaginationAndDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithPaginationAndDTODTO.class
        );

        // Validate the EntityWithPaginationAndDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEntityWithPaginationAndDTO = entityWithPaginationAndDTOMapper.toEntity(returnedEntityWithPaginationAndDTODTO);
        assertEntityWithPaginationAndDTOUpdatableFieldsEquals(
            returnedEntityWithPaginationAndDTO,
            getPersistedEntityWithPaginationAndDTO(returnedEntityWithPaginationAndDTO)
        );

        insertedEntityWithPaginationAndDTO = returnedEntityWithPaginationAndDTO;
    }

    @Test
    @Transactional
    void createEntityWithPaginationAndDTOWithExistingId() throws Exception {
        // Create the EntityWithPaginationAndDTO with an existing ID
        entityWithPaginationAndDTO.setId(1L);
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithPaginationAndDTOS() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        // Get all the entityWithPaginationAndDTOList
        restEntityWithPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithPaginationAndDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].lea").value(hasItem(DEFAULT_LEA)));
    }

    @Test
    @Transactional
    void getEntityWithPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        // Get the entityWithPaginationAndDTO
        restEntityWithPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithPaginationAndDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithPaginationAndDTO.getId().intValue()))
            .andExpect(jsonPath("$.lea").value(DEFAULT_LEA));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithPaginationAndDTO() throws Exception {
        // Get the entityWithPaginationAndDTO
        restEntityWithPaginationAndDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithPaginationAndDTO
        EntityWithPaginationAndDTO updatedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository
            .findById(entityWithPaginationAndDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithPaginationAndDTO are not directly saved in db
        em.detach(updatedEntityWithPaginationAndDTO);
        updatedEntityWithPaginationAndDTO.lea(UPDATED_LEA);
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(
            updatedEntityWithPaginationAndDTO
        );

        restEntityWithPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithPaginationAndDTOToMatchAllProperties(updatedEntityWithPaginationAndDTO);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithPaginationAndDTO using partial update
        EntityWithPaginationAndDTO partialUpdatedEntityWithPaginationAndDTO = new EntityWithPaginationAndDTO();
        partialUpdatedEntityWithPaginationAndDTO.setId(entityWithPaginationAndDTO.getId());

        restEntityWithPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithPaginationAndDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithPaginationAndDTO, entityWithPaginationAndDTO),
            getPersistedEntityWithPaginationAndDTO(entityWithPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithPaginationAndDTO using partial update
        EntityWithPaginationAndDTO partialUpdatedEntityWithPaginationAndDTO = new EntityWithPaginationAndDTO();
        partialUpdatedEntityWithPaginationAndDTO.setId(entityWithPaginationAndDTO.getId());

        partialUpdatedEntityWithPaginationAndDTO.lea(UPDATED_LEA);

        restEntityWithPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithPaginationAndDTOUpdatableFieldsEquals(
            partialUpdatedEntityWithPaginationAndDTO,
            getPersistedEntityWithPaginationAndDTO(partialUpdatedEntityWithPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithPaginationAndDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithPaginationAndDTO
        EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithPaginationAndDTO = entityWithPaginationAndDTORepository.saveAndFlush(entityWithPaginationAndDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithPaginationAndDTO
        restEntityWithPaginationAndDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithPaginationAndDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithPaginationAndDTORepository.count();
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

    protected EntityWithPaginationAndDTO getPersistedEntityWithPaginationAndDTO(EntityWithPaginationAndDTO entityWithPaginationAndDTO) {
        return entityWithPaginationAndDTORepository.findById(entityWithPaginationAndDTO.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithPaginationAndDTOToMatchAllProperties(
        EntityWithPaginationAndDTO expectedEntityWithPaginationAndDTO
    ) {
        assertEntityWithPaginationAndDTOAllPropertiesEquals(
            expectedEntityWithPaginationAndDTO,
            getPersistedEntityWithPaginationAndDTO(expectedEntityWithPaginationAndDTO)
        );
    }

    protected void assertPersistedEntityWithPaginationAndDTOToMatchUpdatableProperties(
        EntityWithPaginationAndDTO expectedEntityWithPaginationAndDTO
    ) {
        assertEntityWithPaginationAndDTOAllUpdatablePropertiesEquals(
            expectedEntityWithPaginationAndDTO,
            getPersistedEntityWithPaginationAndDTO(expectedEntityWithPaginationAndDTO)
        );
    }
}
