package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.TestServiceImpl;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.TestServiceImpl}.
 */
public interface TestServiceImplService {
    /**
     * Save a testServiceImpl.
     *
     * @param testServiceImpl the entity to save.
     * @return the persisted entity.
     */
    TestServiceImpl save(TestServiceImpl testServiceImpl);

    /**
     * Updates a testServiceImpl.
     *
     * @param testServiceImpl the entity to update.
     * @return the persisted entity.
     */
    TestServiceImpl update(TestServiceImpl testServiceImpl);

    /**
     * Partially updates a testServiceImpl.
     *
     * @param testServiceImpl the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TestServiceImpl> partialUpdate(TestServiceImpl testServiceImpl);

    /**
     * Get all the TestServiceImpl where TestOneToOne is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<TestServiceImpl> findAllWhereTestOneToOneIsNull();

    /**
     * Get all the testServiceImpls with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<TestServiceImpl> findAllWithEagerRelationships();

    /**
     * Get the "id" testServiceImpl.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TestServiceImpl> findOne(Long id);

    /**
     * Delete the "id" testServiceImpl.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
