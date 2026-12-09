package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdGrandchildEntityWithDTO entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MapsIdGrandchildEntityWithDTORepository extends JpaRepository<MapsIdGrandchildEntityWithDTO, Long> {}
