package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdChildEntityWithDTO;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdChildEntityWithDTO entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MapsIdChildEntityWithDTORepository extends JpaRepository<MapsIdChildEntityWithDTO, Long> {}
