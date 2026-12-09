package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.MapsIdParentEntityWithDTO}.
 */
public interface MapsIdParentEntityWithDTOService {
    /**
     * Save a mapsIdParentEntityWithDTO.
     *
     * @param mapsIdParentEntityWithDTODTO the entity to save.
     * @return the persisted entity.
     */
    MapsIdParentEntityWithDTODTO save(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO);

    /**
     * Updates a mapsIdParentEntityWithDTO.
     *
     * @param mapsIdParentEntityWithDTODTO the entity to update.
     * @return the persisted entity.
     */
    MapsIdParentEntityWithDTODTO update(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO);

    /**
     * Partially updates a mapsIdParentEntityWithDTO.
     *
     * @param mapsIdParentEntityWithDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapsIdParentEntityWithDTODTO> partialUpdate(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO);

    /**
     * Get all the mapsIdParentEntityWithDTOS.
     *
     * @return the list of entities.
     */
    List<MapsIdParentEntityWithDTODTO> findAll();

    /**
     * Get all the MapsIdParentEntityWithDTODTO where MapsIdChildEntityWithDTO is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<MapsIdParentEntityWithDTODTO> findAllWhereMapsIdChildEntityWithDTOIsNull();

    /**
     * Get the "id" mapsIdParentEntityWithDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapsIdParentEntityWithDTODTO> findOne(Long id);

    /**
     * Delete the "id" mapsIdParentEntityWithDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
