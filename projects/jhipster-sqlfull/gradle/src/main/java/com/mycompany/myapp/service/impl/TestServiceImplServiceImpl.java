package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.TestServiceImpl;
import com.mycompany.myapp.repository.TestServiceImplRepository;
import com.mycompany.myapp.service.TestServiceImplService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.TestServiceImpl}.
 */
@Service
@Transactional
public class TestServiceImplServiceImpl implements TestServiceImplService {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceImplServiceImpl.class);

    private final TestServiceImplRepository testServiceImplRepository;

    public TestServiceImplServiceImpl(TestServiceImplRepository testServiceImplRepository) {
        this.testServiceImplRepository = testServiceImplRepository;
    }

    @Override
    public TestServiceImpl save(TestServiceImpl testServiceImpl) {
        LOG.debug("Request to save TestServiceImpl : {}", testServiceImpl);
        return testServiceImplRepository.save(testServiceImpl);
    }

    @Override
    public TestServiceImpl update(TestServiceImpl testServiceImpl) {
        LOG.debug("Request to update TestServiceImpl : {}", testServiceImpl);
        return testServiceImplRepository.save(testServiceImpl);
    }

    @Override
    public Optional<TestServiceImpl> partialUpdate(TestServiceImpl testServiceImpl) {
        LOG.debug("Request to partially update TestServiceImpl : {}", testServiceImpl);

        return testServiceImplRepository.findById(testServiceImpl.getId()).map(testServiceImplRepository::save);
    }

    public List<TestServiceImpl> findAllWithEagerRelationships() {
        return testServiceImplRepository.findAllWithEagerRelationships();
    }

    /**
     *  Get all the testServiceImpls where TestOneToOne is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<TestServiceImpl> findAllWhereTestOneToOneIsNull() {
        LOG.debug("Request to get all testServiceImpls where TestOneToOne is null");
        return StreamSupport.stream(testServiceImplRepository.findAll().spliterator(), false)
            .filter(testServiceImpl -> testServiceImpl.getTestOneToOne() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TestServiceImpl> findOne(Long id) {
        LOG.debug("Request to get TestServiceImpl : {}", id);
        return testServiceImplRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TestServiceImpl : {}", id);
        testServiceImplRepository.deleteById(id);
    }
}
