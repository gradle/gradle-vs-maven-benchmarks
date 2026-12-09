package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdParentEntityWithDTO;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdParentEntityWithDTO entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MapsIdParentEntityWithDTORepository extends JpaRepository<MapsIdParentEntityWithDTO, Long> {}
