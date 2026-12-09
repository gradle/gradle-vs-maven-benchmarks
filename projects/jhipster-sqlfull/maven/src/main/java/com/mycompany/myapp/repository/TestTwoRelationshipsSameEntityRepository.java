package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestTwoRelationshipsSameEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestTwoRelationshipsSameEntity entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TestTwoRelationshipsSameEntityRepository extends JpaRepository<TestTwoRelationshipsSameEntity, Long> {}
