package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.JpaFilteringOtherSideAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.repository.JpaFilteringOtherSideRepository;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringOtherSideMapper;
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
 * Integration tests for the {@link JpaFilteringOtherSideResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class JpaFilteringOtherSideResourceIT {

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_ON = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_ON = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/jpa-filtering-other-sides";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository;

    @Autowired
    private JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restJpaFilteringOtherSideMockMvc;

    private JpaFilteringOtherSide jpaFilteringOtherSide;

    private JpaFilteringOtherSide insertedJpaFilteringOtherSide;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static JpaFilteringOtherSide createEntity() {
        return new JpaFilteringOtherSide().createdBy(DEFAULT_CREATED_BY).createdOn(DEFAULT_CREATED_ON);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static JpaFilteringOtherSide createUpdatedEntity() {
        return new JpaFilteringOtherSide().createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);
    }

    @BeforeEach
    void initTest() {
        jpaFilteringOtherSide = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedJpaFilteringOtherSide != null) {
            jpaFilteringOtherSideRepository.delete(insertedJpaFilteringOtherSide);
            insertedJpaFilteringOtherSide = null;
        }
    }

    @Test
    @Transactional
    void createJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);
        var returnedJpaFilteringOtherSideDTO = om.readValue(
            restJpaFilteringOtherSideMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            JpaFilteringOtherSideDTO.class
        );

        // Validate the JpaFilteringOtherSide in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedJpaFilteringOtherSide = jpaFilteringOtherSideMapper.toEntity(returnedJpaFilteringOtherSideDTO);
        assertJpaFilteringOtherSideUpdatableFieldsEquals(
            returnedJpaFilteringOtherSide,
            getPersistedJpaFilteringOtherSide(returnedJpaFilteringOtherSide)
        );

        insertedJpaFilteringOtherSide = returnedJpaFilteringOtherSide;
    }

    @Test
    @Transactional
    void createJpaFilteringOtherSideWithExistingId() throws Exception {
        // Create the JpaFilteringOtherSide with an existing ID
        jpaFilteringOtherSide.setId(1L);
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restJpaFilteringOtherSideMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringOtherSideDTO)))
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSides() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(jpaFilteringOtherSide.getId().intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdOn").value(hasItem(DEFAULT_CREATED_ON.toString())));
    }

    @Test
    @Transactional
    void getJpaFilteringOtherSide() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get the jpaFilteringOtherSide
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL_ID, jpaFilteringOtherSide.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(jpaFilteringOtherSide.getId().intValue()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdOn").value(DEFAULT_CREATED_ON.toString()));
    }

    @Test
    @Transactional
    void getJpaFilteringOtherSidesByIdFiltering() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        Long id = jpaFilteringOtherSide.getId();

        defaultJpaFilteringOtherSideFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultJpaFilteringOtherSideFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultJpaFilteringOtherSideFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdBy equals to
        defaultJpaFilteringOtherSideFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdBy in
        defaultJpaFilteringOtherSideFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdBy is not null
        defaultJpaFilteringOtherSideFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdBy contains
        defaultJpaFilteringOtherSideFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdBy does not contain
        defaultJpaFilteringOtherSideFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedOnIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdOn equals to
        defaultJpaFilteringOtherSideFiltering("createdOn.equals=" + DEFAULT_CREATED_ON, "createdOn.equals=" + UPDATED_CREATED_ON);
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedOnIsInShouldWork() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdOn in
        defaultJpaFilteringOtherSideFiltering(
            "createdOn.in=" + DEFAULT_CREATED_ON + "," + UPDATED_CREATED_ON,
            "createdOn.in=" + UPDATED_CREATED_ON
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByCreatedOnIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        // Get all the jpaFilteringOtherSideList where createdOn is not null
        defaultJpaFilteringOtherSideFiltering("createdOn.specified=true", "createdOn.specified=false");
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByOneToManyOtherSideIsEqualToSomething() throws Exception {
        JpaFilteringRelationship oneToManyOtherSide;
        if (TestUtil.findAll(em, JpaFilteringRelationship.class).isEmpty()) {
            jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
            oneToManyOtherSide = JpaFilteringRelationshipResourceIT.createEntity(em);
        } else {
            oneToManyOtherSide = TestUtil.findAll(em, JpaFilteringRelationship.class).getFirst();
        }
        em.persist(oneToManyOtherSide);
        em.flush();
        jpaFilteringOtherSide.setOneToManyOtherSide(oneToManyOtherSide);
        jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
        Long oneToManyOtherSideId = oneToManyOtherSide.getId();
        // Get all the jpaFilteringOtherSideList where oneToManyOtherSide equals to oneToManyOtherSideId
        defaultJpaFilteringOtherSideShouldBeFound("oneToManyOtherSideId.equals=" + oneToManyOtherSideId);

        // Get all the jpaFilteringOtherSideList where oneToManyOtherSide equals to (oneToManyOtherSideId + 1)
        defaultJpaFilteringOtherSideShouldNotBeFound("oneToManyOtherSideId.equals=" + (oneToManyOtherSideId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByRequiredManyToManyOtherSideIsEqualToSomething() throws Exception {
        JpaFilteringRelationship requiredManyToManyOtherSide;
        if (TestUtil.findAll(em, JpaFilteringRelationship.class).isEmpty()) {
            jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
            requiredManyToManyOtherSide = JpaFilteringRelationshipResourceIT.createEntity(em);
        } else {
            requiredManyToManyOtherSide = TestUtil.findAll(em, JpaFilteringRelationship.class).getFirst();
        }
        em.persist(requiredManyToManyOtherSide);
        em.flush();
        jpaFilteringOtherSide.addRequiredManyToManyOtherSide(requiredManyToManyOtherSide);
        jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
        Long requiredManyToManyOtherSideId = requiredManyToManyOtherSide.getId();
        // Get all the jpaFilteringOtherSideList where requiredManyToManyOtherSide equals to requiredManyToManyOtherSideId
        defaultJpaFilteringOtherSideShouldBeFound("requiredManyToManyOtherSideId.equals=" + requiredManyToManyOtherSideId);

        // Get all the jpaFilteringOtherSideList where requiredManyToManyOtherSide equals to (requiredManyToManyOtherSideId + 1)
        defaultJpaFilteringOtherSideShouldNotBeFound("requiredManyToManyOtherSideId.equals=" + (requiredManyToManyOtherSideId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringOtherSidesByManyToManyOtherSideIsEqualToSomething() throws Exception {
        JpaFilteringRelationship manyToManyOtherSide;
        if (TestUtil.findAll(em, JpaFilteringRelationship.class).isEmpty()) {
            jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
            manyToManyOtherSide = JpaFilteringRelationshipResourceIT.createEntity(em);
        } else {
            manyToManyOtherSide = TestUtil.findAll(em, JpaFilteringRelationship.class).getFirst();
        }
        em.persist(manyToManyOtherSide);
        em.flush();
        jpaFilteringOtherSide.addManyToManyOtherSide(manyToManyOtherSide);
        jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);
        Long manyToManyOtherSideId = manyToManyOtherSide.getId();
        // Get all the jpaFilteringOtherSideList where manyToManyOtherSide equals to manyToManyOtherSideId
        defaultJpaFilteringOtherSideShouldBeFound("manyToManyOtherSideId.equals=" + manyToManyOtherSideId);

        // Get all the jpaFilteringOtherSideList where manyToManyOtherSide equals to (manyToManyOtherSideId + 1)
        defaultJpaFilteringOtherSideShouldNotBeFound("manyToManyOtherSideId.equals=" + (manyToManyOtherSideId + 1));
    }

    private void defaultJpaFilteringOtherSideFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultJpaFilteringOtherSideShouldBeFound(shouldBeFound);
        defaultJpaFilteringOtherSideShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultJpaFilteringOtherSideShouldBeFound(String filter) throws Exception {
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(jpaFilteringOtherSide.getId().intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdOn").value(hasItem(DEFAULT_CREATED_ON.toString())));

        // Check, that the count call also returns 1
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultJpaFilteringOtherSideShouldNotBeFound(String filter) throws Exception {
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restJpaFilteringOtherSideMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingJpaFilteringOtherSide() throws Exception {
        // Get the jpaFilteringOtherSide
        restJpaFilteringOtherSideMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingJpaFilteringOtherSide() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringOtherSide
        JpaFilteringOtherSide updatedJpaFilteringOtherSide = jpaFilteringOtherSideRepository
            .findById(jpaFilteringOtherSide.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedJpaFilteringOtherSide are not directly saved in db
        em.detach(updatedJpaFilteringOtherSide);
        updatedJpaFilteringOtherSide.createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(updatedJpaFilteringOtherSide);

        restJpaFilteringOtherSideMockMvc
            .perform(
                put(ENTITY_API_URL_ID, jpaFilteringOtherSideDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedJpaFilteringOtherSideToMatchAllProperties(updatedJpaFilteringOtherSide);
    }

    @Test
    @Transactional
    void putNonExistingJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(
                put(ENTITY_API_URL_ID, jpaFilteringOtherSideDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringOtherSideDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateJpaFilteringOtherSideWithPatch() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringOtherSide using partial update
        JpaFilteringOtherSide partialUpdatedJpaFilteringOtherSide = new JpaFilteringOtherSide();
        partialUpdatedJpaFilteringOtherSide.setId(jpaFilteringOtherSide.getId());

        partialUpdatedJpaFilteringOtherSide.createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);

        restJpaFilteringOtherSideMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedJpaFilteringOtherSide.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedJpaFilteringOtherSide))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringOtherSide in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertJpaFilteringOtherSideUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedJpaFilteringOtherSide, jpaFilteringOtherSide),
            getPersistedJpaFilteringOtherSide(jpaFilteringOtherSide)
        );
    }

    @Test
    @Transactional
    void fullUpdateJpaFilteringOtherSideWithPatch() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringOtherSide using partial update
        JpaFilteringOtherSide partialUpdatedJpaFilteringOtherSide = new JpaFilteringOtherSide();
        partialUpdatedJpaFilteringOtherSide.setId(jpaFilteringOtherSide.getId());

        partialUpdatedJpaFilteringOtherSide.createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);

        restJpaFilteringOtherSideMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedJpaFilteringOtherSide.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedJpaFilteringOtherSide))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringOtherSide in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertJpaFilteringOtherSideUpdatableFieldsEquals(
            partialUpdatedJpaFilteringOtherSide,
            getPersistedJpaFilteringOtherSide(partialUpdatedJpaFilteringOtherSide)
        );
    }

    @Test
    @Transactional
    void patchNonExistingJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, jpaFilteringOtherSideDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamJpaFilteringOtherSide() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringOtherSide.setId(longCount.incrementAndGet());

        // Create the JpaFilteringOtherSide
        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringOtherSideMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(jpaFilteringOtherSideDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the JpaFilteringOtherSide in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteJpaFilteringOtherSide() throws Exception {
        // Initialize the database
        insertedJpaFilteringOtherSide = jpaFilteringOtherSideRepository.saveAndFlush(jpaFilteringOtherSide);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the jpaFilteringOtherSide
        restJpaFilteringOtherSideMockMvc
            .perform(delete(ENTITY_API_URL_ID, jpaFilteringOtherSide.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return jpaFilteringOtherSideRepository.count();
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

    protected JpaFilteringOtherSide getPersistedJpaFilteringOtherSide(JpaFilteringOtherSide jpaFilteringOtherSide) {
        return jpaFilteringOtherSideRepository.findById(jpaFilteringOtherSide.getId()).orElseThrow();
    }

    protected void assertPersistedJpaFilteringOtherSideToMatchAllProperties(JpaFilteringOtherSide expectedJpaFilteringOtherSide) {
        assertJpaFilteringOtherSideAllPropertiesEquals(
            expectedJpaFilteringOtherSide,
            getPersistedJpaFilteringOtherSide(expectedJpaFilteringOtherSide)
        );
    }

    protected void assertPersistedJpaFilteringOtherSideToMatchUpdatableProperties(JpaFilteringOtherSide expectedJpaFilteringOtherSide) {
        assertJpaFilteringOtherSideAllUpdatablePropertiesEquals(
            expectedJpaFilteringOtherSide,
            getPersistedJpaFilteringOtherSide(expectedJpaFilteringOtherSide)
        );
    }
}
