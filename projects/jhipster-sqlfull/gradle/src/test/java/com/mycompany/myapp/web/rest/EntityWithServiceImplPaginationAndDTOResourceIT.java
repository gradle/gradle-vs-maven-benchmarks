package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceImplPaginationAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithServiceImplPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceImplPaginationAndDTOMapper;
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
 * Integration tests for the {@link EntityWithServiceImplPaginationAndDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithServiceImplPaginationAndDTOResourceIT {

    private static final String DEFAULT_THEO = "AAAAAAAAAA";
    private static final String UPDATED_THEO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-service-impl-pagination-and-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithServiceImplPaginationAndDTORepository entityWithServiceImplPaginationAndDTORepository;

    @Autowired
    private EntityWithServiceImplPaginationAndDTOMapper entityWithServiceImplPaginationAndDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithServiceImplPaginationAndDTOMockMvc;

    private EntityWithServiceImplPaginationAndDTO entityWithServiceImplPaginationAndDTO;

    private EntityWithServiceImplPaginationAndDTO insertedEntityWithServiceImplPaginationAndDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplPaginationAndDTO createEntity() {
        return new EntityWithServiceImplPaginationAndDTO().theo(DEFAULT_THEO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplPaginationAndDTO createUpdatedEntity() {
        return new EntityWithServiceImplPaginationAndDTO().theo(UPDATED_THEO);
    }

    @BeforeEach
    void initTest() {
        entityWithServiceImplPaginationAndDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithServiceImplPaginationAndDTO != null) {
            entityWithServiceImplPaginationAndDTORepository.delete(insertedEntityWithServiceImplPaginationAndDTO);
            insertedEntityWithServiceImplPaginationAndDTO = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);
        var returnedEntityWithServiceImplPaginationAndDTODTO = om.readValue(
            restEntityWithServiceImplPaginationAndDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithServiceImplPaginationAndDTODTO.class
        );

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTOMapper.toEntity(
            returnedEntityWithServiceImplPaginationAndDTODTO
        );
        assertEntityWithServiceImplPaginationAndDTOUpdatableFieldsEquals(
            returnedEntityWithServiceImplPaginationAndDTO,
            getPersistedEntityWithServiceImplPaginationAndDTO(returnedEntityWithServiceImplPaginationAndDTO)
        );

        insertedEntityWithServiceImplPaginationAndDTO = returnedEntityWithServiceImplPaginationAndDTO;
    }

    @Test
    @Transactional
    void createEntityWithServiceImplPaginationAndDTOWithExistingId() throws Exception {
        // Create the EntityWithServiceImplPaginationAndDTO with an existing ID
        entityWithServiceImplPaginationAndDTO.setId(1L);
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithServiceImplPaginationAndDTOS() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        // Get all the entityWithServiceImplPaginationAndDTOList
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithServiceImplPaginationAndDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].theo").value(hasItem(DEFAULT_THEO)));
    }

    @Test
    @Transactional
    void getEntityWithServiceImplPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        // Get the entityWithServiceImplPaginationAndDTO
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithServiceImplPaginationAndDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithServiceImplPaginationAndDTO.getId().intValue()))
            .andExpect(jsonPath("$.theo").value(DEFAULT_THEO));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithServiceImplPaginationAndDTO() throws Exception {
        // Get the entityWithServiceImplPaginationAndDTO
        restEntityWithServiceImplPaginationAndDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithServiceImplPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTO updatedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository
            .findById(entityWithServiceImplPaginationAndDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithServiceImplPaginationAndDTO are not directly saved in db
        em.detach(updatedEntityWithServiceImplPaginationAndDTO);
        updatedEntityWithServiceImplPaginationAndDTO.theo(UPDATED_THEO);
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(updatedEntityWithServiceImplPaginationAndDTO);

        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceImplPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithServiceImplPaginationAndDTOToMatchAllProperties(updatedEntityWithServiceImplPaginationAndDTO);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceImplPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithServiceImplPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplPaginationAndDTO using partial update
        EntityWithServiceImplPaginationAndDTO partialUpdatedEntityWithServiceImplPaginationAndDTO =
            new EntityWithServiceImplPaginationAndDTO();
        partialUpdatedEntityWithServiceImplPaginationAndDTO.setId(entityWithServiceImplPaginationAndDTO.getId());

        partialUpdatedEntityWithServiceImplPaginationAndDTO.theo(UPDATED_THEO);

        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplPaginationAndDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithServiceImplPaginationAndDTO, entityWithServiceImplPaginationAndDTO),
            getPersistedEntityWithServiceImplPaginationAndDTO(entityWithServiceImplPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithServiceImplPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplPaginationAndDTO using partial update
        EntityWithServiceImplPaginationAndDTO partialUpdatedEntityWithServiceImplPaginationAndDTO =
            new EntityWithServiceImplPaginationAndDTO();
        partialUpdatedEntityWithServiceImplPaginationAndDTO.setId(entityWithServiceImplPaginationAndDTO.getId());

        partialUpdatedEntityWithServiceImplPaginationAndDTO.theo(UPDATED_THEO);

        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplPaginationAndDTOUpdatableFieldsEquals(
            partialUpdatedEntityWithServiceImplPaginationAndDTO,
            getPersistedEntityWithServiceImplPaginationAndDTO(partialUpdatedEntityWithServiceImplPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithServiceImplPaginationAndDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithServiceImplPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplPaginationAndDTO
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithServiceImplPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.saveAndFlush(
            entityWithServiceImplPaginationAndDTO
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithServiceImplPaginationAndDTO
        restEntityWithServiceImplPaginationAndDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithServiceImplPaginationAndDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithServiceImplPaginationAndDTORepository.count();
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

    protected EntityWithServiceImplPaginationAndDTO getPersistedEntityWithServiceImplPaginationAndDTO(
        EntityWithServiceImplPaginationAndDTO entityWithServiceImplPaginationAndDTO
    ) {
        return entityWithServiceImplPaginationAndDTORepository.findById(entityWithServiceImplPaginationAndDTO.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithServiceImplPaginationAndDTOToMatchAllProperties(
        EntityWithServiceImplPaginationAndDTO expectedEntityWithServiceImplPaginationAndDTO
    ) {
        assertEntityWithServiceImplPaginationAndDTOAllPropertiesEquals(
            expectedEntityWithServiceImplPaginationAndDTO,
            getPersistedEntityWithServiceImplPaginationAndDTO(expectedEntityWithServiceImplPaginationAndDTO)
        );
    }

    protected void assertPersistedEntityWithServiceImplPaginationAndDTOToMatchUpdatableProperties(
        EntityWithServiceImplPaginationAndDTO expectedEntityWithServiceImplPaginationAndDTO
    ) {
        assertEntityWithServiceImplPaginationAndDTOAllUpdatablePropertiesEquals(
            expectedEntityWithServiceImplPaginationAndDTO,
            getPersistedEntityWithServiceImplPaginationAndDTO(expectedEntityWithServiceImplPaginationAndDTO)
        );
    }
}
