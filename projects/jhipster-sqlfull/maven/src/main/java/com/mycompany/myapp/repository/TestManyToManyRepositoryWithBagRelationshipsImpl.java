package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyToMany;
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
public class TestManyToManyRepositoryWithBagRelationshipsImpl implements TestManyToManyRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTMANYTOMANIES_PARAMETER = "testManyToManies";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestManyToMany> fetchBagRelationships(Optional<TestManyToMany> testManyToMany) {
        return testManyToMany
            .map(this::fetchTestEntities)
            .map(this::fetchTestServiceClasses)
            .map(this::fetchTestServiceImpls)
            .map(this::fetchTestInfiniteScrolls)
            .map(this::fetchTestPaginations)
            .map(this::fetchTestCustomTableNames)
            .map(this::fetchSuperMegaLargeTestEntities);
    }

    @Override
    public Page<TestManyToMany> fetchBagRelationships(Page<TestManyToMany> testManyToManies) {
        return new PageImpl<>(
            fetchBagRelationships(testManyToManies.getContent()),
            testManyToManies.getPageable(),
            testManyToManies.getTotalElements()
        );
    }

    @Override
    public List<TestManyToMany> fetchBagRelationships(List<TestManyToMany> testManyToManies) {
        return Optional.of(testManyToManies)
            .map(this::fetchTestEntities)
            .map(this::fetchTestServiceClasses)
            .map(this::fetchTestServiceImpls)
            .map(this::fetchTestInfiniteScrolls)
            .map(this::fetchTestPaginations)
            .map(this::fetchTestCustomTableNames)
            .map(this::fetchSuperMegaLargeTestEntities)
            .orElse(List.of());
    }

    TestManyToMany fetchTestEntities(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testEntities where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestEntities(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testEntities where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchTestServiceClasses(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testServiceClasses where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestServiceClasses(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testServiceClasses where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchTestServiceImpls(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testServiceImpls where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestServiceImpls(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testServiceImpls where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchTestInfiniteScrolls(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testInfiniteScrolls where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestInfiniteScrolls(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testInfiniteScrolls where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchTestPaginations(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testPaginations where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestPaginations(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testPaginations where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchTestCustomTableNames(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testCustomTableNames where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchTestCustomTableNames(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.testCustomTableNames where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestManyToMany fetchSuperMegaLargeTestEntities(TestManyToMany result) {
        return entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.superMegaLargeTestEntities where testManyToMany.id = :id",
                TestManyToMany.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyToMany> fetchSuperMegaLargeTestEntities(List<TestManyToMany> testManyToManies) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyToManies.size()).forEach(index -> order.put(testManyToManies.get(index).getId(), index));
        List<TestManyToMany> result = entityManager
            .createQuery(
                "select testManyToMany from TestManyToMany testManyToMany left join fetch testManyToMany.superMegaLargeTestEntities where testManyToMany in :testManyToManies",
                TestManyToMany.class
            )
            .setParameter(TESTMANYTOMANIES_PARAMETER, testManyToManies)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
