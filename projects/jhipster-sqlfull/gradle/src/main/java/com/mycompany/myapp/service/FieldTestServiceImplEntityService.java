package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.FieldTestServiceImplEntity;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.FieldTestServiceImplEntity}.
 */
public interface FieldTestServiceImplEntityService {
    /**
     * Save a fieldTestServiceImplEntity.
     *
     * @param fieldTestServiceImplEntity the entity to save.
     * @return the persisted entity.
     */
    FieldTestServiceImplEntity save(FieldTestServiceImplEntity fieldTestServiceImplEntity);

    /**
     * Updates a fieldTestServiceImplEntity.
     *
     * @param fieldTestServiceImplEntity the entity to update.
     * @return the persisted entity.
     */
    FieldTestServiceImplEntity update(FieldTestServiceImplEntity fieldTestServiceImplEntity);

    /**
     * Partially updates a fieldTestServiceImplEntity.
     *
     * @param fieldTestServiceImplEntity the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FieldTestServiceImplEntity> partialUpdate(FieldTestServiceImplEntity fieldTestServiceImplEntity);

    /**
     * Get all the fieldTestServiceImplEntities.
     *
     * @return the list of entities.
     */
    List<FieldTestServiceImplEntity> findAll();

    /**
     * Get the "id" fieldTestServiceImplEntity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FieldTestServiceImplEntity> findOne(Long id);

    /**
     * Delete the "id" fieldTestServiceImplEntity.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
