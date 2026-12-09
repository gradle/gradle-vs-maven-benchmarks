package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestCustomTableName;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestCustomTableName entity.
 *
 * When extending this class, extend TestCustomTableNameRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestCustomTableNameRepository
    extends TestCustomTableNameRepositoryWithBagRelationships, JpaRepository<TestCustomTableName, Long>
{
    @Query(
        "select testCustomTableName from TestCustomTableName testCustomTableName where testCustomTableName.userOneToMany.login = ?#{authentication.name}"
    )
    List<TestCustomTableName> findByUserOneToManyIsCurrentUser();

    default Optional<TestCustomTableName> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<TestCustomTableName> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<TestCustomTableName> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select testCustomTableName from TestCustomTableName testCustomTableName left join fetch testCustomTableName.userOneToMany left join fetch testCustomTableName.userOneToOne",
        countQuery = "select count(testCustomTableName) from TestCustomTableName testCustomTableName"
    )
    Page<TestCustomTableName> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select testCustomTableName from TestCustomTableName testCustomTableName left join fetch testCustomTableName.userOneToMany left join fetch testCustomTableName.userOneToOne"
    )
    List<TestCustomTableName> findAllWithToOneRelationships();

    @Query(
        "select testCustomTableName from TestCustomTableName testCustomTableName left join fetch testCustomTableName.userOneToMany left join fetch testCustomTableName.userOneToOne where testCustomTableName.id =:id"
    )
    Optional<TestCustomTableName> findOneWithToOneRelationships(@Param("id") Long id);
}
