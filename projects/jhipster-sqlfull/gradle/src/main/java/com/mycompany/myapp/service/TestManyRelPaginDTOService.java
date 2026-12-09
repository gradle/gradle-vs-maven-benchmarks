package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.TestManyRelPaginDTO}.
 */
public interface TestManyRelPaginDTOService {
    /**
     * Save a testManyRelPaginDTO.
     *
     * @param testManyRelPaginDTODTO the entity to save.
     * @return the persisted entity.
     */
    TestManyRelPaginDTODTO save(TestManyRelPaginDTODTO testManyRelPaginDTODTO);

    /**
     * Updates a testManyRelPaginDTO.
     *
     * @param testManyRelPaginDTODTO the entity to update.
     * @return the persisted entity.
     */
    TestManyRelPaginDTODTO update(TestManyRelPaginDTODTO testManyRelPaginDTODTO);

    /**
     * Partially updates a testManyRelPaginDTO.
     *
     * @param testManyRelPaginDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TestManyRelPaginDTODTO> partialUpdate(TestManyRelPaginDTODTO testManyRelPaginDTODTO);

    /**
     * Get all the testManyRelPaginDTOS.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TestManyRelPaginDTODTO> findAll(Pageable pageable);

    /**
     * Get all the TestManyRelPaginDTODTO where BackTestMapstructOwnerOneToOne is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<TestManyRelPaginDTODTO> findAllWhereBackTestMapstructOwnerOneToOneIsNull();

    /**
     * Get all the testManyRelPaginDTOS with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TestManyRelPaginDTODTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" testManyRelPaginDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TestManyRelPaginDTODTO> findOne(Long id);

    /**
     * Delete the "id" testManyRelPaginDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
