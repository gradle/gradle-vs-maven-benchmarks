package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.MapsIdUserProfileWithDTO;
import com.mycompany.myapp.repository.MapsIdUserProfileWithDTORepository;
import com.mycompany.myapp.repository.UserRepository;
import com.mycompany.myapp.service.MapsIdUserProfileWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdUserProfileWithDTODTO;
import com.mycompany.myapp.service.mapper.MapsIdUserProfileWithDTOMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MapsIdUserProfileWithDTO}.
 */
@Service
@Transactional
public class MapsIdUserProfileWithDTOServiceImpl implements MapsIdUserProfileWithDTOService {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdUserProfileWithDTOServiceImpl.class);

    private final MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepository;

    private final MapsIdUserProfileWithDTOMapper mapsIdUserProfileWithDTOMapper;

    private final UserRepository userRepository;

    public MapsIdUserProfileWithDTOServiceImpl(
        MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepository,
        MapsIdUserProfileWithDTOMapper mapsIdUserProfileWithDTOMapper,
        UserRepository userRepository
    ) {
        this.mapsIdUserProfileWithDTORepository = mapsIdUserProfileWithDTORepository;
        this.mapsIdUserProfileWithDTOMapper = mapsIdUserProfileWithDTOMapper;
        this.userRepository = userRepository;
    }

    @Override
    public MapsIdUserProfileWithDTODTO save(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO) {
        LOG.debug("Request to save MapsIdUserProfileWithDTO : {}", mapsIdUserProfileWithDTODTO);
        MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO = mapsIdUserProfileWithDTOMapper.toEntity(mapsIdUserProfileWithDTODTO);
        Long userId = mapsIdUserProfileWithDTO.getUser().getId();
        userRepository.findById(userId).ifPresent(mapsIdUserProfileWithDTO::user);
        mapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.save(mapsIdUserProfileWithDTO);
        return mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);
    }

    @Override
    public MapsIdUserProfileWithDTODTO update(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO) {
        LOG.debug("Request to update MapsIdUserProfileWithDTO : {}", mapsIdUserProfileWithDTODTO);
        MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO = mapsIdUserProfileWithDTOMapper.toEntity(mapsIdUserProfileWithDTODTO);
        mapsIdUserProfileWithDTO = mapsIdUserProfileWithDTORepository.save(mapsIdUserProfileWithDTO);
        return mapsIdUserProfileWithDTOMapper.toDto(mapsIdUserProfileWithDTO);
    }

    @Override
    public Optional<MapsIdUserProfileWithDTODTO> partialUpdate(MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO) {
        LOG.debug("Request to partially update MapsIdUserProfileWithDTO : {}", mapsIdUserProfileWithDTODTO);

        return mapsIdUserProfileWithDTORepository
            .findById(mapsIdUserProfileWithDTODTO.getId())
            .map(existingMapsIdUserProfileWithDTO -> {
                mapsIdUserProfileWithDTOMapper.partialUpdate(existingMapsIdUserProfileWithDTO, mapsIdUserProfileWithDTODTO);

                return existingMapsIdUserProfileWithDTO;
            })
            .map(mapsIdUserProfileWithDTORepository::save)
            .map(mapsIdUserProfileWithDTOMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapsIdUserProfileWithDTODTO> findAll() {
        LOG.debug("Request to get all MapsIdUserProfileWithDTOS");
        return mapsIdUserProfileWithDTORepository
            .findAll()
            .stream()
            .map(mapsIdUserProfileWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public List<MapsIdUserProfileWithDTODTO> findAllWithEagerRelationships() {
        return mapsIdUserProfileWithDTORepository
            .findAllWithEagerRelationships()
            .stream()
            .map(mapsIdUserProfileWithDTOMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapsIdUserProfileWithDTODTO> findOne(Long id) {
        LOG.debug("Request to get MapsIdUserProfileWithDTO : {}", id);
        return mapsIdUserProfileWithDTORepository.findOneWithEagerRelationships(id).map(mapsIdUserProfileWithDTOMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MapsIdUserProfileWithDTO : {}", id);
        mapsIdUserProfileWithDTORepository.deleteById(id);
    }
}
