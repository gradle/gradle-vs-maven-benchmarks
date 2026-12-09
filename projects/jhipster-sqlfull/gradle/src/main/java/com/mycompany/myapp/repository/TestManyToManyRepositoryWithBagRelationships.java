package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyToMany;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestManyToManyRepositoryWithBagRelationships {
    Optional<TestManyToMany> fetchBagRelationships(Optional<TestManyToMany> testManyToMany);

    List<TestManyToMany> fetchBagRelationships(List<TestManyToMany> testManyToManies);

    Page<TestManyToMany> fetchBagRelationships(Page<TestManyToMany> testManyToManies);
}
