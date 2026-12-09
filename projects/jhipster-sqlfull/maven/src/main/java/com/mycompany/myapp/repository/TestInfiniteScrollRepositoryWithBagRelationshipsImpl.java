package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestInfiniteScroll;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class TestInfiniteScrollRepositoryWithBagRelationshipsImpl implements TestInfiniteScrollRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTINFINITESCROLLS_PARAMETER = "testInfiniteScrolls";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestInfiniteScroll> fetchBagRelationships(Optional<TestInfiniteScroll> testInfiniteScroll) {
        return testInfiniteScroll.map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestInfiniteScroll> fetchBagRelationships(Page<TestInfiniteScroll> testInfiniteScrolls) {
        return new PageImpl<>(
            fetchBagRelationships(testInfiniteScrolls.getContent()),
            testInfiniteScrolls.getPageable(),
            testInfiniteScrolls.getTotalElements()
        );
    }

    @Override
    public List<TestInfiniteScroll> fetchBagRelationships(List<TestInfiniteScroll> testInfiniteScrolls) {
        return Optional.of(testInfiniteScrolls).map(this::fetchUserManyToManies).orElse(List.of());
    }

    TestInfiniteScroll fetchUserManyToManies(TestInfiniteScroll result) {
        return entityManager
            .createQuery(
                "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll left join fetch testInfiniteScroll.userManyToManies where testInfiniteScroll.id = :id",
                TestInfiniteScroll.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestInfiniteScroll> fetchUserManyToManies(List<TestInfiniteScroll> testInfiniteScrolls) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testInfiniteScrolls.size()).forEach(index -> order.put(testInfiniteScrolls.get(index).getId(), index));
        List<TestInfiniteScroll> result = entityManager
            .createQuery(
                "select testInfiniteScroll from TestInfiniteScroll testInfiniteScroll left join fetch testInfiniteScroll.userManyToManies where testInfiniteScroll in :testInfiniteScrolls",
                TestInfiniteScroll.class
            )
            .setParameter(TESTINFINITESCROLLS_PARAMETER, testInfiniteScrolls)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
