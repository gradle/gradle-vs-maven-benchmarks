package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestPagination;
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
public class TestPaginationRepositoryWithBagRelationshipsImpl implements TestPaginationRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTPAGINATIONS_PARAMETER = "testPaginations";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestPagination> fetchBagRelationships(Optional<TestPagination> testPagination) {
        return testPagination.map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestPagination> fetchBagRelationships(Page<TestPagination> testPaginations) {
        return new PageImpl<>(
            fetchBagRelationships(testPaginations.getContent()),
            testPaginations.getPageable(),
            testPaginations.getTotalElements()
        );
    }

    @Override
    public List<TestPagination> fetchBagRelationships(List<TestPagination> testPaginations) {
        return Optional.of(testPaginations).map(this::fetchUserManyToManies).orElse(List.of());
    }

    TestPagination fetchUserManyToManies(TestPagination result) {
        return entityManager
            .createQuery(
                "select testPagination from TestPagination testPagination left join fetch testPagination.userManyToManies where testPagination.id = :id",
                TestPagination.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestPagination> fetchUserManyToManies(List<TestPagination> testPaginations) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testPaginations.size()).forEach(index -> order.put(testPaginations.get(index).getId(), index));
        List<TestPagination> result = entityManager
            .createQuery(
                "select testPagination from TestPagination testPagination left join fetch testPagination.userManyToManies where testPagination in :testPaginations",
                TestPagination.class
            )
            .setParameter(TESTPAGINATIONS_PARAMETER, testPaginations)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
