package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestPagination;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestPaginationRepositoryWithBagRelationships {
    Optional<TestPagination> fetchBagRelationships(Optional<TestPagination> testPagination);

    List<TestPagination> fetchBagRelationships(List<TestPagination> testPaginations);

    Page<TestPagination> fetchBagRelationships(Page<TestPagination> testPaginations);
}
