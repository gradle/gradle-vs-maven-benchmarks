package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.EntityWithServiceClassAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceClassAndPaginationRepository;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.EntityWithServiceClassAndPagination}.
 */
@Service
@Transactional
public class EntityWithServiceClassAndPaginationService {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceClassAndPaginationService.class);

    private final EntityWithServiceClassAndPaginationRepository entityWithServiceClassAndPaginationRepository;

    public EntityWithServiceClassAndPaginationService(
        EntityWithServiceClassAndPaginationRepository entityWithServiceClassAndPaginationRepository
    ) {
        this.entityWithServiceClassAndPaginationRepository = entityWithServiceClassAndPaginationRepository;
    }

    /**
     * Save a entityWithServiceClassAndPagination.
     *
     * @param entityWithServiceClassAndPagination the entity to save.
     * @return the persisted entity.
     */
    public EntityWithServiceClassAndPagination save(EntityWithServiceClassAndPagination entityWithServiceClassAndPagination) {
        LOG.debug("Request to save EntityWithServiceClassAndPagination : {}", entityWithServiceClassAndPagination);
        return entityWithServiceClassAndPaginationRepository.save(entityWithServiceClassAndPagination);
    }

    /**
     * Update a entityWithServiceClassAndPagination.
     *
     * @param entityWithServiceClassAndPagination the entity to save.
     * @return the persisted entity.
     */
    public EntityWithServiceClassAndPagination update(EntityWithServiceClassAndPagination entityWithServiceClassAndPagination) {
        LOG.debug("Request to update EntityWithServiceClassAndPagination : {}", entityWithServiceClassAndPagination);
        return entityWithServiceClassAndPaginationRepository.save(entityWithServiceClassAndPagination);
    }

    /**
     * Partially update a entityWithServiceClassAndPagination.
     *
     * @param entityWithServiceClassAndPagination the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<EntityWithServiceClassAndPagination> partialUpdate(
        EntityWithServiceClassAndPagination entityWithServiceClassAndPagination
    ) {
        LOG.debug("Request to partially update EntityWithServiceClassAndPagination : {}", entityWithServiceClassAndPagination);

        return entityWithServiceClassAndPaginationRepository
            .findById(entityWithServiceClassAndPagination.getId())
            .map(existingEntityWithServiceClassAndPagination -> {
                updateIfPresent(existingEntityWithServiceClassAndPagination::setEnzo, entityWithServiceClassAndPagination.getEnzo());

                return existingEntityWithServiceClassAndPagination;
            })
            .map(entityWithServiceClassAndPaginationRepository::save);
    }

    /**
     * Get all the entityWithServiceClassAndPaginations.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<EntityWithServiceClassAndPagination> findAll(Pageable pageable) {
        LOG.debug("Request to get all EntityWithServiceClassAndPaginations");
        return entityWithServiceClassAndPaginationRepository.findAll(pageable);
    }

    /**
     * Get one entityWithServiceClassAndPagination by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<EntityWithServiceClassAndPagination> findOne(Long id) {
        LOG.debug("Request to get EntityWithServiceClassAndPagination : {}", id);
        return entityWithServiceClassAndPaginationRepository.findById(id);
    }

    /**
     * Delete the entityWithServiceClassAndPagination by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete EntityWithServiceClassAndPagination : {}", id);
        entityWithServiceClassAndPaginationRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
