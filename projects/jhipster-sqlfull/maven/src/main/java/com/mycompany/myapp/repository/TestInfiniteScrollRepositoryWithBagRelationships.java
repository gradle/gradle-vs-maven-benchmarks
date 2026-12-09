package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestInfiniteScroll;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestInfiniteScrollRepositoryWithBagRelationships {
    Optional<TestInfiniteScroll> fetchBagRelationships(Optional<TestInfiniteScroll> testInfiniteScroll);

    List<TestInfiniteScroll> fetchBagRelationships(List<TestInfiniteScroll> testInfiniteScrolls);

    Page<TestInfiniteScroll> fetchBagRelationships(Page<TestInfiniteScroll> testInfiniteScrolls);
}
