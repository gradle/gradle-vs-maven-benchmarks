package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.repository.JpaFilteringOtherSideRepository;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringOtherSideMapper;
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
 * Service Implementation for managing {@link com.mycompany.myapp.domain.JpaFilteringOtherSide}.
 */
@Service
@Transactional
public class JpaFilteringOtherSideService {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringOtherSideService.class);

    private final JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository;

    private final JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper;

    public JpaFilteringOtherSideService(
        JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository,
        JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper
    ) {
        this.jpaFilteringOtherSideRepository = jpaFilteringOtherSideRepository;
        this.jpaFilteringOtherSideMapper = jpaFilteringOtherSideMapper;
    }

    /**
     * Save a jpaFilteringOtherSide.
     *
     * @param jpaFilteringOtherSideDTO the entity to save.
     * @return the persisted entity.
     */
    public JpaFilteringOtherSideDTO save(JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO) {
        LOG.debug("Request to save JpaFilteringOtherSide : {}", jpaFilteringOtherSideDTO);
        JpaFilteringOtherSide jpaFilteringOtherSide = jpaFilteringOtherSideMapper.toEntity(jpaFilteringOtherSideDTO);
        jpaFilteringOtherSide = jpaFilteringOtherSideRepository.save(jpaFilteringOtherSide);
        return jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);
    }

    /**
     * Update a jpaFilteringOtherSide.
     *
     * @param jpaFilteringOtherSideDTO the entity to save.
     * @return the persisted entity.
     */
    public JpaFilteringOtherSideDTO update(JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO) {
        LOG.debug("Request to update JpaFilteringOtherSide : {}", jpaFilteringOtherSideDTO);
        JpaFilteringOtherSide jpaFilteringOtherSide = jpaFilteringOtherSideMapper.toEntity(jpaFilteringOtherSideDTO);
        jpaFilteringOtherSide = jpaFilteringOtherSideRepository.save(jpaFilteringOtherSide);
        return jpaFilteringOtherSideMapper.toDto(jpaFilteringOtherSide);
    }

    /**
     * Partially update a jpaFilteringOtherSide.
     *
     * @param jpaFilteringOtherSideDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JpaFilteringOtherSideDTO> partialUpdate(JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO) {
        LOG.debug("Request to partially update JpaFilteringOtherSide : {}", jpaFilteringOtherSideDTO);

        return jpaFilteringOtherSideRepository
            .findById(jpaFilteringOtherSideDTO.getId())
            .map(existingJpaFilteringOtherSide -> {
                jpaFilteringOtherSideMapper.partialUpdate(existingJpaFilteringOtherSide, jpaFilteringOtherSideDTO);

                return existingJpaFilteringOtherSide;
            })
            .map(jpaFilteringOtherSideRepository::save)
            .map(jpaFilteringOtherSideMapper::toDto);
    }

    /**
     *  Get all the jpaFilteringOtherSides where RequiredOneToOneOtherSide is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JpaFilteringOtherSideDTO> findAllWhereRequiredOneToOneOtherSideIsNull() {
        LOG.debug("Request to get all jpaFilteringOtherSides where RequiredOneToOneOtherSide is null");
        return StreamSupport.stream(jpaFilteringOtherSideRepository.findAll().spliterator(), false)
            .filter(jpaFilteringOtherSide -> jpaFilteringOtherSide.getRequiredOneToOneOtherSide() == null)
            .map(jpaFilteringOtherSideMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the jpaFilteringOtherSides where OneToOneOtherSide is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JpaFilteringOtherSideDTO> findAllWhereOneToOneOtherSideIsNull() {
        LOG.debug("Request to get all jpaFilteringOtherSides where OneToOneOtherSide is null");
        return StreamSupport.stream(jpaFilteringOtherSideRepository.findAll().spliterator(), false)
            .filter(jpaFilteringOtherSide -> jpaFilteringOtherSide.getOneToOneOtherSide() == null)
            .map(jpaFilteringOtherSideMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one jpaFilteringOtherSide by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JpaFilteringOtherSideDTO> findOne(Long id) {
        LOG.debug("Request to get JpaFilteringOtherSide : {}", id);
        return jpaFilteringOtherSideRepository.findById(id).map(jpaFilteringOtherSideMapper::toDto);
    }

    /**
     * Delete the jpaFilteringOtherSide by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JpaFilteringOtherSide : {}", id);
        jpaFilteringOtherSideRepository.deleteById(id);
    }
}
