package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.SuperMegaLargeTestEntityRepository;
import com.mycompany.myapp.repository.UserRepository;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link SuperMegaLargeTestEntityResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SuperMegaLargeTestEntityResourceIT {

    private static final String ENTITY_API_URL = "/api/super-mega-large-test-entities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SuperMegaLargeTestEntityRepository superMegaLargeTestEntityRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private SuperMegaLargeTestEntityRepository superMegaLargeTestEntityRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSuperMegaLargeTestEntityMockMvc;

    private SuperMegaLargeTestEntity superMegaLargeTestEntity;

    private SuperMegaLargeTestEntity insertedSuperMegaLargeTestEntity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SuperMegaLargeTestEntity createEntity(EntityManager em) {
        SuperMegaLargeTestEntity superMegaLargeTestEntity = new SuperMegaLargeTestEntity();
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        superMegaLargeTestEntity.setSuperMegaLargeUserOneToMany(user);
        return superMegaLargeTestEntity;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SuperMegaLargeTestEntity createUpdatedEntity(EntityManager em) {
        SuperMegaLargeTestEntity updatedSuperMegaLargeTestEntity = new SuperMegaLargeTestEntity();
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedSuperMegaLargeTestEntity.setSuperMegaLargeUserOneToMany(user);
        return updatedSuperMegaLargeTestEntity;
    }

    @BeforeEach
    void initTest() {
        superMegaLargeTestEntity = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSuperMegaLargeTestEntity != null) {
            superMegaLargeTestEntityRepository.delete(insertedSuperMegaLargeTestEntity);
            insertedSuperMegaLargeTestEntity = null;
        }
    }

    @Test
    @Transactional
    void createSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SuperMegaLargeTestEntity
        var returnedSuperMegaLargeTestEntity = om.readValue(
            restSuperMegaLargeTestEntityMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(superMegaLargeTestEntity))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SuperMegaLargeTestEntity.class
        );

        // Validate the SuperMegaLargeTestEntity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertSuperMegaLargeTestEntityUpdatableFieldsEquals(
            returnedSuperMegaLargeTestEntity,
            getPersistedSuperMegaLargeTestEntity(returnedSuperMegaLargeTestEntity)
        );

        insertedSuperMegaLargeTestEntity = returnedSuperMegaLargeTestEntity;
    }

    @Test
    @Transactional
    void createSuperMegaLargeTestEntityWithExistingId() throws Exception {
        // Create the SuperMegaLargeTestEntity with an existing ID
        superMegaLargeTestEntity.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSuperMegaLargeTestEntityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(superMegaLargeTestEntity)))
            .andExpect(status().isBadRequest());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllSuperMegaLargeTestEntities() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        // Get all the superMegaLargeTestEntityList
        restSuperMegaLargeTestEntityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(superMegaLargeTestEntity.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSuperMegaLargeTestEntitiesWithEagerRelationshipsIsEnabled() throws Exception {
        when(superMegaLargeTestEntityRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restSuperMegaLargeTestEntityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(superMegaLargeTestEntityRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSuperMegaLargeTestEntitiesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(superMegaLargeTestEntityRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restSuperMegaLargeTestEntityMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(superMegaLargeTestEntityRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSuperMegaLargeTestEntity() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        // Get the superMegaLargeTestEntity
        restSuperMegaLargeTestEntityMockMvc
            .perform(get(ENTITY_API_URL_ID, superMegaLargeTestEntity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(superMegaLargeTestEntity.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingSuperMegaLargeTestEntity() throws Exception {
        // Get the superMegaLargeTestEntity
        restSuperMegaLargeTestEntityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSuperMegaLargeTestEntity() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the superMegaLargeTestEntity
        SuperMegaLargeTestEntity updatedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository
            .findById(superMegaLargeTestEntity.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedSuperMegaLargeTestEntity are not directly saved in db
        em.detach(updatedSuperMegaLargeTestEntity);

        restSuperMegaLargeTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedSuperMegaLargeTestEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedSuperMegaLargeTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSuperMegaLargeTestEntityToMatchAllProperties(updatedSuperMegaLargeTestEntity);
    }

    @Test
    @Transactional
    void putNonExistingSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, superMegaLargeTestEntity.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(superMegaLargeTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(superMegaLargeTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(superMegaLargeTestEntity)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSuperMegaLargeTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the superMegaLargeTestEntity using partial update
        SuperMegaLargeTestEntity partialUpdatedSuperMegaLargeTestEntity = new SuperMegaLargeTestEntity();
        partialUpdatedSuperMegaLargeTestEntity.setId(superMegaLargeTestEntity.getId());

        restSuperMegaLargeTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSuperMegaLargeTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSuperMegaLargeTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the SuperMegaLargeTestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSuperMegaLargeTestEntityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSuperMegaLargeTestEntity, superMegaLargeTestEntity),
            getPersistedSuperMegaLargeTestEntity(superMegaLargeTestEntity)
        );
    }

    @Test
    @Transactional
    void fullUpdateSuperMegaLargeTestEntityWithPatch() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the superMegaLargeTestEntity using partial update
        SuperMegaLargeTestEntity partialUpdatedSuperMegaLargeTestEntity = new SuperMegaLargeTestEntity();
        partialUpdatedSuperMegaLargeTestEntity.setId(superMegaLargeTestEntity.getId());

        restSuperMegaLargeTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSuperMegaLargeTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSuperMegaLargeTestEntity))
            )
            .andExpect(status().isOk());

        // Validate the SuperMegaLargeTestEntity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSuperMegaLargeTestEntityUpdatableFieldsEquals(
            partialUpdatedSuperMegaLargeTestEntity,
            getPersistedSuperMegaLargeTestEntity(partialUpdatedSuperMegaLargeTestEntity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, superMegaLargeTestEntity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(superMegaLargeTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(superMegaLargeTestEntity))
            )
            .andExpect(status().isBadRequest());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSuperMegaLargeTestEntity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        superMegaLargeTestEntity.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSuperMegaLargeTestEntityMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(superMegaLargeTestEntity))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SuperMegaLargeTestEntity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSuperMegaLargeTestEntity() throws Exception {
        // Initialize the database
        insertedSuperMegaLargeTestEntity = superMegaLargeTestEntityRepository.saveAndFlush(superMegaLargeTestEntity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the superMegaLargeTestEntity
        restSuperMegaLargeTestEntityMockMvc
            .perform(delete(ENTITY_API_URL_ID, superMegaLargeTestEntity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return superMegaLargeTestEntityRepository.count();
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

    protected SuperMegaLargeTestEntity getPersistedSuperMegaLargeTestEntity(SuperMegaLargeTestEntity superMegaLargeTestEntity) {
        return superMegaLargeTestEntityRepository.findById(superMegaLargeTestEntity.getId()).orElseThrow();
    }

    protected void assertPersistedSuperMegaLargeTestEntityToMatchAllProperties(SuperMegaLargeTestEntity expectedSuperMegaLargeTestEntity) {
        assertSuperMegaLargeTestEntityAllPropertiesEquals(
            expectedSuperMegaLargeTestEntity,
            getPersistedSuperMegaLargeTestEntity(expectedSuperMegaLargeTestEntity)
        );
    }

    protected void assertPersistedSuperMegaLargeTestEntityToMatchUpdatableProperties(
        SuperMegaLargeTestEntity expectedSuperMegaLargeTestEntity
    ) {
        assertSuperMegaLargeTestEntityAllUpdatablePropertiesEquals(
            expectedSuperMegaLargeTestEntity,
            getPersistedSuperMegaLargeTestEntity(expectedSuperMegaLargeTestEntity)
        );
    }
}
