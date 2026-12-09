package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceImpl;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestServiceImpl entity.
 *
 * When extending this class, extend TestServiceImplRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestServiceImplRepository
    extends TestServiceImplRepositoryWithBagRelationships, JpaRepository<TestServiceImpl, Long>, JpaSpecificationExecutor<TestServiceImpl>
{
    @Query(
        "select testServiceImpl from TestServiceImpl testServiceImpl where testServiceImpl.userOneToMany.login = ?#{authentication.name}"
    )
    List<TestServiceImpl> findByUserOneToManyIsCurrentUser();

    default Optional<TestServiceImpl> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestServiceImpl> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestServiceImpl> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testServiceImpl from TestServiceImpl testServiceImpl left join fetch testServiceImpl.userOneToMany left join fetch testServiceImpl.userOneToOne",
        countQuery = "select count(testServiceImpl) from TestServiceImpl testServiceImpl"
    )
    Page<TestServiceImpl> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testServiceImpl from TestServiceImpl testServiceImpl left join fetch testServiceImpl.userOneToMany left join fetch testServiceImpl.userOneToOne"
    )
    List<TestServiceImpl> findAllWithToOneRelationships();

    @Query(
        "select testServiceImpl from TestServiceImpl testServiceImpl left join fetch testServiceImpl.userOneToMany left join fetch testServiceImpl.userOneToOne where testServiceImpl.id =:id"
    )
    Optional<TestServiceImpl> findOneWithToOneRelationships(@Param("id") Long id);
}
