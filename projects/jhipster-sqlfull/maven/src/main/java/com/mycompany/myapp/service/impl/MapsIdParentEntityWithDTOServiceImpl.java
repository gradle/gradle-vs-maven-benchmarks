package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdParentEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdParentEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdParentEntityWithDTOMapper;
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
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MapsIdParentEntityWithDTO}.
 */
@Service
@Transactional
public class MapsIdParentEntityWithDTOServiceImpl implements MapsIdParentEntityWithDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdParentEntityWithDTOServiceImpl.class);

    private final MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository;

    private final MapsIdParentEntityWithDTOMapper mapsIdParentEntityWithDTOMapper;

    public MapsIdParentEntityWithDTOServiceImpl(
        MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository,
        MapsIdParentEntityWithDTOMapper mapsIdParentEntityWithDTOMapper
    ) {
        this.mapsIdParentEntityWithDTORepository = mapsIdParentEntityWithDTORepository;
        this.mapsIdParentEntityWithDTOMapper = mapsIdParentEntityWithDTOMapper;
    }

    @Override
    public MapsIdParentEntityWithDTODTO save(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO) {
        LOG.debug("Request to save MapsIdParentEntityWithDTO : {}", mapsIdParentEntityWithDTODTO);
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTOMapper.toEntity(mapsIdParentEntityWithDTODTO);
        mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.save(mapsIdParentEntityWithDTO);
        return mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);
    }

    @Override
    public MapsIdParentEntityWithDTODTO update(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO) {
        LOG.debug("Request to update MapsIdParentEntityWithDTO : {}", mapsIdParentEntityWithDTODTO);
        MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTOMapper.toEntity(mapsIdParentEntityWithDTODTO);
        mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTORepository.save(mapsIdParentEntityWithDTO);
        return mapsIdParentEntityWithDTOMapper.toDto(mapsIdParentEntityWithDTO);
    }

    @Override
    public Optional<MapsIdParentEntityWithDTODTO> partialUpdate(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO) {
        LOG.debug("Request to partially update MapsIdParentEntityWithDTO : {}", mapsIdParentEntityWithDTODTO);

        return mapsIdParentEntityWithDTORepository
            .findById(mapsIdParentEntityWithDTODTO.getId())
            .map(existingMapsIdParentEntityWithDTO -> {
                mapsIdParentEntityWithDTOMapper.partialUpdate(existingMapsIdParentEntityWithDTO, mapsIdParentEntityWithDTODTO);

                return existingMapsIdParentEntityWithDTO;
            })
            .map(mapsIdParentEntityWithDTORepository::save)
            .map(mapsIdParentEntityWithDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapsIdParentEntityWithDTODTO> findAll() {
        LOG.debug("Request to get all MapsIdParentEntityWithDTOS");
        return mapsIdParentEntityWithDTORepository
            .findAll()
            .stream()
            .map(mapsIdParentEntityWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the mapsIdParentEntityWithDTOS where MapsIdChildEntityWithDTO is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<MapsIdParentEntityWithDTODTO> findAllWhereMapsIdChildEntityWithDTOIsNull() {
        LOG.debug("Request to get all mapsIdParentEntityWithDTOS where MapsIdChildEntityWithDTO is null");
        return StreamSupport.stream(mapsIdParentEntityWithDTORepository.findAll().spliterator(), false)
            .filter(mapsIdParentEntityWithDTO -> mapsIdParentEntityWithDTO.getMapsIdChildEntityWithDTO() == null)
            .map(mapsIdParentEntityWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapsIdParentEntityWithDTODTO> findOne(Long id) {
        LOG.debug("Request to get MapsIdParentEntityWithDTO : {}", id);
        return mapsIdParentEntityWithDTORepository.findById(id).map(mapsIdParentEntityWithDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MapsIdParentEntityWithDTO : {}", id);
        mapsIdParentEntityWithDTORepository.deleteById(id);
    }
}
