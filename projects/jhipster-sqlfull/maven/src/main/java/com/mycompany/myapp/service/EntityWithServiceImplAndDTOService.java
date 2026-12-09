package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.EntityWithServiceImplAndDTODTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplAndDTO}.
 */
public interface EntityWithServiceImplAndDTOService {
    /**
     * Save a entityWithServiceImplAndDTO.
     *
     * @param entityWithServiceImplAndDTODTO the entity to save.
     * @return the persisted entity.
     */
    EntityWithServiceImplAndDTODTO save(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO);

    /**
     * Updates a entityWithServiceImplAndDTO.
     *
     * @param entityWithServiceImplAndDTODTO the entity to update.
     * @return the persisted entity.
     */
    EntityWithServiceImplAndDTODTO update(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO);

    /**
     * Partially updates a entityWithServiceImplAndDTO.
     *
     * @param entityWithServiceImplAndDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<EntityWithServiceImplAndDTODTO> partialUpdate(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO);

    /**
     * Get all the entityWithServiceImplAndDTOS.
     *
     * @return the list of entities.
     */
    List<EntityWithServiceImplAndDTODTO> findAll();

    /**
     * Get the "id" entityWithServiceImplAndDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<EntityWithServiceImplAndDTODTO> findOne(Long id);

    /**
     * Delete the "id" entityWithServiceImplAndDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
