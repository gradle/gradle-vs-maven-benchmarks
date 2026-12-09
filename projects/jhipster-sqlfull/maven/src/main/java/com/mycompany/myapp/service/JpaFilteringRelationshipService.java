package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.repository.JpaFilteringRelationshipRepository;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringRelationshipMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.JpaFilteringRelationship}.
 */
@Service
@Transactional
public class JpaFilteringRelationshipService {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringRelationshipService.class);

    private final JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository;

    private final JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper;

    public JpaFilteringRelationshipService(
        JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository,
        JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper
    ) {
        this.jpaFilteringRelationshipRepository = jpaFilteringRelationshipRepository;
        this.jpaFilteringRelationshipMapper = jpaFilteringRelationshipMapper;
    }

    /**
     * Save a jpaFilteringRelationship.
     *
     * @param jpaFilteringRelationshipDTO the entity to save.
     * @return the persisted entity.
     */
    public JpaFilteringRelationshipDTO save(JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO) {
        LOG.debug("Request to save JpaFilteringRelationship : {}", jpaFilteringRelationshipDTO);
        JpaFilteringRelationship jpaFilteringRelationship = jpaFilteringRelationshipMapper.toEntity(jpaFilteringRelationshipDTO);
        jpaFilteringRelationship = jpaFilteringRelationshipRepository.save(jpaFilteringRelationship);
        return jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);
    }

    /**
     * Update a jpaFilteringRelationship.
     *
     * @param jpaFilteringRelationshipDTO the entity to save.
     * @return the persisted entity.
     */
    public JpaFilteringRelationshipDTO update(JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO) {
        LOG.debug("Request to update JpaFilteringRelationship : {}", jpaFilteringRelationshipDTO);
        JpaFilteringRelationship jpaFilteringRelationship = jpaFilteringRelationshipMapper.toEntity(jpaFilteringRelationshipDTO);
        jpaFilteringRelationship = jpaFilteringRelationshipRepository.save(jpaFilteringRelationship);
        return jpaFilteringRelationshipMapper.toDto(jpaFilteringRelationship);
    }

    /**
     * Partially update a jpaFilteringRelationship.
     *
     * @param jpaFilteringRelationshipDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JpaFilteringRelationshipDTO> partialUpdate(JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO) {
        LOG.debug("Request to partially update JpaFilteringRelationship : {}", jpaFilteringRelationshipDTO);

        return jpaFilteringRelationshipRepository
            .findById(jpaFilteringRelationshipDTO.getId())
            .map(existingJpaFilteringRelationship -> {
                jpaFilteringRelationshipMapper.partialUpdate(existingJpaFilteringRelationship, jpaFilteringRelationshipDTO);

                return existingJpaFilteringRelationship;
            })
            .map(jpaFilteringRelationshipRepository::save)
            .map(jpaFilteringRelationshipMapper::toDto);
    }

    /**
     * Get all the jpaFilteringRelationships with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<JpaFilteringRelationshipDTO> findAllWithEagerRelationships(Pageable pageable) {
        return jpaFilteringRelationshipRepository.findAllWithEagerRelationships(pageable).map(jpaFilteringRelationshipMapper::toDto);
    }

    /**
     * Get one jpaFilteringRelationship by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JpaFilteringRelationshipDTO> findOne(Long id) {
        LOG.debug("Request to get JpaFilteringRelationship : {}", id);
        return jpaFilteringRelationshipRepository.findOneWithEagerRelationships(id).map(jpaFilteringRelationshipMapper::toDto);
    }

    /**
     * Delete the jpaFilteringRelationship by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JpaFilteringRelationship : {}", id);
        jpaFilteringRelationshipRepository.deleteById(id);
    }
}
