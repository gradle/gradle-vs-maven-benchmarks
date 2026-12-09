package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.JpaFilteringRelationshipAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.repository.JpaFilteringRelationshipRepository;
import com.mycompany.myapp.service.JpaFilteringRelationshipService;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringRelationshipMapper;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link JpaFilteringRelationshipResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class JpaFilteringRelationshipResourceIT {

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_ON = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_ON = Instant.ofEpochMilli(1703469113582L);

    private static final String ENTITY_API_URL = "/api/jpa-filtering-relationships";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository;

    @Mock
    private JpaFilteringRelationshipRepository jpaFilteringRelationshipRepositoryMock;

    @Autowired
    private JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper;

    @Mock
    private JpaFilteringRelationshipService jpaFilteringRelationshipServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restJpaFilteringRelationshipMockMvc;

    private JpaFilteringRelationship jpaFilteringRelationship;

    private JpaFilteringRelationship insertedJpaFilteringRelationship;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static JpaFilteringRelationship createEntity(EntityManager em) {
        JpaFilteringRelationship jpaFilteringRelationship = new JpaFilteringRelationship()
            .createdBy(DEFAULT_CREATED_BY)
            .createdOn(DEFAULT_CREATED_ON);
        // Add required entity
        JpaFilteringOtherSide jpaFilteringOtherSide;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringOtherSide = JpaFilteringOtherSideResourceIT.createEntity();
            em.persist(jpaFilteringOtherSide);
            em.flush();
        } else {
            jpaFilteringOtherSide = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        jpaFilteringRelationship.setRequiredOneToOne(jpaFilteringOtherSide);
        // Add required entity
        jpaFilteringRelationship.getRequiredManyToManies().add(jpaFilteringOtherSide);
        return jpaFilteringRelationship;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static JpaFilteringRelationship createUpdatedEntity(EntityManager em) {
        JpaFilteringRelationship updatedJpaFilteringRelationship = new JpaFilteringRelationship()
            .createdBy(UPDATED_CREATED_BY)
            .createdOn(UPDATED_CREATED_ON);
        // Add required entity
        JpaFilteringOtherSide jpaFilteringOtherSide;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringOtherSide = JpaFilteringOtherSideResourceIT.createUpdatedEntity();
            em.persist(jpaFilteringOtherSide);
            em.flush();
        } else {
            jpaFilteringOtherSide = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        updatedJpaFilteringRelationship.setRequiredOneToOne(jpaFilteringOtherSide);
        // Add required entity
        updatedJpaFilteringRelationship.getRequiredManyToManies().add(jpaFilteringOtherSide);
        return updatedJpaFilteringRelationship;
    }

    @BeforeEach
    void initTest() {
        jpaFilteringRelationship = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedJpaFilteringRelationship != null) {
            jpaFilteringRelationshipRepository.delete(insertedJpaFilteringRelationship);
            insertedJpaFilteringRelationship = null;
        }
    }

    @Test
    @Transactional
    void createJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);
        var returnedJpaFilteringRelationshipDTO = om.readValue(
            restJpaFilteringRelationshipMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            JpaFilteringRelationshipDTO.class
        );

        // Validate the JpaFilteringRelationship in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedJpaFilteringRelationship = jpaFilteringRelationshipMapper.toEntity(returnedJpaFilteringRelationshipDTO);
        assertJpaFilteringRelationshipUpdatableFieldsEquals(
            returnedJpaFilteringRelationship,
            getPersistedJpaFilteringRelationship(returnedJpaFilteringRelationship)
        );

        insertedJpaFilteringRelationship = returnedJpaFilteringRelationship;
    }

    @Test
    @Transactional
    void createJpaFilteringRelationshipWithExistingId() throws Exception {
        // Create the JpaFilteringRelationship with an existing ID
        jpaFilteringRelationship.setId(1L);
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restJpaFilteringRelationshipMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationships() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(jpaFilteringRelationship.getId().intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdOn").value(hasItem(DEFAULT_CREATED_ON.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllJpaFilteringRelationshipsWithEagerRelationshipsIsEnabled() throws Exception {
        when(jpaFilteringRelationshipServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restJpaFilteringRelationshipMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(jpaFilteringRelationshipServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllJpaFilteringRelationshipsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(jpaFilteringRelationshipServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restJpaFilteringRelationshipMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(jpaFilteringRelationshipRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getJpaFilteringRelationship() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get the jpaFilteringRelationship
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL_ID, jpaFilteringRelationship.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(jpaFilteringRelationship.getId().intValue()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdOn").value(DEFAULT_CREATED_ON.toString()));
    }

    @Test
    @Transactional
    void getJpaFilteringRelationshipsByIdFiltering() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        Long id = jpaFilteringRelationship.getId();

        defaultJpaFilteringRelationshipFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultJpaFilteringRelationshipFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultJpaFilteringRelationshipFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdBy equals to
        defaultJpaFilteringRelationshipFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdBy in
        defaultJpaFilteringRelationshipFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdBy is not null
        defaultJpaFilteringRelationshipFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdBy contains
        defaultJpaFilteringRelationshipFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdBy does not contain
        defaultJpaFilteringRelationshipFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedOnIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdOn equals to
        defaultJpaFilteringRelationshipFiltering("createdOn.equals=" + DEFAULT_CREATED_ON, "createdOn.equals=" + UPDATED_CREATED_ON);
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedOnIsInShouldWork() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdOn in
        defaultJpaFilteringRelationshipFiltering(
            "createdOn.in=" + DEFAULT_CREATED_ON + "," + UPDATED_CREATED_ON,
            "createdOn.in=" + UPDATED_CREATED_ON
        );
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByCreatedOnIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        // Get all the jpaFilteringRelationshipList where createdOn is not null
        defaultJpaFilteringRelationshipFiltering("createdOn.specified=true", "createdOn.specified=false");
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByRequiredOneToOneIsEqualToSomething() throws Exception {
        // Get already existing entity
        JpaFilteringOtherSide requiredOneToOne = jpaFilteringRelationship.getRequiredOneToOne();
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long requiredOneToOneId = requiredOneToOne.getId();
        // Get all the jpaFilteringRelationshipList where requiredOneToOne equals to requiredOneToOneId
        defaultJpaFilteringRelationshipShouldBeFound("requiredOneToOneId.equals=" + requiredOneToOneId);

        // Get all the jpaFilteringRelationshipList where requiredOneToOne equals to (requiredOneToOneId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("requiredOneToOneId.equals=" + (requiredOneToOneId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByOneToOneIsEqualToSomething() throws Exception {
        JpaFilteringOtherSide oneToOne;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
            oneToOne = JpaFilteringOtherSideResourceIT.createEntity();
        } else {
            oneToOne = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        em.persist(oneToOne);
        em.flush();
        jpaFilteringRelationship.setOneToOne(oneToOne);
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long oneToOneId = oneToOne.getId();
        // Get all the jpaFilteringRelationshipList where oneToOne equals to oneToOneId
        defaultJpaFilteringRelationshipShouldBeFound("oneToOneId.equals=" + oneToOneId);

        // Get all the jpaFilteringRelationshipList where oneToOne equals to (oneToOneId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("oneToOneId.equals=" + (oneToOneId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByRequiredManyToOneIsEqualToSomething() throws Exception {
        JpaFilteringOtherSide requiredManyToOne;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
            requiredManyToOne = JpaFilteringOtherSideResourceIT.createEntity();
        } else {
            requiredManyToOne = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        em.persist(requiredManyToOne);
        em.flush();
        jpaFilteringRelationship.setRequiredManyToOne(requiredManyToOne);
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long requiredManyToOneId = requiredManyToOne.getId();
        // Get all the jpaFilteringRelationshipList where requiredManyToOne equals to requiredManyToOneId
        defaultJpaFilteringRelationshipShouldBeFound("requiredManyToOneId.equals=" + requiredManyToOneId);

        // Get all the jpaFilteringRelationshipList where requiredManyToOne equals to (requiredManyToOneId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("requiredManyToOneId.equals=" + (requiredManyToOneId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByManyToOneIsEqualToSomething() throws Exception {
        JpaFilteringOtherSide manyToOne;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
            manyToOne = JpaFilteringOtherSideResourceIT.createEntity();
        } else {
            manyToOne = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        em.persist(manyToOne);
        em.flush();
        jpaFilteringRelationship.setManyToOne(manyToOne);
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long manyToOneId = manyToOne.getId();
        // Get all the jpaFilteringRelationshipList where manyToOne equals to manyToOneId
        defaultJpaFilteringRelationshipShouldBeFound("manyToOneId.equals=" + manyToOneId);

        // Get all the jpaFilteringRelationshipList where manyToOne equals to (manyToOneId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("manyToOneId.equals=" + (manyToOneId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByRequiredManyToManyIsEqualToSomething() throws Exception {
        JpaFilteringOtherSide requiredManyToMany;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
            requiredManyToMany = JpaFilteringOtherSideResourceIT.createEntity();
        } else {
            requiredManyToMany = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        em.persist(requiredManyToMany);
        em.flush();
        jpaFilteringRelationship.addRequiredManyToMany(requiredManyToMany);
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long requiredManyToManyId = requiredManyToMany.getId();
        // Get all the jpaFilteringRelationshipList where requiredManyToMany equals to requiredManyToManyId
        defaultJpaFilteringRelationshipShouldBeFound("requiredManyToManyId.equals=" + requiredManyToManyId);

        // Get all the jpaFilteringRelationshipList where requiredManyToMany equals to (requiredManyToManyId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("requiredManyToManyId.equals=" + (requiredManyToManyId + 1));
    }

    @Test
    @Transactional
    void getAllJpaFilteringRelationshipsByManyToManyIsEqualToSomething() throws Exception {
        JpaFilteringOtherSide manyToMany;
        if (TestUtil.findAll(em, JpaFilteringOtherSide.class).isEmpty()) {
            jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
            manyToMany = JpaFilteringOtherSideResourceIT.createEntity();
        } else {
            manyToMany = TestUtil.findAll(em, JpaFilteringOtherSide.class).getFirst();
        }
        em.persist(manyToMany);
        em.flush();
        jpaFilteringRelationship.addManyToMany(manyToMany);
        jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);
        Long manyToManyId = manyToMany.getId();
        // Get all the jpaFilteringRelationshipList where manyToMany equals to manyToManyId
        defaultJpaFilteringRelationshipShouldBeFound("manyToManyId.equals=" + manyToManyId);

        // Get all the jpaFilteringRelationshipList where manyToMany equals to (manyToManyId + 1)
        defaultJpaFilteringRelationshipShouldNotBeFound("manyToManyId.equals=" + (manyToManyId + 1));
    }

    private void defaultJpaFilteringRelationshipFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultJpaFilteringRelationshipShouldBeFound(shouldBeFound);
        defaultJpaFilteringRelationshipShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultJpaFilteringRelationshipShouldBeFound(String filter) throws Exception {
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(jpaFilteringRelationship.getId().intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdOn").value(hasItem(DEFAULT_CREATED_ON.toString())));

        // Check, that the count call also returns 1
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultJpaFilteringRelationshipShouldNotBeFound(String filter) throws Exception {
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restJpaFilteringRelationshipMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingJpaFilteringRelationship() throws Exception {
        // Get the jpaFilteringRelationship
        restJpaFilteringRelationshipMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingJpaFilteringRelationship() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringRelationship
        JpaFilteringRelationship updatedJpaFilteringRelationship = jpaFilteringRelationshipRepository
            .findById(jpaFilteringRelationship.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedJpaFilteringRelationship are not directly saved in db
        em.detach(updatedJpaFilteringRelationship);
        updatedJpaFilteringRelationship.createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(updatedJpaFilteringRelationship);

        restJpaFilteringRelationshipMockMvc
            .perform(
                put(ENTITY_API_URL_ID, jpaFilteringRelationshipDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedJpaFilteringRelationshipToMatchAllProperties(updatedJpaFilteringRelationship);
    }

    @Test
    @Transactional
    void putNonExistingJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(
                put(ENTITY_API_URL_ID, jpaFilteringRelationshipDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(jpaFilteringRelationshipDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateJpaFilteringRelationshipWithPatch() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringRelationship using partial update
        JpaFilteringRelationship partialUpdatedJpaFilteringRelationship = new JpaFilteringRelationship();
        partialUpdatedJpaFilteringRelationship.setId(jpaFilteringRelationship.getId());

        partialUpdatedJpaFilteringRelationship.createdBy(UPDATED_CREATED_BY);

        restJpaFilteringRelationshipMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedJpaFilteringRelationship.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedJpaFilteringRelationship))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringRelationship in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertJpaFilteringRelationshipUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedJpaFilteringRelationship, jpaFilteringRelationship),
            getPersistedJpaFilteringRelationship(jpaFilteringRelationship)
        );
    }

    @Test
    @Transactional
    void fullUpdateJpaFilteringRelationshipWithPatch() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the jpaFilteringRelationship using partial update
        JpaFilteringRelationship partialUpdatedJpaFilteringRelationship = new JpaFilteringRelationship();
        partialUpdatedJpaFilteringRelationship.setId(jpaFilteringRelationship.getId());

        partialUpdatedJpaFilteringRelationship.createdBy(UPDATED_CREATED_BY).createdOn(UPDATED_CREATED_ON);

        restJpaFilteringRelationshipMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedJpaFilteringRelationship.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedJpaFilteringRelationship))
            )
            .andExpect(status().isOk());

        // Validate the JpaFilteringRelationship in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertJpaFilteringRelationshipUpdatableFieldsEquals(
            partialUpdatedJpaFilteringRelationship,
            getPersistedJpaFilteringRelationship(partialUpdatedJpaFilteringRelationship)
        );
    }

    @Test
    @Transactional
    void patchNonExistingJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, jpaFilteringRelationshipDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamJpaFilteringRelationship() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        jpaFilteringRelationship.setId(longCount.incrementAndGet());

        // Create the JpaFilteringRelationship
        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restJpaFilteringRelationshipMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(jpaFilteringRelationshipDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the JpaFilteringRelationship in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteJpaFilteringRelationship() throws Exception {
        // Initialize the database
        insertedJpaFilteringRelationship = jpaFilteringRelationshipRepository.saveAndFlush(jpaFilteringRelationship);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the jpaFilteringRelationship
        restJpaFilteringRelationshipMockMvc
            .perform(delete(ENTITY_API_URL_ID, jpaFilteringRelationship.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return jpaFilteringRelationshipRepository.count();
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

    protected JpaFilteringRelationship getPersistedJpaFilteringRelationship(JpaFilteringRelationship jpaFilteringRelationship) {
        return jpaFilteringRelationshipRepository.findById(jpaFilteringRelationship.getId()).orElseThrow();
    }

    protected void assertPersistedJpaFilteringRelationshipToMatchAllProperties(JpaFilteringRelationship expectedJpaFilteringRelationship) {
        assertJpaFilteringRelationshipAllPropertiesEquals(
            expectedJpaFilteringRelationship,
            getPersistedJpaFilteringRelationship(expectedJpaFilteringRelationship)
        );
    }

    protected void assertPersistedJpaFilteringRelationshipToMatchUpdatableProperties(
        JpaFilteringRelationship expectedJpaFilteringRelationship
    ) {
        assertJpaFilteringRelationshipAllUpdatablePropertiesEquals(
            expectedJpaFilteringRelationship,
            getPersistedJpaFilteringRelationship(expectedJpaFilteringRelationship)
        );
    }
}
