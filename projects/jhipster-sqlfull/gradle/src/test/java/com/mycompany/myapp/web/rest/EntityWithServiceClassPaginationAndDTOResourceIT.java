package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceClassPaginationAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithServiceClassPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceClassPaginationAndDTOMapper;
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
 * Integration tests for the {@link EntityWithServiceClassPaginationAndDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithServiceClassPaginationAndDTOResourceIT {

    private static final String DEFAULT_LENA = "AAAAAAAAAA";
    private static final String UPDATED_LENA = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-service-class-pagination-and-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithServiceClassPaginationAndDTORepository entityWithServiceClassPaginationAndDTORepository;

    @Autowired
    private EntityWithServiceClassPaginationAndDTOMapper entityWithServiceClassPaginationAndDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithServiceClassPaginationAndDTOMockMvc;

    private EntityWithServiceClassPaginationAndDTO entityWithServiceClassPaginationAndDTO;

    private EntityWithServiceClassPaginationAndDTO insertedEntityWithServiceClassPaginationAndDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceClassPaginationAndDTO createEntity() {
        return new EntityWithServiceClassPaginationAndDTO().lena(DEFAULT_LENA);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceClassPaginationAndDTO createUpdatedEntity() {
        return new EntityWithServiceClassPaginationAndDTO().lena(UPDATED_LENA);
    }

    @BeforeEach
    void initTest() {
        entityWithServiceClassPaginationAndDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithServiceClassPaginationAndDTO != null) {
            entityWithServiceClassPaginationAndDTORepository.delete(insertedEntityWithServiceClassPaginationAndDTO);
            insertedEntityWithServiceClassPaginationAndDTO = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);
        var returnedEntityWithServiceClassPaginationAndDTODTO = om.readValue(
            restEntityWithServiceClassPaginationAndDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithServiceClassPaginationAndDTODTO.class
        );

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTOMapper.toEntity(
            returnedEntityWithServiceClassPaginationAndDTODTO
        );
        assertEntityWithServiceClassPaginationAndDTOUpdatableFieldsEquals(
            returnedEntityWithServiceClassPaginationAndDTO,
            getPersistedEntityWithServiceClassPaginationAndDTO(returnedEntityWithServiceClassPaginationAndDTO)
        );

        insertedEntityWithServiceClassPaginationAndDTO = returnedEntityWithServiceClassPaginationAndDTO;
    }

    @Test
    @Transactional
    void createEntityWithServiceClassPaginationAndDTOWithExistingId() throws Exception {
        // Create the EntityWithServiceClassPaginationAndDTO with an existing ID
        entityWithServiceClassPaginationAndDTO.setId(1L);
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithServiceClassPaginationAndDTOS() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        // Get all the entityWithServiceClassPaginationAndDTOList
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithServiceClassPaginationAndDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].lena").value(hasItem(DEFAULT_LENA)));
    }

    @Test
    @Transactional
    void getEntityWithServiceClassPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        // Get the entityWithServiceClassPaginationAndDTO
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithServiceClassPaginationAndDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithServiceClassPaginationAndDTO.getId().intValue()))
            .andExpect(jsonPath("$.lena").value(DEFAULT_LENA));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithServiceClassPaginationAndDTO() throws Exception {
        // Get the entityWithServiceClassPaginationAndDTO
        restEntityWithServiceClassPaginationAndDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithServiceClassPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTO updatedEntityWithServiceClassPaginationAndDTO =
            entityWithServiceClassPaginationAndDTORepository.findById(entityWithServiceClassPaginationAndDTO.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithServiceClassPaginationAndDTO are not directly saved in db
        em.detach(updatedEntityWithServiceClassPaginationAndDTO);
        updatedEntityWithServiceClassPaginationAndDTO.lena(UPDATED_LENA);
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(updatedEntityWithServiceClassPaginationAndDTO);

        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceClassPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithServiceClassPaginationAndDTOToMatchAllProperties(updatedEntityWithServiceClassPaginationAndDTO);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceClassPaginationAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithServiceClassPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassPaginationAndDTO using partial update
        EntityWithServiceClassPaginationAndDTO partialUpdatedEntityWithServiceClassPaginationAndDTO =
            new EntityWithServiceClassPaginationAndDTO();
        partialUpdatedEntityWithServiceClassPaginationAndDTO.setId(entityWithServiceClassPaginationAndDTO.getId());

        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceClassPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceClassPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceClassPaginationAndDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithServiceClassPaginationAndDTO, entityWithServiceClassPaginationAndDTO),
            getPersistedEntityWithServiceClassPaginationAndDTO(entityWithServiceClassPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithServiceClassPaginationAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassPaginationAndDTO using partial update
        EntityWithServiceClassPaginationAndDTO partialUpdatedEntityWithServiceClassPaginationAndDTO =
            new EntityWithServiceClassPaginationAndDTO();
        partialUpdatedEntityWithServiceClassPaginationAndDTO.setId(entityWithServiceClassPaginationAndDTO.getId());

        partialUpdatedEntityWithServiceClassPaginationAndDTO.lena(UPDATED_LENA);

        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceClassPaginationAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceClassPaginationAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceClassPaginationAndDTOUpdatableFieldsEquals(
            partialUpdatedEntityWithServiceClassPaginationAndDTO,
            getPersistedEntityWithServiceClassPaginationAndDTO(partialUpdatedEntityWithServiceClassPaginationAndDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithServiceClassPaginationAndDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithServiceClassPaginationAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassPaginationAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceClassPaginationAndDTO
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO =
            entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassPaginationAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceClassPaginationAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithServiceClassPaginationAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.saveAndFlush(
            entityWithServiceClassPaginationAndDTO
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithServiceClassPaginationAndDTO
        restEntityWithServiceClassPaginationAndDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithServiceClassPaginationAndDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithServiceClassPaginationAndDTORepository.count();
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

    protected EntityWithServiceClassPaginationAndDTO getPersistedEntityWithServiceClassPaginationAndDTO(
        EntityWithServiceClassPaginationAndDTO entityWithServiceClassPaginationAndDTO
    ) {
        return entityWithServiceClassPaginationAndDTORepository.findById(entityWithServiceClassPaginationAndDTO.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithServiceClassPaginationAndDTOToMatchAllProperties(
        EntityWithServiceClassPaginationAndDTO expectedEntityWithServiceClassPaginationAndDTO
    ) {
        assertEntityWithServiceClassPaginationAndDTOAllPropertiesEquals(
            expectedEntityWithServiceClassPaginationAndDTO,
            getPersistedEntityWithServiceClassPaginationAndDTO(expectedEntityWithServiceClassPaginationAndDTO)
        );
    }

    protected void assertPersistedEntityWithServiceClassPaginationAndDTOToMatchUpdatableProperties(
        EntityWithServiceClassPaginationAndDTO expectedEntityWithServiceClassPaginationAndDTO
    ) {
        assertEntityWithServiceClassPaginationAndDTOAllUpdatablePropertiesEquals(
            expectedEntityWithServiceClassPaginationAndDTO,
            getPersistedEntityWithServiceClassPaginationAndDTO(expectedEntityWithServiceClassPaginationAndDTO)
        );
    }
}
