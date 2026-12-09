package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithServiceImplAndDTOAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithServiceImplAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceImplAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithServiceImplAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceImplAndDTOMapper;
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
 * Integration tests for the {@link EntityWithServiceImplAndDTOResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithServiceImplAndDTOResourceIT {

    private static final String DEFAULT_LOUIS = "AAAAAAAAAA";
    private static final String UPDATED_LOUIS = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-service-impl-and-dtos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithServiceImplAndDTORepository entityWithServiceImplAndDTORepository;

    @Autowired
    private EntityWithServiceImplAndDTOMapper entityWithServiceImplAndDTOMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithServiceImplAndDTOMockMvc;

    private EntityWithServiceImplAndDTO entityWithServiceImplAndDTO;

    private EntityWithServiceImplAndDTO insertedEntityWithServiceImplAndDTO;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplAndDTO createEntity() {
        return new EntityWithServiceImplAndDTO().louis(DEFAULT_LOUIS);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplAndDTO createUpdatedEntity() {
        return new EntityWithServiceImplAndDTO().louis(UPDATED_LOUIS);
    }

    @BeforeEach
    void initTest() {
        entityWithServiceImplAndDTO = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithServiceImplAndDTO != null) {
            entityWithServiceImplAndDTORepository.delete(insertedEntityWithServiceImplAndDTO);
            insertedEntityWithServiceImplAndDTO = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );
        var returnedEntityWithServiceImplAndDTODTO = om.readValue(
            restEntityWithServiceImplAndDTOMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithServiceImplAndDTODTO.class
        );

        // Validate the EntityWithServiceImplAndDTO in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTOMapper.toEntity(returnedEntityWithServiceImplAndDTODTO);
        assertEntityWithServiceImplAndDTOUpdatableFieldsEquals(
            returnedEntityWithServiceImplAndDTO,
            getPersistedEntityWithServiceImplAndDTO(returnedEntityWithServiceImplAndDTO)
        );

        insertedEntityWithServiceImplAndDTO = returnedEntityWithServiceImplAndDTO;
    }

    @Test
    @Transactional
    void createEntityWithServiceImplAndDTOWithExistingId() throws Exception {
        // Create the EntityWithServiceImplAndDTO with an existing ID
        entityWithServiceImplAndDTO.setId(1L);
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithServiceImplAndDTOS() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        // Get all the entityWithServiceImplAndDTOList
        restEntityWithServiceImplAndDTOMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithServiceImplAndDTO.getId().intValue())))
            .andExpect(jsonPath("$.[*].louis").value(hasItem(DEFAULT_LOUIS)));
    }

    @Test
    @Transactional
    void getEntityWithServiceImplAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        // Get the entityWithServiceImplAndDTO
        restEntityWithServiceImplAndDTOMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithServiceImplAndDTO.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithServiceImplAndDTO.getId().intValue()))
            .andExpect(jsonPath("$.louis").value(DEFAULT_LOUIS));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithServiceImplAndDTO() throws Exception {
        // Get the entityWithServiceImplAndDTO
        restEntityWithServiceImplAndDTOMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithServiceImplAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndDTO
        EntityWithServiceImplAndDTO updatedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository
            .findById(entityWithServiceImplAndDTO.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithServiceImplAndDTO are not directly saved in db
        em.detach(updatedEntityWithServiceImplAndDTO);
        updatedEntityWithServiceImplAndDTO.louis(UPDATED_LOUIS);
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            updatedEntityWithServiceImplAndDTO
        );

        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceImplAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithServiceImplAndDTOToMatchAllProperties(updatedEntityWithServiceImplAndDTO);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceImplAndDTODTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithServiceImplAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndDTO using partial update
        EntityWithServiceImplAndDTO partialUpdatedEntityWithServiceImplAndDTO = new EntityWithServiceImplAndDTO();
        partialUpdatedEntityWithServiceImplAndDTO.setId(entityWithServiceImplAndDTO.getId());

        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplAndDTOUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithServiceImplAndDTO, entityWithServiceImplAndDTO),
            getPersistedEntityWithServiceImplAndDTO(entityWithServiceImplAndDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithServiceImplAndDTOWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndDTO using partial update
        EntityWithServiceImplAndDTO partialUpdatedEntityWithServiceImplAndDTO = new EntityWithServiceImplAndDTO();
        partialUpdatedEntityWithServiceImplAndDTO.setId(entityWithServiceImplAndDTO.getId());

        partialUpdatedEntityWithServiceImplAndDTO.louis(UPDATED_LOUIS);

        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplAndDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplAndDTO))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndDTO in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplAndDTOUpdatableFieldsEquals(
            partialUpdatedEntityWithServiceImplAndDTO,
            getPersistedEntityWithServiceImplAndDTO(partialUpdatedEntityWithServiceImplAndDTO)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithServiceImplAndDTODTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithServiceImplAndDTO() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndDTO.setId(longCount.incrementAndGet());

        // Create the EntityWithServiceImplAndDTO
        EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOMapper.toDto(
            entityWithServiceImplAndDTO
        );

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndDTOMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndDTODTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplAndDTO in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithServiceImplAndDTO() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.saveAndFlush(entityWithServiceImplAndDTO);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithServiceImplAndDTO
        restEntityWithServiceImplAndDTOMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithServiceImplAndDTO.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithServiceImplAndDTORepository.count();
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

    protected EntityWithServiceImplAndDTO getPersistedEntityWithServiceImplAndDTO(EntityWithServiceImplAndDTO entityWithServiceImplAndDTO) {
        return entityWithServiceImplAndDTORepository.findById(entityWithServiceImplAndDTO.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithServiceImplAndDTOToMatchAllProperties(
        EntityWithServiceImplAndDTO expectedEntityWithServiceImplAndDTO
    ) {
        assertEntityWithServiceImplAndDTOAllPropertiesEquals(
            expectedEntityWithServiceImplAndDTO,
            getPersistedEntityWithServiceImplAndDTO(expectedEntityWithServiceImplAndDTO)
        );
    }

    protected void assertPersistedEntityWithServiceImplAndDTOToMatchUpdatableProperties(
        EntityWithServiceImplAndDTO expectedEntityWithServiceImplAndDTO
    ) {
        assertEntityWithServiceImplAndDTOAllUpdatablePropertiesEquals(
            expectedEntityWithServiceImplAndDTO,
            getPersistedEntityWithServiceImplAndDTO(expectedEntityWithServiceImplAndDTO)
        );
    }
}
