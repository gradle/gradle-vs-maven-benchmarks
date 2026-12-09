package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithDTORepository;
import com.mycompany.myapp.repository.MapsIdParentEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdChildEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdChildEntityWithDTOMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MapsIdChildEntityWithDTO}.
 */
@Service
@Transactional
public class MapsIdChildEntityWithDTOServiceImpl implements MapsIdChildEntityWithDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdChildEntityWithDTOServiceImpl.class);

    private final MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository;

    private final MapsIdChildEntityWithDTOMapper mapsIdChildEntityWithDTOMapper;

    private final MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository;

    public MapsIdChildEntityWithDTOServiceImpl(
        MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository,
        MapsIdChildEntityWithDTOMapper mapsIdChildEntityWithDTOMapper,
        MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository
    ) {
        this.mapsIdChildEntityWithDTORepository = mapsIdChildEntityWithDTORepository;
        this.mapsIdChildEntityWithDTOMapper = mapsIdChildEntityWithDTOMapper;
        this.mapsIdParentEntityWithDTORepository = mapsIdParentEntityWithDTORepository;
    }

    @Override
    public MapsIdChildEntityWithDTODTO save(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO) {
        LOG.debug("Request to save MapsIdChildEntityWithDTO : {}", mapsIdChildEntityWithDTODTO);
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTOMapper.toEntity(mapsIdChildEntityWithDTODTO);
        Long mapsIdParentEntityWithDTOId = mapsIdChildEntityWithDTO.getMapsIdParentEntityWithDTO().getId();
        mapsIdParentEntityWithDTORepository
            .findById(mapsIdParentEntityWithDTOId)
            .ifPresent(mapsIdChildEntityWithDTO::mapsIdParentEntityWithDTO);
        mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.save(mapsIdChildEntityWithDTO);
        return mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);
    }

    @Override
    public MapsIdChildEntityWithDTODTO update(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO) {
        LOG.debug("Request to update MapsIdChildEntityWithDTO : {}", mapsIdChildEntityWithDTODTO);
        MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTOMapper.toEntity(mapsIdChildEntityWithDTODTO);
        mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTORepository.save(mapsIdChildEntityWithDTO);
        return mapsIdChildEntityWithDTOMapper.toDto(mapsIdChildEntityWithDTO);
    }

    @Override
    public Optional<MapsIdChildEntityWithDTODTO> partialUpdate(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO) {
        LOG.debug("Request to partially update MapsIdChildEntityWithDTO : {}", mapsIdChildEntityWithDTODTO);

        return mapsIdChildEntityWithDTORepository
            .findById(mapsIdChildEntityWithDTODTO.getId())
            .map(existingMapsIdChildEntityWithDTO -> {
                mapsIdChildEntityWithDTOMapper.partialUpdate(existingMapsIdChildEntityWithDTO, mapsIdChildEntityWithDTODTO);

                return existingMapsIdChildEntityWithDTO;
            })
            .map(mapsIdChildEntityWithDTORepository::save)
            .map(mapsIdChildEntityWithDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapsIdChildEntityWithDTODTO> findAll() {
        LOG.debug("Request to get all MapsIdChildEntityWithDTOS");
        return mapsIdChildEntityWithDTORepository
            .findAll()
            .stream()
            .map(mapsIdChildEntityWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the mapsIdChildEntityWithDTOS where MapsIdGrandchildEntityWithDTO is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<MapsIdChildEntityWithDTODTO> findAllWhereMapsIdGrandchildEntityWithDTOIsNull() {
        LOG.debug("Request to get all mapsIdChildEntityWithDTOS where MapsIdGrandchildEntityWithDTO is null");
        return StreamSupport.stream(mapsIdChildEntityWithDTORepository.findAll().spliterator(), false)
            .filter(mapsIdChildEntityWithDTO -> mapsIdChildEntityWithDTO.getMapsIdGrandchildEntityWithDTO() == null)
            .map(mapsIdChildEntityWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapsIdChildEntityWithDTODTO> findOne(Long id) {
        LOG.debug("Request to get MapsIdChildEntityWithDTO : {}", id);
        return mapsIdChildEntityWithDTORepository.findById(id).map(mapsIdChildEntityWithDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MapsIdChildEntityWithDTO : {}", id);
        mapsIdChildEntityWithDTORepository.deleteById(id);
    }
}
