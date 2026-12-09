package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceClass;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestServiceClass entity.
 *
 * When extending this class, extend TestServiceClassRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestServiceClassRepository
    extends
        TestServiceClassRepositoryWithBagRelationships,
        JpaRepository<TestServiceClass, Long>,
        JpaSpecificationExecutor<TestServiceClass>
{
    @Query(
        "select testServiceClass from TestServiceClass testServiceClass where testServiceClass.userOneToMany.login = ?#{authentication.name}"
    )
    List<TestServiceClass> findByUserOneToManyIsCurrentUser();

    default Optional<TestServiceClass> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestServiceClass> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestServiceClass> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testServiceClass from TestServiceClass testServiceClass left join fetch testServiceClass.userOneToMany left join fetch testServiceClass.userOneToOne",
        countQuery = "select count(testServiceClass) from TestServiceClass testServiceClass"
    )
    Page<TestServiceClass> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testServiceClass from TestServiceClass testServiceClass left join fetch testServiceClass.userOneToMany left join fetch testServiceClass.userOneToOne"
    )
    List<TestServiceClass> findAllWithToOneRelationships();

    @Query(
        "select testServiceClass from TestServiceClass testServiceClass left join fetch testServiceClass.userOneToMany left join fetch testServiceClass.userOneToOne where testServiceClass.id =:id"
    )
    Optional<TestServiceClass> findOneWithToOneRelationships(@Param("id") Long id);
}
