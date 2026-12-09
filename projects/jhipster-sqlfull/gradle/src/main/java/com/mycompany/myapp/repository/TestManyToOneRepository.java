package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyToOne;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestManyToOne entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TestManyToOneRepository extends JpaRepository<TestManyToOne, Long> {}
