package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.EntityWithServiceImplAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceImplAndPaginationRepository;
import com.mycompany.myapp.service.EntityWithServiceImplAndPaginationService;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplAndPagination}.
 */
@Service
@Transactional
public class EntityWithServiceImplAndPaginationServiceImpl implements EntityWithServiceImplAndPaginationService {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplAndPaginationServiceImpl.class);

    private final EntityWithServiceImplAndPaginationRepository entityWithServiceImplAndPaginationRepository;

    public EntityWithServiceImplAndPaginationServiceImpl(
        EntityWithServiceImplAndPaginationRepository entityWithServiceImplAndPaginationRepository
    ) {
        this.entityWithServiceImplAndPaginationRepository = entityWithServiceImplAndPaginationRepository;
    }

    @Override
    public EntityWithServiceImplAndPagination save(EntityWithServiceImplAndPagination entityWithServiceImplAndPagination) {
        LOG.debug("Request to save EntityWithServiceImplAndPagination : {}", entityWithServiceImplAndPagination);
        return entityWithServiceImplAndPaginationRepository.save(entityWithServiceImplAndPagination);
    }

    @Override
    public EntityWithServiceImplAndPagination update(EntityWithServiceImplAndPagination entityWithServiceImplAndPagination) {
        LOG.debug("Request to update EntityWithServiceImplAndPagination : {}", entityWithServiceImplAndPagination);
        return entityWithServiceImplAndPaginationRepository.save(entityWithServiceImplAndPagination);
    }

    @Override
    public Optional<EntityWithServiceImplAndPagination> partialUpdate(
        EntityWithServiceImplAndPagination entityWithServiceImplAndPagination
    ) {
        LOG.debug("Request to partially update EntityWithServiceImplAndPagination : {}", entityWithServiceImplAndPagination);

        return entityWithServiceImplAndPaginationRepository
            .findById(entityWithServiceImplAndPagination.getId())
            .map(existingEntityWithServiceImplAndPagination -> {
                updateIfPresent(existingEntityWithServiceImplAndPagination::setHugo, entityWithServiceImplAndPagination.getHugo());

                return existingEntityWithServiceImplAndPagination;
            })
            .map(entityWithServiceImplAndPaginationRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EntityWithServiceImplAndPagination> findAll(Pageable pageable) {
        LOG.debug("Request to get all EntityWithServiceImplAndPaginations");
        return entityWithServiceImplAndPaginationRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EntityWithServiceImplAndPagination> findOne(Long id) {
        LOG.debug("Request to get EntityWithServiceImplAndPagination : {}", id);
        return entityWithServiceImplAndPaginationRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EntityWithServiceImplAndPagination : {}", id);
        entityWithServiceImplAndPaginationRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
