package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceImplPaginationAndDTORepository;
import com.mycompany.myapp.service.EntityWithServiceImplPaginationAndDTOService;
import com.mycompany.myapp.service.dto.EntityWithServiceImplPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceImplPaginationAndDTOMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO}.
 */
@Service
@Transactional
public class EntityWithServiceImplPaginationAndDTOServiceImpl implements EntityWithServiceImplPaginationAndDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplPaginationAndDTOServiceImpl.class);

    private final EntityWithServiceImplPaginationAndDTORepository entityWithServiceImplPaginationAndDTORepository;

    private final EntityWithServiceImplPaginationAndDTOMapper entityWithServiceImplPaginationAndDTOMapper;

    public EntityWithServiceImplPaginationAndDTOServiceImpl(
        EntityWithServiceImplPaginationAndDTORepository entityWithServiceImplPaginationAndDTORepository,
        EntityWithServiceImplPaginationAndDTOMapper entityWithServiceImplPaginationAndDTOMapper
    ) {
        this.entityWithServiceImplPaginationAndDTORepository = entityWithServiceImplPaginationAndDTORepository;
        this.entityWithServiceImplPaginationAndDTOMapper = entityWithServiceImplPaginationAndDTOMapper;
    }

    @Override
    public EntityWithServiceImplPaginationAndDTODTO save(
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) {
        LOG.debug("Request to save EntityWithServiceImplPaginationAndDTO : {}", entityWithServiceImplPaginationAndDTODTO);
        EntityWithServiceImplPaginationAndDTO entityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTOMapper.toEntity(
            entityWithServiceImplPaginationAndDTODTO
        );
        entityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.save(entityWithServiceImplPaginationAndDTO);
        return entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);
    }

    @Override
    public EntityWithServiceImplPaginationAndDTODTO update(
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) {
        LOG.debug("Request to update EntityWithServiceImplPaginationAndDTO : {}", entityWithServiceImplPaginationAndDTODTO);
        EntityWithServiceImplPaginationAndDTO entityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTOMapper.toEntity(
            entityWithServiceImplPaginationAndDTODTO
        );
        entityWithServiceImplPaginationAndDTO = entityWithServiceImplPaginationAndDTORepository.save(entityWithServiceImplPaginationAndDTO);
        return entityWithServiceImplPaginationAndDTOMapper.toDto(entityWithServiceImplPaginationAndDTO);
    }

    @Override
    public Optional<EntityWithServiceImplPaginationAndDTODTO> partialUpdate(
        EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) {
        LOG.debug("Request to partially update EntityWithServiceImplPaginationAndDTO : {}", entityWithServiceImplPaginationAndDTODTO);

        return entityWithServiceImplPaginationAndDTORepository
            .findById(entityWithServiceImplPaginationAndDTODTO.getId())
            .map(existingEntityWithServiceImplPaginationAndDTO -> {
                entityWithServiceImplPaginationAndDTOMapper.partialUpdate(
                    existingEntityWithServiceImplPaginationAndDTO,
                    entityWithServiceImplPaginationAndDTODTO
                );

                return existingEntityWithServiceImplPaginationAndDTO;
            })
            .map(entityWithServiceImplPaginationAndDTORepository::save)
            .map(entityWithServiceImplPaginationAndDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EntityWithServiceImplPaginationAndDTODTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EntityWithServiceImplPaginationAndDTOS");
        return entityWithServiceImplPaginationAndDTORepository.findAll(pageable).map(entityWithServiceImplPaginationAndDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EntityWithServiceImplPaginationAndDTODTO> findOne(Long id) {
        LOG.debug("Request to get EntityWithServiceImplPaginationAndDTO : {}", id);
        return entityWithServiceImplPaginationAndDTORepository.findById(id).map(entityWithServiceImplPaginationAndDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EntityWithServiceImplPaginationAndDTO : {}", id);
        entityWithServiceImplPaginationAndDTORepository.deleteById(id);
    }
}
