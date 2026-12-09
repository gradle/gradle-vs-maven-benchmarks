package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestPagination;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestPagination entity.
 *
 * When extending this class, extend TestPaginationRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestPaginationRepository extends TestPaginationRepositoryWithBagRelationships, JpaRepository<TestPagination, Long> {
    @Query("select testPagination from TestPagination testPagination where testPagination.userOneToMany.login = ?#{authentication.name}")
    List<TestPagination> findByUserOneToManyIsCurrentUser();

    default Optional<TestPagination> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestPagination> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestPagination> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testPagination from TestPagination testPagination left join fetch testPagination.userOneToMany left join fetch testPagination.userOneToOne",
        countQuery = "select count(testPagination) from TestPagination testPagination"
    )
    Page<TestPagination> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testPagination from TestPagination testPagination left join fetch testPagination.userOneToMany left join fetch testPagination.userOneToOne"
    )
    List<TestPagination> findAllWithToOneRelationships();

    @Query(
        "select testPagination from TestPagination testPagination left join fetch testPagination.userOneToMany left join fetch testPagination.userOneToOne where testPagination.id =:id"
    )
    Optional<TestPagination> findOneWithToOneRelationships(@Param("id") Long id);
}
