package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.TestServiceClass;
import com.mycompany.myapp.repository.TestServiceClassRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.TestServiceClass}.
 */
@Service
@Transactional
public class TestServiceClassService {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceClassService.class);

    private final TestServiceClassRepository testServiceClassRepository;

    public TestServiceClassService(TestServiceClassRepository testServiceClassRepository) {
        this.testServiceClassRepository = testServiceClassRepository;
    }

    /**
     * Save a testServiceClass.
     *
     * @param testServiceClass the entity to save.
     * @return the persisted entity.
     */
    public TestServiceClass save(TestServiceClass testServiceClass) {
        LOG.debug("Request to save TestServiceClass : {}", testServiceClass);
        return testServiceClassRepository.save(testServiceClass);
    }

    /**
     * Update a testServiceClass.
     *
     * @param testServiceClass the entity to save.
     * @return the persisted entity.
     */
    public TestServiceClass update(TestServiceClass testServiceClass) {
        LOG.debug("Request to update TestServiceClass : {}", testServiceClass);
        return testServiceClassRepository.save(testServiceClass);
    }

    /**
     * Partially update a testServiceClass.
     *
     * @param testServiceClass the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TestServiceClass> partialUpdate(TestServiceClass testServiceClass) {
        LOG.debug("Request to partially update TestServiceClass : {}", testServiceClass);

        return testServiceClassRepository.findById(testServiceClass.getId()).map(testServiceClassRepository::save);
    }

    /**
     * Get all the testServiceClasses with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public List<TestServiceClass> findAllWithEagerRelationships() {
        return testServiceClassRepository.findAllWithEagerRelationships();
    }

    /**
     *  Get all the testServiceClasses where TestOneToOne is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<TestServiceClass> findAllWhereTestOneToOneIsNull() {
        LOG.debug("Request to get all testServiceClasses where TestOneToOne is null");
        return StreamSupport.stream(testServiceClassRepository.findAll().spliterator(), false)
            .filter(testServiceClass -> testServiceClass.getTestOneToOne() == null)
            .toList();
    }

    /**
     * Get one testServiceClass by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TestServiceClass> findOne(Long id) {
        LOG.debug("Request to get TestServiceClass : {}", id);
        return testServiceClassRepository.findOneWithEagerRelationships(id);
    }

    /**
     * Delete the testServiceClass by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TestServiceClass : {}", id);
        testServiceClassRepository.deleteById(id);
    }
}
