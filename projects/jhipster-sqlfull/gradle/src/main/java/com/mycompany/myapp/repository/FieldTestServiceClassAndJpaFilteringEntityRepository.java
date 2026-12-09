package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FieldTestServiceClassAndJpaFilteringEntity entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FieldTestServiceClassAndJpaFilteringEntityRepository
    extends
        JpaRepository<FieldTestServiceClassAndJpaFilteringEntity, Long>,
        JpaSpecificationExecutor<FieldTestServiceClassAndJpaFilteringEntity> {}
