package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceClass;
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
public class TestServiceClassRepositoryWithBagRelationshipsImpl implements TestServiceClassRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTSERVICECLASSES_PARAMETER = "testServiceClasses";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestServiceClass> fetchBagRelationships(Optional<TestServiceClass> testServiceClass) {
        return testServiceClass.map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestServiceClass> fetchBagRelationships(Page<TestServiceClass> testServiceClasses) {
        return new PageImpl<>(
            fetchBagRelationships(testServiceClasses.getContent()),
            testServiceClasses.getPageable(),
            testServiceClasses.getTotalElements()
        );
    }

    @Override
    public List<TestServiceClass> fetchBagRelationships(List<TestServiceClass> testServiceClasses) {
        return Optional.of(testServiceClasses).map(this::fetchUserManyToManies).orElse(List.of());
    }

    TestServiceClass fetchUserManyToManies(TestServiceClass result) {
        return entityManager
            .createQuery(
                "select testServiceClass from TestServiceClass testServiceClass left join fetch testServiceClass.userManyToManies where testServiceClass.id = :id",
                TestServiceClass.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestServiceClass> fetchUserManyToManies(List<TestServiceClass> testServiceClasses) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testServiceClasses.size()).forEach(index -> order.put(testServiceClasses.get(index).getId(), index));
        List<TestServiceClass> result = entityManager
            .createQuery(
                "select testServiceClass from TestServiceClass testServiceClass left join fetch testServiceClass.userManyToManies where testServiceClass in :testServiceClasses",
                TestServiceClass.class
            )
            .setParameter(TESTSERVICECLASSES_PARAMETER, testServiceClasses)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
