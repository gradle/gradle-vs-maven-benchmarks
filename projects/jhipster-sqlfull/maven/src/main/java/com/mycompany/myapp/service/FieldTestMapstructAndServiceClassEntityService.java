package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.FieldTestMapstructAndServiceClassEntity;
import com.mycompany.myapp.repository.FieldTestMapstructAndServiceClassEntityRepository;
import com.mycompany.myapp.service.dto.FieldTestMapstructAndServiceClassEntityDTO;
import com.mycompany.myapp.service.mapper.FieldTestMapstructAndServiceClassEntityMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.FieldTestMapstructAndServiceClassEntity}.
 */
@Service
@Transactional
public class FieldTestMapstructAndServiceClassEntityService {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestMapstructAndServiceClassEntityService.class);

    private final FieldTestMapstructAndServiceClassEntityRepository fieldTestMapstructAndServiceClassEntityRepository;

    private final FieldTestMapstructAndServiceClassEntityMapper fieldTestMapstructAndServiceClassEntityMapper;

    public FieldTestMapstructAndServiceClassEntityService(
        FieldTestMapstructAndServiceClassEntityRepository fieldTestMapstructAndServiceClassEntityRepository,
        FieldTestMapstructAndServiceClassEntityMapper fieldTestMapstructAndServiceClassEntityMapper
    ) {
        this.fieldTestMapstructAndServiceClassEntityRepository = fieldTestMapstructAndServiceClassEntityRepository;
        this.fieldTestMapstructAndServiceClassEntityMapper = fieldTestMapstructAndServiceClassEntityMapper;
    }

    /**
     * Save a fieldTestMapstructAndServiceClassEntity.
     *
     * @param fieldTestMapstructAndServiceClassEntityDTO the entity to save.
     * @return the persisted entity.
     */
    public FieldTestMapstructAndServiceClassEntityDTO save(
        FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) {
        LOG.debug("Request to save FieldTestMapstructAndServiceClassEntity : {}", fieldTestMapstructAndServiceClassEntityDTO);
        FieldTestMapstructAndServiceClassEntity fieldTestMapstructAndServiceClassEntity =
            fieldTestMapstructAndServiceClassEntityMapper.toEntity(fieldTestMapstructAndServiceClassEntityDTO);
        fieldTestMapstructAndServiceClassEntity = fieldTestMapstructAndServiceClassEntityRepository.save(
            fieldTestMapstructAndServiceClassEntity
        );
        return fieldTestMapstructAndServiceClassEntityMapper.toDto(fieldTestMapstructAndServiceClassEntity);
    }

    /**
     * Update a fieldTestMapstructAndServiceClassEntity.
     *
     * @param fieldTestMapstructAndServiceClassEntityDTO the entity to save.
     * @return the persisted entity.
     */
    public FieldTestMapstructAndServiceClassEntityDTO update(
        FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) {
        LOG.debug("Request to update FieldTestMapstructAndServiceClassEntity : {}", fieldTestMapstructAndServiceClassEntityDTO);
        FieldTestMapstructAndServiceClassEntity fieldTestMapstructAndServiceClassEntity =
            fieldTestMapstructAndServiceClassEntityMapper.toEntity(fieldTestMapstructAndServiceClassEntityDTO);
        fieldTestMapstructAndServiceClassEntity = fieldTestMapstructAndServiceClassEntityRepository.save(
            fieldTestMapstructAndServiceClassEntity
        );
        return fieldTestMapstructAndServiceClassEntityMapper.toDto(fieldTestMapstructAndServiceClassEntity);
    }

    /**
     * Partially update a fieldTestMapstructAndServiceClassEntity.
     *
     * @param fieldTestMapstructAndServiceClassEntityDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<FieldTestMapstructAndServiceClassEntityDTO> partialUpdate(
        FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) {
        LOG.debug("Request to partially update FieldTestMapstructAndServiceClassEntity : {}", fieldTestMapstructAndServiceClassEntityDTO);

        return fieldTestMapstructAndServiceClassEntityRepository
            .findById(fieldTestMapstructAndServiceClassEntityDTO.getId())
            .map(existingFieldTestMapstructAndServiceClassEntity -> {
                fieldTestMapstructAndServiceClassEntityMapper.partialUpdate(
                    existingFieldTestMapstructAndServiceClassEntity,
                    fieldTestMapstructAndServiceClassEntityDTO
                );

                return existingFieldTestMapstructAndServiceClassEntity;
            })
            .map(fieldTestMapstructAndServiceClassEntityRepository::save)
            .map(fieldTestMapstructAndServiceClassEntityMapper::toDto);
    }

    /**
     * Get all the fieldTestMapstructAndServiceClassEntities.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FieldTestMapstructAndServiceClassEntityDTO> findAll() {
        LOG.debug("Request to get all FieldTestMapstructAndServiceClassEntities");
        return fieldTestMapstructAndServiceClassEntityRepository
            .findAll()
            .stream()
            .map(fieldTestMapstructAndServiceClassEntityMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one fieldTestMapstructAndServiceClassEntity by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<FieldTestMapstructAndServiceClassEntityDTO> findOne(Long id) {
        LOG.debug("Request to get FieldTestMapstructAndServiceClassEntity : {}", id);
        return fieldTestMapstructAndServiceClassEntityRepository.findById(id).map(fieldTestMapstructAndServiceClassEntityMapper::toDto);
    }

    /**
     * Delete the fieldTestMapstructAndServiceClassEntity by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete FieldTestMapstructAndServiceClassEntity : {}", id);
        fieldTestMapstructAndServiceClassEntityRepository.deleteById(id);
    }
}
