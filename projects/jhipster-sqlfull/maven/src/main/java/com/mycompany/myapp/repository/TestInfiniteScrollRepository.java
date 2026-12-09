package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestInfiniteScroll;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestInfiniteScroll entity.
 *
 * When extending this class, extend TestInfiniteScrollRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestInfiniteScrollRepository
    extends TestInfiniteScrollRepositoryWithBagRelationships, JpaRepository<TestInfiniteScroll, Long>
{
    @Query(
        "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll where testInfiniteScroll.userOneToMany.login = ?#{authentication.name}"
    )
    List<TestInfiniteScroll> findByUserOneToManyIsCurrentUser();

    default Optional<TestInfiniteScroll> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestInfiniteScroll> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestInfiniteScroll> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll left join fetch testInfiniteScroll.userOneToMany left join fetch testInfiniteScroll.userOneToOne",
        countQuery = "select count(testInfiniteScroll) from TestInfiniteScroll testInfiniteScroll"
    )
    Page<TestInfiniteScroll> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll left join fetch testInfiniteScroll.userOneToMany left join fetch testInfiniteScroll.userOneToOne"
    )
    List<TestInfiniteScroll> findAllWithToOneRelationships();

    @Query(
        "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll left join fetch testInfiniteScroll.userOneToMany left join fetch testInfiniteScroll.userOneToOne where testInfiniteScroll.id =:id"
    )
    Optional<TestInfiniteScroll> findOneWithToOneRelationships(@Param("id") Long id);
}
