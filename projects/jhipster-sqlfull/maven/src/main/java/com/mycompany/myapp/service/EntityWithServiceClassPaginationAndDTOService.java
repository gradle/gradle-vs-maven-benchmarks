package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceClassPaginationAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithServiceClassPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceClassPaginationAndDTOMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTO}.
 */
@Service
@Transactional
public class EntityWithServiceClassPaginationAndDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceClassPaginationAndDTOService.class);

    private final EntityWithServiceClassPaginationAndDTORepository entityWithServiceClassPaginationAndDTORepository;

    private final EntityWithServiceClassPaginationAndDTOMapper entityWithServiceClassPaginationAndDTOMapper;

    public EntityWithServiceClassPaginationAndDTOService(
        EntityWithServiceClassPaginationAndDTORepository entityWithServiceClassPaginationAndDTORepository,
        EntityWithServiceClassPaginationAndDTOMapper entityWithServiceClassPaginationAndDTOMapper
    ) {
        this.entityWithServiceClassPaginationAndDTORepository = entityWithServiceClassPaginationAndDTORepository;
        this.entityWithServiceClassPaginationAndDTOMapper = entityWithServiceClassPaginationAndDTOMapper;
    }

    /**
     * Save a entityWithServiceClassPaginationAndDTO.
     *
     * @param entityWithServiceClassPaginationAndDTODTO the entity to save.
     * @return the persisted entity.
     */
    public EntityWithServiceClassPaginationAndDTODTO save(
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO
    ) {
        LOG.debug("Request to save EntityWithServiceClassPaginationAndDTO : {}", entityWithServiceClassPaginationAndDTODTO);
        EntityWithServiceClassPaginationAndDTO entityWithServiceClassPaginationAndDTO =
            entityWithServiceClassPaginationAndDTOMapper.toEntity(entityWithServiceClassPaginationAndDTODTO);
        entityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.save(
            entityWithServiceClassPaginationAndDTO
        );
        return entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);
    }

    /**
     * Update a entityWithServiceClassPaginationAndDTO.
     *
     * @param entityWithServiceClassPaginationAndDTODTO the entity to save.
     * @return the persisted entity.
     */
    public EntityWithServiceClassPaginationAndDTODTO update(
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO
    ) {
        LOG.debug("Request to update EntityWithServiceClassPaginationAndDTO : {}", entityWithServiceClassPaginationAndDTODTO);
        EntityWithServiceClassPaginationAndDTO entityWithServiceClassPaginationAndDTO =
            entityWithServiceClassPaginationAndDTOMapper.toEntity(entityWithServiceClassPaginationAndDTODTO);
        entityWithServiceClassPaginationAndDTO = entityWithServiceClassPaginationAndDTORepository.save(
            entityWithServiceClassPaginationAndDTO
        );
        return entityWithServiceClassPaginationAndDTOMapper.toDto(entityWithServiceClassPaginationAndDTO);
    }

    /**
     * Partially update a entityWithServiceClassPaginationAndDTO.
     *
     * @param entityWithServiceClassPaginationAndDTODTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<EntityWithServiceClassPaginationAndDTODTO> partialUpdate(
        EntityWithServiceClassPaginationAndDTODTO entityWithServiceClassPaginationAndDTODTO
    ) {
        LOG.debug("Request to partially update EntityWithServiceClassPaginationAndDTO : {}", entityWithServiceClassPaginationAndDTODTO);

        return entityWithServiceClassPaginationAndDTORepository
            .findById(entityWithServiceClassPaginationAndDTODTO.getId())
            .map(existingEntityWithServiceClassPaginationAndDTO -> {
                entityWithServiceClassPaginationAndDTOMapper.partialUpdate(
                    existingEntityWithServiceClassPaginationAndDTO,
                    entityWithServiceClassPaginationAndDTODTO
                );

                return existingEntityWithServiceClassPaginationAndDTO;
            })
            .map(entityWithServiceClassPaginationAndDTORepository::save)
            .map(entityWithServiceClassPaginationAndDTOMapper::toDto);
    }

    /**
     * Get all the entityWithServiceClassPaginationAndDTOS.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<EntityWithServiceClassPaginationAndDTODTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EntityWithServiceClassPaginationAndDTOS");
        return entityWithServiceClassPaginationAndDTORepository.findAll(pageable).map(entityWithServiceClassPaginationAndDTOMapper::toDto);
    }

    /**
     * Get one entityWithServiceClassPaginationAndDTO by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<EntityWithServiceClassPaginationAndDTODTO> findOne(Long id) {
        LOG.debug("Request to get EntityWithServiceClassPaginationAndDTO : {}", id);
        return entityWithServiceClassPaginationAndDTORepository.findById(id).map(entityWithServiceClassPaginationAndDTOMapper::toDto);
    }

    /**
     * Delete the entityWithServiceClassPaginationAndDTO by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete EntityWithServiceClassPaginationAndDTO : {}", id);
        entityWithServiceClassPaginationAndDTORepository.deleteById(id);
    }
}
