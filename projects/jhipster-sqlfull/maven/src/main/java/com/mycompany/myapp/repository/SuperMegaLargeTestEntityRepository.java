package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SuperMegaLargeTestEntity entity.
 *
 * When extending this class, extend SuperMegaLargeTestEntityRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface SuperMegaLargeTestEntityRepository
    extends SuperMegaLargeTestEntityRepositoryWithBagRelationships, JpaRepository<SuperMegaLargeTestEntity, Long>
{
    @Query(
        "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity where superMegaLargeTestEntity.superMegaLargeUserOneToMany.login = ?#{authentication.name}"
    )
    List<SuperMegaLargeTestEntity> findBySuperMegaLargeUserOneToManyIsCurrentUser();

    default Optional<SuperMegaLargeTestEntity> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<SuperMegaLargeTestEntity> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<SuperMegaLargeTestEntity> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToMany left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToOne",
        countQuery = "select count(superMegaLargeTestEntity) from SuperMegaLargeTestEntity superMegaLargeTestEntity"
    )
    Page<SuperMegaLargeTestEntity> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToMany left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToOne"
    )
    List<SuperMegaLargeTestEntity> findAllWithToOneRelationships();

    @Query(
        "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToMany left join fetch superMegaLargeTestEntity.superMegaLargeUserOneToOne where superMegaLargeTestEntity.id =:id"
    )
    Optional<SuperMegaLargeTestEntity> findOneWithToOneRelationships(@Param("id") Long id);
}
