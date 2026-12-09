package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.MapsIdChildEntityWithDTO}.
 */
public interface MapsIdChildEntityWithDTOService {
    /**
     * Save a mapsIdChildEntityWithDTO.
     *
     * @param mapsIdChildEntityWithDTODTO the entity to save.
     * @return the persisted entity.
     */
    MapsIdChildEntityWithDTODTO save(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO);

    /**
     * Updates a mapsIdChildEntityWithDTO.
     *
     * @param mapsIdChildEntityWithDTODTO the entity to update.
     * @return the persisted entity.
     */
    MapsIdChildEntityWithDTODTO update(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO);

    /**
     * Partially updates a mapsIdChildEntityWithDTO.
     *
     * @param mapsIdChildEntityWithDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapsIdChildEntityWithDTODTO> partialUpdate(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO);

    /**
     * Get all the mapsIdChildEntityWithDTOS.
     *
     * @return the list of entities.
     */
    List<MapsIdChildEntityWithDTODTO> findAll();

    /**
     * Get all the MapsIdChildEntityWithDTODTO where MapsIdGrandchildEntityWithDTO is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<MapsIdChildEntityWithDTODTO> findAllWhereMapsIdGrandchildEntityWithDTOIsNull();

    /**
     * Get the "id" mapsIdChildEntityWithDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapsIdChildEntityWithDTODTO> findOne(Long id);

    /**
     * Delete the "id" mapsIdChildEntityWithDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
