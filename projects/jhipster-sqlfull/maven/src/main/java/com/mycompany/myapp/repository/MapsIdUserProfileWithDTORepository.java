package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MapsIdUserProfileWithDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MapsIdUserProfileWithDTO entity.
 */
@Repository
public interface MapsIdUserProfileWithDTORepository extends JpaRepository<MapsIdUserProfileWithDTO, Long> {
    default Optional<MapsIdUserProfileWithDTO> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MapsIdUserProfileWithDTO> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MapsIdUserProfileWithDTO> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select mapsIdUserProfileWithDTO from MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO left join fetch mapsIdUserProfileWithDTO.user",
        countQuery = "select count(mapsIdUserProfileWithDTO) from MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO"
    )
    Page<MapsIdUserProfileWithDTO> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select mapsIdUserProfileWithDTO from MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO left join fetch mapsIdUserProfileWithDTO.user"
    )
    List<MapsIdUserProfileWithDTO> findAllWithToOneRelationships();

    @Query(
        "select mapsIdUserProfileWithDTO from MapsIdUserProfileWithDTO mapsIdUserProfileWithDTO left join fetch mapsIdUserProfileWithDTO.user where mapsIdUserProfileWithDTO.id =:id"
    )
    Optional<MapsIdUserProfileWithDTO> findOneWithToOneRelationships(@Param("id") Long id);
}
