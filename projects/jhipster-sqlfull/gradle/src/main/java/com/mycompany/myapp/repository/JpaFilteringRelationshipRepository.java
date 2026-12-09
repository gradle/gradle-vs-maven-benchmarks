package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.JpaFilteringRelationship;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JpaFilteringRelationship entity.
 *
 * When extending this class, extend JpaFilteringRelationshipRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface JpaFilteringRelationshipRepository
    extends
        JpaFilteringRelationshipRepositoryWithBagRelationships,
        JpaRepository<JpaFilteringRelationship, Long>,
        JpaSpecificationExecutor<JpaFilteringRelationship>
{
    default Optional<JpaFilteringRelationship> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));
    }

    default List<JpaFilteringRelationship> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAll());
    }

    default Page<JpaFilteringRelationship> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAll(pageable));
    }
}
