package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.FieldTestEnumWithValue;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FieldTestEnumWithValue entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FieldTestEnumWithValueRepository extends JpaRepository<FieldTestEnumWithValue, Long> {}
