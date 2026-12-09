package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JpaFilteringOtherSide entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JpaFilteringOtherSideRepository
    extends JpaRepository<JpaFilteringOtherSide, Long>, JpaSpecificationExecutor<JpaFilteringOtherSide> {}
