package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithServiceClassAndPaginationAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithServiceClassAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceClassAndPaginationRepository;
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
 * Integration tests for the {@link EntityWithServiceClassAndPaginationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithServiceClassAndPaginationResourceIT {

    private static final String DEFAULT_ENZO = "AAAAAAAAAA";
    private static final String UPDATED_ENZO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-service-class-and-paginations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithServiceClassAndPaginationRepository entityWithServiceClassAndPaginationRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithServiceClassAndPaginationMockMvc;

    private EntityWithServiceClassAndPagination entityWithServiceClassAndPagination;

    private EntityWithServiceClassAndPagination insertedEntityWithServiceClassAndPagination;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceClassAndPagination createEntity() {
        return new EntityWithServiceClassAndPagination().enzo(DEFAULT_ENZO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceClassAndPagination createUpdatedEntity() {
        return new EntityWithServiceClassAndPagination().enzo(UPDATED_ENZO);
    }

    @BeforeEach
    void initTest() {
        entityWithServiceClassAndPagination = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithServiceClassAndPagination != null) {
            entityWithServiceClassAndPaginationRepository.delete(insertedEntityWithServiceClassAndPagination);
            insertedEntityWithServiceClassAndPagination = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithServiceClassAndPagination
        var returnedEntityWithServiceClassAndPagination = om.readValue(
            restEntityWithServiceClassAndPaginationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithServiceClassAndPagination.class
        );

        // Validate the EntityWithServiceClassAndPagination in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertEntityWithServiceClassAndPaginationUpdatableFieldsEquals(
            returnedEntityWithServiceClassAndPagination,
            getPersistedEntityWithServiceClassAndPagination(returnedEntityWithServiceClassAndPagination)
        );

        insertedEntityWithServiceClassAndPagination = returnedEntityWithServiceClassAndPagination;
    }

    @Test
    @Transactional
    void createEntityWithServiceClassAndPaginationWithExistingId() throws Exception {
        // Create the EntityWithServiceClassAndPagination with an existing ID
        entityWithServiceClassAndPagination.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithServiceClassAndPaginations() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        // Get all the entityWithServiceClassAndPaginationList
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithServiceClassAndPagination.getId().intValue())))
            .andExpect(jsonPath("$.[*].enzo").value(hasItem(DEFAULT_ENZO)));
    }

    @Test
    @Transactional
    void getEntityWithServiceClassAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        // Get the entityWithServiceClassAndPagination
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithServiceClassAndPagination.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithServiceClassAndPagination.getId().intValue()))
            .andExpect(jsonPath("$.enzo").value(DEFAULT_ENZO));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithServiceClassAndPagination() throws Exception {
        // Get the entityWithServiceClassAndPagination
        restEntityWithServiceClassAndPaginationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithServiceClassAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassAndPagination
        EntityWithServiceClassAndPagination updatedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository
            .findById(entityWithServiceClassAndPagination.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithServiceClassAndPagination are not directly saved in db
        em.detach(updatedEntityWithServiceClassAndPagination);
        updatedEntityWithServiceClassAndPagination.enzo(UPDATED_ENZO);

        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedEntityWithServiceClassAndPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedEntityWithServiceClassAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithServiceClassAndPaginationToMatchAllProperties(updatedEntityWithServiceClassAndPagination);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceClassAndPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithServiceClassAndPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassAndPagination using partial update
        EntityWithServiceClassAndPagination partialUpdatedEntityWithServiceClassAndPagination = new EntityWithServiceClassAndPagination();
        partialUpdatedEntityWithServiceClassAndPagination.setId(entityWithServiceClassAndPagination.getId());

        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceClassAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceClassAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassAndPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceClassAndPaginationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithServiceClassAndPagination, entityWithServiceClassAndPagination),
            getPersistedEntityWithServiceClassAndPagination(entityWithServiceClassAndPagination)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithServiceClassAndPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceClassAndPagination using partial update
        EntityWithServiceClassAndPagination partialUpdatedEntityWithServiceClassAndPagination = new EntityWithServiceClassAndPagination();
        partialUpdatedEntityWithServiceClassAndPagination.setId(entityWithServiceClassAndPagination.getId());

        partialUpdatedEntityWithServiceClassAndPagination.enzo(UPDATED_ENZO);

        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceClassAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceClassAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceClassAndPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceClassAndPaginationUpdatableFieldsEquals(
            partialUpdatedEntityWithServiceClassAndPagination,
            getPersistedEntityWithServiceClassAndPagination(partialUpdatedEntityWithServiceClassAndPagination)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithServiceClassAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithServiceClassAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceClassAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceClassAndPagination))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceClassAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithServiceClassAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceClassAndPagination = entityWithServiceClassAndPaginationRepository.saveAndFlush(
            entityWithServiceClassAndPagination
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithServiceClassAndPagination
        restEntityWithServiceClassAndPaginationMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithServiceClassAndPagination.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithServiceClassAndPaginationRepository.count();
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

    protected EntityWithServiceClassAndPagination getPersistedEntityWithServiceClassAndPagination(
        EntityWithServiceClassAndPagination entityWithServiceClassAndPagination
    ) {
        return entityWithServiceClassAndPaginationRepository.findById(entityWithServiceClassAndPagination.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithServiceClassAndPaginationToMatchAllProperties(
        EntityWithServiceClassAndPagination expectedEntityWithServiceClassAndPagination
    ) {
        assertEntityWithServiceClassAndPaginationAllPropertiesEquals(
            expectedEntityWithServiceClassAndPagination,
            getPersistedEntityWithServiceClassAndPagination(expectedEntityWithServiceClassAndPagination)
        );
    }

    protected void assertPersistedEntityWithServiceClassAndPaginationToMatchUpdatableProperties(
        EntityWithServiceClassAndPagination expectedEntityWithServiceClassAndPagination
    ) {
        assertEntityWithServiceClassAndPaginationAllUpdatablePropertiesEquals(
            expectedEntityWithServiceClassAndPagination,
            getPersistedEntityWithServiceClassAndPagination(expectedEntityWithServiceClassAndPagination)
        );
    }
}
