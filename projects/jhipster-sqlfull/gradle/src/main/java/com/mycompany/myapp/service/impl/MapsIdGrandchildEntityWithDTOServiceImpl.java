package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithDTORepository;
import com.mycompany.myapp.repository.MapsIdGrandchildEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdGrandchildEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdGrandchildEntityWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdGrandchildEntityWithDTOMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO}.
 */
@Service
@Transactional
public class MapsIdGrandchildEntityWithDTOServiceImpl implements MapsIdGrandchildEntityWithDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdGrandchildEntityWithDTOServiceImpl.class);

    private final MapsIdGrandchildEntityWithDTORepository mapsIdGrandchildEntityWithDTORepository;

    private final MapsIdGrandchildEntityWithDTOMapper mapsIdGrandchildEntityWithDTOMapper;

    private final MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository;

    public MapsIdGrandchildEntityWithDTOServiceImpl(
        MapsIdGrandchildEntityWithDTORepository mapsIdGrandchildEntityWithDTORepository,
        MapsIdGrandchildEntityWithDTOMapper mapsIdGrandchildEntityWithDTOMapper,
        MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository
    ) {
        this.mapsIdGrandchildEntityWithDTORepository = mapsIdGrandchildEntityWithDTORepository;
        this.mapsIdGrandchildEntityWithDTOMapper = mapsIdGrandchildEntityWithDTOMapper;
        this.mapsIdChildEntityWithDTORepository = mapsIdChildEntityWithDTORepository;
    }

    @Override
    public MapsIdGrandchildEntityWithDTODTO save(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO) {
        LOG.debug("Request to save MapsIdGrandchildEntityWithDTO : {}", mapsIdGrandchildEntityWithDTODTO);
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTOMapper.toEntity(
            mapsIdGrandchildEntityWithDTODTO
        );
        Long mapsIdChildEntityWithDTOId = mapsIdGrandchildEntityWithDTO.getMapsIdChildEntityWithDTO().getId();
        mapsIdChildEntityWithDTORepository
            .findById(mapsIdChildEntityWithDTOId)
            .ifPresent(mapsIdGrandchildEntityWithDTO::mapsIdChildEntityWithDTO);
        mapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.save(mapsIdGrandchildEntityWithDTO);
        return mapsIdGrandchildEntityWithDTOMapper.toDto(mapsIdGrandchildEntityWithDTO);
    }

    @Override
    public MapsIdGrandchildEntityWithDTODTO update(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO) {
        LOG.debug("Request to update MapsIdGrandchildEntityWithDTO : {}", mapsIdGrandchildEntityWithDTODTO);
        MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTOMapper.toEntity(
            mapsIdGrandchildEntityWithDTODTO
        );
        mapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTORepository.save(mapsIdGrandchildEntityWithDTO);
        return mapsIdGrandchildEntityWithDTOMapper.toDto(mapsIdGrandchildEntityWithDTO);
    }

    @Override
    public Optional<MapsIdGrandchildEntityWithDTODTO> partialUpdate(MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO) {
        LOG.debug("Request to partially update MapsIdGrandchildEntityWithDTO : {}", mapsIdGrandchildEntityWithDTODTO);

        return mapsIdGrandchildEntityWithDTORepository
            .findById(mapsIdGrandchildEntityWithDTODTO.getId())
            .map(existingMapsIdGrandchildEntityWithDTO -> {
                mapsIdGrandchildEntityWithDTOMapper.partialUpdate(existingMapsIdGrandchildEntityWithDTO, mapsIdGrandchildEntityWithDTODTO);

                return existingMapsIdGrandchildEntityWithDTO;
            })
            .map(mapsIdGrandchildEntityWithDTORepository::save)
            .map(mapsIdGrandchildEntityWithDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapsIdGrandchildEntityWithDTODTO> findAll() {
        LOG.debug("Request to get all MapsIdGrandchildEntityWithDTOS");
        return mapsIdGrandchildEntityWithDTORepository
            .findAll()
            .stream()
            .map(mapsIdGrandchildEntityWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapsIdGrandchildEntityWithDTODTO> findOne(Long id) {
        LOG.debug("Request to get MapsIdGrandchildEntityWithDTO : {}", id);
        return mapsIdGrandchildEntityWithDTORepository.findById(id).map(mapsIdGrandchildEntityWithDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MapsIdGrandchildEntityWithDTO : {}", id);
        mapsIdGrandchildEntityWithDTORepository.deleteById(id);
    }
}
