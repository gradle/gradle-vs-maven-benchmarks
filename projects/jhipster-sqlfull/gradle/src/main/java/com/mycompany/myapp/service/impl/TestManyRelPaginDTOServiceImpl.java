package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.TestManyRelPaginDTO;
import com.mycompany.myapp.repository.TestManyRelPaginDTORepository;
import com.mycompany.myapp.service.TestManyRelPaginDTOService;
import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
import com.mycompany.myapp.service.mapper.TestManyRelPaginDTOMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.TestManyRelPaginDTO}.
 */
@Service
@Transactional
public class TestManyRelPaginDTOServiceImpl implements TestManyRelPaginDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(TestManyRelPaginDTOServiceImpl.class);

    private final TestManyRelPaginDTORepository testManyRelPaginDTORepository;

    private final TestManyRelPaginDTOMapper testManyRelPaginDTOMapper;

    public TestManyRelPaginDTOServiceImpl(
        TestManyRelPaginDTORepository testManyRelPaginDTORepository,
        TestManyRelPaginDTOMapper testManyRelPaginDTOMapper
    ) {
        this.testManyRelPaginDTORepository = testManyRelPaginDTORepository;
        this.testManyRelPaginDTOMapper = testManyRelPaginDTOMapper;
    }

    @Override
    public TestManyRelPaginDTODTO save(TestManyRelPaginDTODTO testManyRelPaginDTODTO) {
        LOG.debug("Request to save TestManyRelPaginDTO : {}", testManyRelPaginDTODTO);
        TestManyRelPaginDTO testManyRelPaginDTO = testManyRelPaginDTOMapper.toEntity(testManyRelPaginDTODTO);
        testManyRelPaginDTO = testManyRelPaginDTORepository.save(testManyRelPaginDTO);
        return testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);
    }

    @Override
    public TestManyRelPaginDTODTO update(TestManyRelPaginDTODTO testManyRelPaginDTODTO) {
        LOG.debug("Request to update TestManyRelPaginDTO : {}", testManyRelPaginDTODTO);
        TestManyRelPaginDTO testManyRelPaginDTO = testManyRelPaginDTOMapper.toEntity(testManyRelPaginDTODTO);
        testManyRelPaginDTO = testManyRelPaginDTORepository.save(testManyRelPaginDTO);
        return testManyRelPaginDTOMapper.toDto(testManyRelPaginDTO);
    }

    @Override
    public Optional<TestManyRelPaginDTODTO> partialUpdate(TestManyRelPaginDTODTO testManyRelPaginDTODTO) {
        LOG.debug("Request to partially update TestManyRelPaginDTO : {}", testManyRelPaginDTODTO);

        return testManyRelPaginDTORepository
            .findById(testManyRelPaginDTODTO.getId())
            .map(existingTestManyRelPaginDTO -> {
                testManyRelPaginDTOMapper.partialUpdate(existingTestManyRelPaginDTO, testManyRelPaginDTODTO);

                return existingTestManyRelPaginDTO;
            })
            .map(testManyRelPaginDTORepository::save)
            .map(testManyRelPaginDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TestManyRelPaginDTODTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all TestManyRelPaginDTOS");
        return testManyRelPaginDTORepository.findAll(pageable).map(testManyRelPaginDTOMapper::toDto);
    }

    public Page<TestManyRelPaginDTODTO> findAllWithEagerRelationships(Pageable pageable) {
        return testManyRelPaginDTORepository.findAllWithEagerRelationships(pageable).map(testManyRelPaginDTOMapper::toDto);
    }

    /**
     *  Get all the testManyRelPaginDTOS where BackTestMapstructOwnerOneToOne is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<TestManyRelPaginDTODTO> findAllWhereBackTestMapstructOwnerOneToOneIsNull() {
        LOG.debug("Request to get all testManyRelPaginDTOS where BackTestMapstructOwnerOneToOne is null");
        return StreamSupport.stream(testManyRelPaginDTORepository.findAll().spliterator(), false)
            .filter(testManyRelPaginDTO -> testManyRelPaginDTO.getBackTestMapstructOwnerOneToOne() == null)
            .map(testManyRelPaginDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TestManyRelPaginDTODTO> findOne(Long id) {
        LOG.debug("Request to get TestManyRelPaginDTO : {}", id);
        return testManyRelPaginDTORepository.findOneWithEagerRelationships(id).map(testManyRelPaginDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TestManyRelPaginDTO : {}", id);
        testManyRelPaginDTORepository.deleteById(id);
    }
}
