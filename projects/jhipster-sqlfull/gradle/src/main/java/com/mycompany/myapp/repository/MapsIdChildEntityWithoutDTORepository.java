package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdChildEntityWithoutDTO entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MapsIdChildEntityWithoutDTORepository extends JpaRepository<MapsIdChildEntityWithoutDTO, Long> {}
