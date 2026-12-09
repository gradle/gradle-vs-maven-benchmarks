package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceImpl;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestServiceImplRepositoryWithBagRelationships {
    Optional<TestServiceImpl> fetchBagRelationships(Optional<TestServiceImpl> testServiceImpl);

    List<TestServiceImpl> fetchBagRelationships(List<TestServiceImpl> testServiceImpls);

    Page<TestServiceImpl> fetchBagRelationships(Page<TestServiceImpl> testServiceImpls);
}
