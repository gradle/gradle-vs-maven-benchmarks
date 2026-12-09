package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.EntityWithServiceImplAndDTO;
import com.mycompany.myapp.repository.EntityWithServiceImplAndDTORepository;
import com.mycompany.myapp.service.EntityWithServiceImplAndDTOService;
import com.mycompany.myapp.service.dto.EntityWithServiceImplAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithServiceImplAndDTOMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplAndDTO}.
 */
@Service
@Transactional
public class EntityWithServiceImplAndDTOServiceImpl implements EntityWithServiceImplAndDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplAndDTOServiceImpl.class);

    private final EntityWithServiceImplAndDTORepository entityWithServiceImplAndDTORepository;

    private final EntityWithServiceImplAndDTOMapper entityWithServiceImplAndDTOMapper;

    public EntityWithServiceImplAndDTOServiceImpl(
        EntityWithServiceImplAndDTORepository entityWithServiceImplAndDTORepository,
        EntityWithServiceImplAndDTOMapper entityWithServiceImplAndDTOMapper
    ) {
        this.entityWithServiceImplAndDTORepository = entityWithServiceImplAndDTORepository;
        this.entityWithServiceImplAndDTOMapper = entityWithServiceImplAndDTOMapper;
    }

    @Override
    public EntityWithServiceImplAndDTODTO save(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO) {
        LOG.debug("Request to save EntityWithServiceImplAndDTO : {}", entityWithServiceImplAndDTODTO);
        EntityWithServiceImplAndDTO entityWithServiceImplAndDTO = entityWithServiceImplAndDTOMapper.toEntity(
            entityWithServiceImplAndDTODTO
        );
        entityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.save(entityWithServiceImplAndDTO);
        return entityWithServiceImplAndDTOMapper.toDto(entityWithServiceImplAndDTO);
    }

    @Override
    public EntityWithServiceImplAndDTODTO update(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO) {
        LOG.debug("Request to update EntityWithServiceImplAndDTO : {}", entityWithServiceImplAndDTODTO);
        EntityWithServiceImplAndDTO entityWithServiceImplAndDTO = entityWithServiceImplAndDTOMapper.toEntity(
            entityWithServiceImplAndDTODTO
        );
        entityWithServiceImplAndDTO = entityWithServiceImplAndDTORepository.save(entityWithServiceImplAndDTO);
        return entityWithServiceImplAndDTOMapper.toDto(entityWithServiceImplAndDTO);
    }

    @Override
    public Optional<EntityWithServiceImplAndDTODTO> partialUpdate(EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO) {
        LOG.debug("Request to partially update EntityWithServiceImplAndDTO : {}", entityWithServiceImplAndDTODTO);

        return entityWithServiceImplAndDTORepository
            .findById(entityWithServiceImplAndDTODTO.getId())
            .map(existingEntityWithServiceImplAndDTO -> {
                entityWithServiceImplAndDTOMapper.partialUpdate(existingEntityWithServiceImplAndDTO, entityWithServiceImplAndDTODTO);

                return existingEntityWithServiceImplAndDTO;
            })
            .map(entityWithServiceImplAndDTORepository::save)
            .map(entityWithServiceImplAndDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EntityWithServiceImplAndDTODTO> findAll() {
        LOG.debug("Request to get all EntityWithServiceImplAndDTOS");
        return entityWithServiceImplAndDTORepository
            .findAll()
            .stream()
            .map(entityWithServiceImplAndDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EntityWithServiceImplAndDTODTO> findOne(Long id) {
        LOG.debug("Request to get EntityWithServiceImplAndDTO : {}", id);
        return entityWithServiceImplAndDTORepository.findById(id).map(entityWithServiceImplAndDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EntityWithServiceImplAndDTO : {}", id);
        entityWithServiceImplAndDTORepository.deleteById(id);
    }
}
