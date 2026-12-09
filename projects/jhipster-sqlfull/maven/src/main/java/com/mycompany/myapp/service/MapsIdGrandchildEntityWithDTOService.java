package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MapsIdGrandchildEntityWithDTODTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO}.
 */
public interface MapsIdGrandchildEntityWithDTOService {
    /**
     * Save a mapsIdGrandchildEntityWithDTO.
     *
     * @param mapsIdGrandchildEntityWithDTODTO the entity to save.
     * @return the persisted entity.
     */
    MapsIdGrandchildEntityWithDTODTO save(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO);

    /**
     * Updates a mapsIdGrandchildEntityWithDTO.
     *
     * @param mapsIdGrandchildEntityWithDTODTO the entity to update.
     * @return the persisted entity.
     */
    MapsIdGrandchildEntityWithDTODTO update(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO);

    /**
     * Partially updates a mapsIdGrandchildEntityWithDTO.
     *
     * @param mapsIdGrandchildEntityWithDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapsIdGrandchildEntityWithDTODTO> partialUpdate(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO);

    /**
     * Get all the mapsIdGrandchildEntityWithDTOS.
     *
     * @return the list of entities.
     */
    List<MapsIdGrandchildEntityWithDTODTO> findAll();

    /**
     * Get the "id" mapsIdGrandchildEntityWithDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapsIdGrandchildEntityWithDTODTO> findOne(Long id);

    /**
     * Delete the "id" mapsIdGrandchildEntityWithDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
