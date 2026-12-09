package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyToMany;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TestManyToMany entity.
 *
 * When extending this class, extend TestManyToManyRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface TestManyToManyRepository extends TestManyToManyRepositoryWithBagRelationships, JpaRepository<TestManyToMany, Long> {
    default Optional<TestManyToMany> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));
    }

    default List<TestManyToMany> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAll());
    }

    default Page<TestManyToMany> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAll(pageable));
    }
}
