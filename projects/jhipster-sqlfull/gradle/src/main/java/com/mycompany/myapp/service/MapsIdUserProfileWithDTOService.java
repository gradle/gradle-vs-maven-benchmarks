package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MapsIdUserProfileWithDTODTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.MapsIdUserProfileWithDTO}.
 */
public interface MapsIdUserProfileWithDTOService {
    /**
     * Save a mapsIdUserProfileWithDTO.
     *
     * @param mapsIdUserProfileWithDTODTO the entity to save.
     * @return the persisted entity.
     */
    MapsIdUserProfileWithDTODTO save(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO);

    /**
     * Updates a mapsIdUserProfileWithDTO.
     *
     * @param mapsIdUserProfileWithDTODTO the entity to update.
     * @return the persisted entity.
     */
    MapsIdUserProfileWithDTODTO update(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO);

    /**
     * Partially updates a mapsIdUserProfileWithDTO.
     *
     * @param mapsIdUserProfileWithDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapsIdUserProfileWithDTODTO> partialUpdate(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO);

    /**
     * Get all the mapsIdUserProfileWithDTOS.
     *
     * @return the list of entities.
     */
    List<MapsIdUserProfileWithDTODTO> findAll();

    /**
     * Get all the mapsIdUserProfileWithDTOS with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<MapsIdUserProfileWithDTODTO> findAllWithEagerRelationships();

    /**
     * Get the "id" mapsIdUserProfileWithDTO.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapsIdUserProfileWithDTODTO> findOne(Long id);

    /**
     * Delete the "id" mapsIdUserProfileWithDTO.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
