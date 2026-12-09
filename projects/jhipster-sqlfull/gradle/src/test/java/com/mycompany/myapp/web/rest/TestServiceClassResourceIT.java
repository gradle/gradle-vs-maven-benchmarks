package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestServiceClassAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestManyToMany;
import com.mycompany.myapp.domain.TestServiceClass;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.TestServiceClassRepository;
import com.mycompany.myapp.repository.UserRepository;
import com.mycompany.myapp.service.TestServiceClassService;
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
 * Integration tests for the {@link TestServiceClassResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestServiceClassResourceIT {

    private static final String ENTITY_API_URL = "/api/test-service-classes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestServiceClassRepository testServiceClassRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestServiceClassRepository testServiceClassRepositoryMock;

    @Mock
    private TestServiceClassService testServiceClassServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestServiceClassMockMvc;

    private TestServiceClass testServiceClass;

    private TestServiceClass insertedTestServiceClass;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestServiceClass createEntity() {
        return new TestServiceClass();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestServiceClass createUpdatedEntity() {
        return new TestServiceClass();
    }

    @BeforeEach
    void initTest() {
        testServiceClass = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestServiceClass != null) {
            testServiceClassRepository.delete(insertedTestServiceClass);
            insertedTestServiceClass = null;
        }
    }

    @Test
    @Transactional
    void createTestServiceClass() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestServiceClass
        var returnedTestServiceClass = om.readValue(
            restTestServiceClassMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceClass)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestServiceClass.class
        );

        // Validate the TestServiceClass in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestServiceClassUpdatableFieldsEquals(returnedTestServiceClass, getPersistedTestServiceClass(returnedTestServiceClass));

        insertedTestServiceClass = returnedTestServiceClass;
    }

    @Test
    @Transactional
    void createTestServiceClassWithExistingId() throws Exception {
        // Create the TestServiceClass with an existing ID
        testServiceClass.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestServiceClassMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceClass)))
            .andExpect(status().isBadRequest());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestServiceClasses() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        // Get all the testServiceClassList
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testServiceClass.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestServiceClassesWithEagerRelationshipsIsEnabled() throws Exception {
        when(testServiceClassServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestServiceClassMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testServiceClassServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestServiceClassesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testServiceClassServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestServiceClassMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testServiceClassRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestServiceClass() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        // Get the testServiceClass
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL_ID, testServiceClass.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testServiceClass.getId().intValue()));
    }

    @Test
    @Transactional
    void getTestServiceClassesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        Long id = testServiceClass.getId();

        defaultTestServiceClassFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTestServiceClassFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTestServiceClassFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTestServiceClassesByTestManyToManyIsEqualToSomething() throws Exception {
        TestManyToMany testManyToMany;
        if (TestUtil.findAll(em, TestManyToMany.class).isEmpty()) {
            testServiceClassRepository.saveAndFlush(testServiceClass);
            testManyToMany = TestManyToManyResourceIT.createEntity();
        } else {
            testManyToMany = TestUtil.findAll(em, TestManyToMany.class).getFirst();
        }
        em.persist(testManyToMany);
        em.flush();
        testServiceClass.addTestManyToMany(testManyToMany);
        testServiceClassRepository.saveAndFlush(testServiceClass);
        Long testManyToManyId = testManyToMany.getId();
        // Get all the testServiceClassList where testManyToMany equals to testManyToManyId
        defaultTestServiceClassShouldBeFound("testManyToManyId.equals=" + testManyToManyId);

        // Get all the testServiceClassList where testManyToMany equals to (testManyToManyId + 1)
        defaultTestServiceClassShouldNotBeFound("testManyToManyId.equals=" + (testManyToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceClassesByUserOneToManyIsEqualToSomething() throws Exception {
        User userOneToMany;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceClassRepository.saveAndFlush(testServiceClass);
            userOneToMany = UserResourceIT.createEntity();
        } else {
            userOneToMany = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userOneToMany);
        em.flush();
        testServiceClass.setUserOneToMany(userOneToMany);
        testServiceClassRepository.saveAndFlush(testServiceClass);
        Long userOneToManyId = userOneToMany.getId();
        // Get all the testServiceClassList where userOneToMany equals to userOneToManyId
        defaultTestServiceClassShouldBeFound("userOneToManyId.equals=" + userOneToManyId);

        // Get all the testServiceClassList where userOneToMany equals to (userOneToManyId + 1)
        defaultTestServiceClassShouldNotBeFound("userOneToManyId.equals=" + (userOneToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceClassesByUserManyToManyIsEqualToSomething() throws Exception {
        User userManyToMany;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceClassRepository.saveAndFlush(testServiceClass);
            userManyToMany = UserResourceIT.createEntity();
        } else {
            userManyToMany = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userManyToMany);
        em.flush();
        testServiceClass.addUserManyToMany(userManyToMany);
        testServiceClassRepository.saveAndFlush(testServiceClass);
        Long userManyToManyId = userManyToMany.getId();
        // Get all the testServiceClassList where userManyToMany equals to userManyToManyId
        defaultTestServiceClassShouldBeFound("userManyToManyId.equals=" + userManyToManyId);

        // Get all the testServiceClassList where userManyToMany equals to (userManyToManyId + 1)
        defaultTestServiceClassShouldNotBeFound("userManyToManyId.equals=" + (userManyToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceClassesByUserOneToOneIsEqualToSomething() throws Exception {
        User userOneToOne;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceClassRepository.saveAndFlush(testServiceClass);
            userOneToOne = UserResourceIT.createEntity();
        } else {
            userOneToOne = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userOneToOne);
        em.flush();
        testServiceClass.setUserOneToOne(userOneToOne);
        testServiceClassRepository.saveAndFlush(testServiceClass);
        Long userOneToOneId = userOneToOne.getId();
        // Get all the testServiceClassList where userOneToOne equals to userOneToOneId
        defaultTestServiceClassShouldBeFound("userOneToOneId.equals=" + userOneToOneId);

        // Get all the testServiceClassList where userOneToOne equals to (userOneToOneId + 1)
        defaultTestServiceClassShouldNotBeFound("userOneToOneId.equals=" + (userOneToOneId + 1));
    }

    private void defaultTestServiceClassFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTestServiceClassShouldBeFound(shouldBeFound);
        defaultTestServiceClassShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTestServiceClassShouldBeFound(String filter) throws Exception {
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testServiceClass.getId().intValue())));

        // Check, that the count call also returns 1
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTestServiceClassShouldNotBeFound(String filter) throws Exception {
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTestServiceClassMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTestServiceClass() throws Exception {
        // Get the testServiceClass
        restTestServiceClassMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestServiceClass() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceClass
        TestServiceClass updatedTestServiceClass = testServiceClassRepository.findById(testServiceClass.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestServiceClass are not directly saved in db
        em.detach(updatedTestServiceClass);

        restTestServiceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestServiceClass.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestServiceClass))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestServiceClassToMatchAllProperties(updatedTestServiceClass);
    }

    @Test
    @Transactional
    void putNonExistingTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testServiceClass.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testServiceClass))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testServiceClass))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceClass)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestServiceClassWithPatch() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceClass using partial update
        TestServiceClass partialUpdatedTestServiceClass = new TestServiceClass();
        partialUpdatedTestServiceClass.setId(testServiceClass.getId());

        restTestServiceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestServiceClass.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestServiceClass))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceClass in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestServiceClassUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestServiceClass, testServiceClass),
            getPersistedTestServiceClass(testServiceClass)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestServiceClassWithPatch() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceClass using partial update
        TestServiceClass partialUpdatedTestServiceClass = new TestServiceClass();
        partialUpdatedTestServiceClass.setId(testServiceClass.getId());

        restTestServiceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestServiceClass.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestServiceClass))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceClass in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestServiceClassUpdatableFieldsEquals(
            partialUpdatedTestServiceClass,
            getPersistedTestServiceClass(partialUpdatedTestServiceClass)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testServiceClass.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testServiceClass))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testServiceClass))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestServiceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceClass.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceClassMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testServiceClass)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestServiceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestServiceClass() throws Exception {
        // Initialize the database
        insertedTestServiceClass = testServiceClassRepository.saveAndFlush(testServiceClass);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testServiceClass
        restTestServiceClassMockMvc
            .perform(delete(ENTITY_API_URL_ID, testServiceClass.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testServiceClassRepository.count();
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

    protected TestServiceClass getPersistedTestServiceClass(TestServiceClass testServiceClass) {
        return testServiceClassRepository.findById(testServiceClass.getId()).orElseThrow();
    }

    protected void assertPersistedTestServiceClassToMatchAllProperties(TestServiceClass expectedTestServiceClass) {
        assertTestServiceClassAllPropertiesEquals(expectedTestServiceClass, getPersistedTestServiceClass(expectedTestServiceClass));
    }

    protected void assertPersistedTestServiceClassToMatchUpdatableProperties(TestServiceClass expectedTestServiceClass) {
        assertTestServiceClassAllUpdatablePropertiesEquals(
            expectedTestServiceClass,
            getPersistedTestServiceClass(expectedTestServiceClass)
        );
    }
}
