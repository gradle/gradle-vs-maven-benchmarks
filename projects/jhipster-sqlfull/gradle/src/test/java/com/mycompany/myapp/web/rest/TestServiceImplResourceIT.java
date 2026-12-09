package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TestServiceImplAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TestManyToMany;
import com.mycompany.myapp.domain.TestServiceImpl;
import com.mycompany.myapp.domain.User;
import com.mycompany.myapp.repository.TestServiceImplRepository;
import com.mycompany.myapp.repository.UserRepository;
import com.mycompany.myapp.service.TestServiceImplService;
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
 * Integration tests for the {@link TestServiceImplResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TestServiceImplResourceIT {

    private static final String ENTITY_API_URL = "/api/test-service-impls";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TestServiceImplRepository testServiceImplRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TestServiceImplRepository testServiceImplRepositoryMock;

    @Mock
    private TestServiceImplService testServiceImplServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestServiceImplMockMvc;

    private TestServiceImpl testServiceImpl;

    private TestServiceImpl insertedTestServiceImpl;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestServiceImpl createEntity() {
        return new TestServiceImpl();
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestServiceImpl createUpdatedEntity() {
        return new TestServiceImpl();
    }

    @BeforeEach
    void initTest() {
        testServiceImpl = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTestServiceImpl != null) {
            testServiceImplRepository.delete(insertedTestServiceImpl);
            insertedTestServiceImpl = null;
        }
    }

    @Test
    @Transactional
    void createTestServiceImpl() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TestServiceImpl
        var returnedTestServiceImpl = om.readValue(
            restTestServiceImplMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceImpl)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TestServiceImpl.class
        );

        // Validate the TestServiceImpl in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertTestServiceImplUpdatableFieldsEquals(returnedTestServiceImpl, getPersistedTestServiceImpl(returnedTestServiceImpl));

        insertedTestServiceImpl = returnedTestServiceImpl;
    }

    @Test
    @Transactional
    void createTestServiceImplWithExistingId() throws Exception {
        // Create the TestServiceImpl with an existing ID
        testServiceImpl.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestServiceImplMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceImpl)))
            .andExpect(status().isBadRequest());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestServiceImpls() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        // Get all the testServiceImplList
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testServiceImpl.getId().intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestServiceImplsWithEagerRelationshipsIsEnabled() throws Exception {
        when(testServiceImplServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestServiceImplMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(testServiceImplServiceMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTestServiceImplsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(testServiceImplServiceMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restTestServiceImplMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(testServiceImplRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTestServiceImpl() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        // Get the testServiceImpl
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL_ID, testServiceImpl.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(testServiceImpl.getId().intValue()));
    }

    @Test
    @Transactional
    void getTestServiceImplsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        Long id = testServiceImpl.getId();

        defaultTestServiceImplFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTestServiceImplFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTestServiceImplFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTestServiceImplsByTestManyToManyIsEqualToSomething() throws Exception {
        TestManyToMany testManyToMany;
        if (TestUtil.findAll(em, TestManyToMany.class).isEmpty()) {
            testServiceImplRepository.saveAndFlush(testServiceImpl);
            testManyToMany = TestManyToManyResourceIT.createEntity();
        } else {
            testManyToMany = TestUtil.findAll(em, TestManyToMany.class).getFirst();
        }
        em.persist(testManyToMany);
        em.flush();
        testServiceImpl.addTestManyToMany(testManyToMany);
        testServiceImplRepository.saveAndFlush(testServiceImpl);
        Long testManyToManyId = testManyToMany.getId();
        // Get all the testServiceImplList where testManyToMany equals to testManyToManyId
        defaultTestServiceImplShouldBeFound("testManyToManyId.equals=" + testManyToManyId);

        // Get all the testServiceImplList where testManyToMany equals to (testManyToManyId + 1)
        defaultTestServiceImplShouldNotBeFound("testManyToManyId.equals=" + (testManyToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceImplsByUserOneToManyIsEqualToSomething() throws Exception {
        User userOneToMany;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceImplRepository.saveAndFlush(testServiceImpl);
            userOneToMany = UserResourceIT.createEntity();
        } else {
            userOneToMany = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userOneToMany);
        em.flush();
        testServiceImpl.setUserOneToMany(userOneToMany);
        testServiceImplRepository.saveAndFlush(testServiceImpl);
        Long userOneToManyId = userOneToMany.getId();
        // Get all the testServiceImplList where userOneToMany equals to userOneToManyId
        defaultTestServiceImplShouldBeFound("userOneToManyId.equals=" + userOneToManyId);

        // Get all the testServiceImplList where userOneToMany equals to (userOneToManyId + 1)
        defaultTestServiceImplShouldNotBeFound("userOneToManyId.equals=" + (userOneToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceImplsByUserManyToManyIsEqualToSomething() throws Exception {
        User userManyToMany;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceImplRepository.saveAndFlush(testServiceImpl);
            userManyToMany = UserResourceIT.createEntity();
        } else {
            userManyToMany = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userManyToMany);
        em.flush();
        testServiceImpl.addUserManyToMany(userManyToMany);
        testServiceImplRepository.saveAndFlush(testServiceImpl);
        Long userManyToManyId = userManyToMany.getId();
        // Get all the testServiceImplList where userManyToMany equals to userManyToManyId
        defaultTestServiceImplShouldBeFound("userManyToManyId.equals=" + userManyToManyId);

        // Get all the testServiceImplList where userManyToMany equals to (userManyToManyId + 1)
        defaultTestServiceImplShouldNotBeFound("userManyToManyId.equals=" + (userManyToManyId + 1));
    }

    @Test
    @Transactional
    void getAllTestServiceImplsByUserOneToOneIsEqualToSomething() throws Exception {
        User userOneToOne;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            testServiceImplRepository.saveAndFlush(testServiceImpl);
            userOneToOne = UserResourceIT.createEntity();
        } else {
            userOneToOne = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(userOneToOne);
        em.flush();
        testServiceImpl.setUserOneToOne(userOneToOne);
        testServiceImplRepository.saveAndFlush(testServiceImpl);
        Long userOneToOneId = userOneToOne.getId();
        // Get all the testServiceImplList where userOneToOne equals to userOneToOneId
        defaultTestServiceImplShouldBeFound("userOneToOneId.equals=" + userOneToOneId);

        // Get all the testServiceImplList where userOneToOne equals to (userOneToOneId + 1)
        defaultTestServiceImplShouldNotBeFound("userOneToOneId.equals=" + (userOneToOneId + 1));
    }

    private void defaultTestServiceImplFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTestServiceImplShouldBeFound(shouldBeFound);
        defaultTestServiceImplShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTestServiceImplShouldBeFound(String filter) throws Exception {
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(testServiceImpl.getId().intValue())));

        // Check, that the count call also returns 1
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTestServiceImplShouldNotBeFound(String filter) throws Exception {
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTestServiceImplMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTestServiceImpl() throws Exception {
        // Get the testServiceImpl
        restTestServiceImplMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTestServiceImpl() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceImpl
        TestServiceImpl updatedTestServiceImpl = testServiceImplRepository.findById(testServiceImpl.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestServiceImpl are not directly saved in db
        em.detach(updatedTestServiceImpl);

        restTestServiceImplMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedTestServiceImpl.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedTestServiceImpl))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTestServiceImplToMatchAllProperties(updatedTestServiceImpl);
    }

    @Test
    @Transactional
    void putNonExistingTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testServiceImpl.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testServiceImpl))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(testServiceImpl))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(testServiceImpl)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestServiceImplWithPatch() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceImpl using partial update
        TestServiceImpl partialUpdatedTestServiceImpl = new TestServiceImpl();
        partialUpdatedTestServiceImpl.setId(testServiceImpl.getId());

        restTestServiceImplMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestServiceImpl.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestServiceImpl))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceImpl in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestServiceImplUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTestServiceImpl, testServiceImpl),
            getPersistedTestServiceImpl(testServiceImpl)
        );
    }

    @Test
    @Transactional
    void fullUpdateTestServiceImplWithPatch() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the testServiceImpl using partial update
        TestServiceImpl partialUpdatedTestServiceImpl = new TestServiceImpl();
        partialUpdatedTestServiceImpl.setId(testServiceImpl.getId());

        restTestServiceImplMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestServiceImpl.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTestServiceImpl))
            )
            .andExpect(status().isOk());

        // Validate the TestServiceImpl in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTestServiceImplUpdatableFieldsEquals(
            partialUpdatedTestServiceImpl,
            getPersistedTestServiceImpl(partialUpdatedTestServiceImpl)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, testServiceImpl.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testServiceImpl))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(testServiceImpl))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestServiceImpl() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        testServiceImpl.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestServiceImplMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(testServiceImpl)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestServiceImpl in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestServiceImpl() throws Exception {
        // Initialize the database
        insertedTestServiceImpl = testServiceImplRepository.saveAndFlush(testServiceImpl);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the testServiceImpl
        restTestServiceImplMockMvc
            .perform(delete(ENTITY_API_URL_ID, testServiceImpl.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return testServiceImplRepository.count();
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

    protected TestServiceImpl getPersistedTestServiceImpl(TestServiceImpl testServiceImpl) {
        return testServiceImplRepository.findById(testServiceImpl.getId()).orElseThrow();
    }

    protected void assertPersistedTestServiceImplToMatchAllProperties(TestServiceImpl expectedTestServiceImpl) {
        assertTestServiceImplAllPropertiesEquals(expectedTestServiceImpl, getPersistedTestServiceImpl(expectedTestServiceImpl));
    }

    protected void assertPersistedTestServiceImplToMatchUpdatableProperties(TestServiceImpl expectedTestServiceImpl) {
        assertTestServiceImplAllUpdatablePropertiesEquals(expectedTestServiceImpl, getPersistedTestServiceImpl(expectedTestServiceImpl));
    }
}
