package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.JpaFilteringRelationship;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface JpaFilteringRelationshipRepositoryWithBagRelationships {
    Optional<JpaFilteringRelationship> fetchBagRelationships(Optional<JpaFilteringRelationship> jpaFilteringRelationship);

    List<JpaFilteringRelationship> fetchBagRelationships(List<JpaFilteringRelationship> jpaFilteringRelationships);

    Page<JpaFilteringRelationship> fetchBagRelationships(Page<JpaFilteringRelationship> jpaFilteringRelationships);
}
