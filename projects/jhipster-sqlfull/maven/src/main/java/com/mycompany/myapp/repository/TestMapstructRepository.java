package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestMapstruct;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestMapstruct entity.
 *
 * When extending this class, extend TestMapstructRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestMapstructRepository extends TestMapstructRepositoryWithBagRelationships, JpaRepository<TestMapstruct, Long> {
    @Query("select testMapstruct from TestMapstruct testMapstruct where testMapstruct.userManyToOne.login = ?#{authentication.name}")
    List<TestMapstruct> findByUserManyToOneIsCurrentUser();

    default Optional<TestMapstruct> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestMapstruct> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestMapstruct> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.userManyToOne left join fetch testMapstruct.userOneToOne",
        countQuery = "select count(testMapstruct) from TestMapstruct testMapstruct"
    )
    Page<TestMapstruct> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.userManyToOne left join fetch testMapstruct.userOneToOne"
    )
    List<TestMapstruct> findAllWithToOneRelationships();

    @Query(
        "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.userManyToOne left join fetch testMapstruct.userOneToOne where testMapstruct.id =:id"
    )
    Optional<TestMapstruct> findOneWithToOneRelationships(@Param("id") Long id);
}
