package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceClass;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestServiceClassRepositoryWithBagRelationships {
    Optional<TestServiceClass> fetchBagRelationships(Optional<TestServiceClass> testServiceClass);

    List<TestServiceClass> fetchBagRelationships(List<TestServiceClass> testServiceClasses);

    Page<TestServiceClass> fetchBagRelationships(Page<TestServiceClass> testServiceClasses);
}
