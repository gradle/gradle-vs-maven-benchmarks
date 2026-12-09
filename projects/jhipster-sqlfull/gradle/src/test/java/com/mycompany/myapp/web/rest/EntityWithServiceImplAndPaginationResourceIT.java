package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.EntityWithServiceImplAndPaginationAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.EntityWithServiceImplAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceImplAndPaginationRepository;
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
 * Integration tests for the {@link EntityWithServiceImplAndPaginationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EntityWithServiceImplAndPaginationResourceIT {

    private static final String DEFAULT_HUGO = "AAAAAAAAAA";
    private static final String UPDATED_HUGO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/entity-with-service-impl-and-paginations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EntityWithServiceImplAndPaginationRepository entityWithServiceImplAndPaginationRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEntityWithServiceImplAndPaginationMockMvc;

    private EntityWithServiceImplAndPagination entityWithServiceImplAndPagination;

    private EntityWithServiceImplAndPagination insertedEntityWithServiceImplAndPagination;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplAndPagination createEntity() {
        return new EntityWithServiceImplAndPagination().hugo(DEFAULT_HUGO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EntityWithServiceImplAndPagination createUpdatedEntity() {
        return new EntityWithServiceImplAndPagination().hugo(UPDATED_HUGO);
    }

    @BeforeEach
    void initTest() {
        entityWithServiceImplAndPagination = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEntityWithServiceImplAndPagination != null) {
            entityWithServiceImplAndPaginationRepository.delete(insertedEntityWithServiceImplAndPagination);
            insertedEntityWithServiceImplAndPagination = null;
        }
    }

    @Test
    @Transactional
    void createEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EntityWithServiceImplAndPagination
        var returnedEntityWithServiceImplAndPagination = om.readValue(
            restEntityWithServiceImplAndPaginationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EntityWithServiceImplAndPagination.class
        );

        // Validate the EntityWithServiceImplAndPagination in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertEntityWithServiceImplAndPaginationUpdatableFieldsEquals(
            returnedEntityWithServiceImplAndPagination,
            getPersistedEntityWithServiceImplAndPagination(returnedEntityWithServiceImplAndPagination)
        );

        insertedEntityWithServiceImplAndPagination = returnedEntityWithServiceImplAndPagination;
    }

    @Test
    @Transactional
    void createEntityWithServiceImplAndPaginationWithExistingId() throws Exception {
        // Create the EntityWithServiceImplAndPagination with an existing ID
        entityWithServiceImplAndPagination.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEntityWithServiceImplAndPaginations() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        // Get all the entityWithServiceImplAndPaginationList
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(entityWithServiceImplAndPagination.getId().intValue())))
            .andExpect(jsonPath("$.[*].hugo").value(hasItem(DEFAULT_HUGO)));
    }

    @Test
    @Transactional
    void getEntityWithServiceImplAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        // Get the entityWithServiceImplAndPagination
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(get(ENTITY_API_URL_ID, entityWithServiceImplAndPagination.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(entityWithServiceImplAndPagination.getId().intValue()))
            .andExpect(jsonPath("$.hugo").value(DEFAULT_HUGO));
    }

    @Test
    @Transactional
    void getNonExistingEntityWithServiceImplAndPagination() throws Exception {
        // Get the entityWithServiceImplAndPagination
        restEntityWithServiceImplAndPaginationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEntityWithServiceImplAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndPagination
        EntityWithServiceImplAndPagination updatedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository
            .findById(entityWithServiceImplAndPagination.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEntityWithServiceImplAndPagination are not directly saved in db
        em.detach(updatedEntityWithServiceImplAndPagination);
        updatedEntityWithServiceImplAndPagination.hugo(UPDATED_HUGO);

        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedEntityWithServiceImplAndPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedEntityWithServiceImplAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEntityWithServiceImplAndPaginationToMatchAllProperties(updatedEntityWithServiceImplAndPagination);
    }

    @Test
    @Transactional
    void putNonExistingEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, entityWithServiceImplAndPagination.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEntityWithServiceImplAndPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndPagination using partial update
        EntityWithServiceImplAndPagination partialUpdatedEntityWithServiceImplAndPagination = new EntityWithServiceImplAndPagination();
        partialUpdatedEntityWithServiceImplAndPagination.setId(entityWithServiceImplAndPagination.getId());

        partialUpdatedEntityWithServiceImplAndPagination.hugo(UPDATED_HUGO);

        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplAndPaginationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEntityWithServiceImplAndPagination, entityWithServiceImplAndPagination),
            getPersistedEntityWithServiceImplAndPagination(entityWithServiceImplAndPagination)
        );
    }

    @Test
    @Transactional
    void fullUpdateEntityWithServiceImplAndPaginationWithPatch() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the entityWithServiceImplAndPagination using partial update
        EntityWithServiceImplAndPagination partialUpdatedEntityWithServiceImplAndPagination = new EntityWithServiceImplAndPagination();
        partialUpdatedEntityWithServiceImplAndPagination.setId(entityWithServiceImplAndPagination.getId());

        partialUpdatedEntityWithServiceImplAndPagination.hugo(UPDATED_HUGO);

        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEntityWithServiceImplAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEntityWithServiceImplAndPagination))
            )
            .andExpect(status().isOk());

        // Validate the EntityWithServiceImplAndPagination in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEntityWithServiceImplAndPaginationUpdatableFieldsEquals(
            partialUpdatedEntityWithServiceImplAndPagination,
            getPersistedEntityWithServiceImplAndPagination(partialUpdatedEntityWithServiceImplAndPagination)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, entityWithServiceImplAndPagination.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isBadRequest());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEntityWithServiceImplAndPagination() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        entityWithServiceImplAndPagination.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(entityWithServiceImplAndPagination))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EntityWithServiceImplAndPagination in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEntityWithServiceImplAndPagination() throws Exception {
        // Initialize the database
        insertedEntityWithServiceImplAndPagination = entityWithServiceImplAndPaginationRepository.saveAndFlush(
            entityWithServiceImplAndPagination
        );

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the entityWithServiceImplAndPagination
        restEntityWithServiceImplAndPaginationMockMvc
            .perform(delete(ENTITY_API_URL_ID, entityWithServiceImplAndPagination.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return entityWithServiceImplAndPaginationRepository.count();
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

    protected EntityWithServiceImplAndPagination getPersistedEntityWithServiceImplAndPagination(
        EntityWithServiceImplAndPagination entityWithServiceImplAndPagination
    ) {
        return entityWithServiceImplAndPaginationRepository.findById(entityWithServiceImplAndPagination.getId()).orElseThrow();
    }

    protected void assertPersistedEntityWithServiceImplAndPaginationToMatchAllProperties(
        EntityWithServiceImplAndPagination expectedEntityWithServiceImplAndPagination
    ) {
        assertEntityWithServiceImplAndPaginationAllPropertiesEquals(
            expectedEntityWithServiceImplAndPagination,
            getPersistedEntityWithServiceImplAndPagination(expectedEntityWithServiceImplAndPagination)
        );
    }

    protected void assertPersistedEntityWithServiceImplAndPaginationToMatchUpdatableProperties(
        EntityWithServiceImplAndPagination expectedEntityWithServiceImplAndPagination
    ) {
        assertEntityWithServiceImplAndPaginationAllUpdatablePropertiesEquals(
            expectedEntityWithServiceImplAndPagination,
            getPersistedEntityWithServiceImplAndPagination(expectedEntityWithServiceImplAndPagination)
        );
    }
}
