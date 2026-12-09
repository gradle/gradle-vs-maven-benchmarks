package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdParentEntityWithoutDTO entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MapsIdParentEntityWithoutDTORepository extends JpaRepository<MapsIdParentEntityWithoutDTO, Long> {}
