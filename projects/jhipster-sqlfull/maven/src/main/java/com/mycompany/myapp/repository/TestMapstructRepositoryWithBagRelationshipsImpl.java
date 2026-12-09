package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestMapstruct;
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
public class TestMapstructRepositoryWithBagRelationshipsImpl implements TestMapstructRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTMAPSTRUCTS_PARAMETER = "testMapstructs";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestMapstruct> fetchBagRelationships(Optional<TestMapstruct> testMapstruct) {
        return testMapstruct.map(this::fetchTestMapstructOwnerManyToManies).map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestMapstruct> fetchBagRelationships(Page<TestMapstruct> testMapstructs) {
        return new PageImpl<>(
            fetchBagRelationships(testMapstructs.getContent()),
            testMapstructs.getPageable(),
            testMapstructs.getTotalElements()
        );
    }

    @Override
    public List<TestMapstruct> fetchBagRelationships(List<TestMapstruct> testMapstructs) {
        return Optional.of(testMapstructs)
            .map(this::fetchTestMapstructOwnerManyToManies)
            .map(this::fetchUserManyToManies)
            .orElse(List.of());
    }

    TestMapstruct fetchTestMapstructOwnerManyToManies(TestMapstruct result) {
        return entityManager
            .createQuery(
                "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.testMapstructOwnerManyToManies where testMapstruct.id = :id",
                TestMapstruct.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestMapstruct> fetchTestMapstructOwnerManyToManies(List<TestMapstruct> testMapstructs) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testMapstructs.size()).forEach(index -> order.put(testMapstructs.get(index).getId(), index));
        List<TestMapstruct> result = entityManager
            .createQuery(
                "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.testMapstructOwnerManyToManies where testMapstruct in :testMapstructs",
                TestMapstruct.class
            )
            .setParameter(TESTMAPSTRUCTS_PARAMETER, testMapstructs)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    TestMapstruct fetchUserManyToManies(TestMapstruct result) {
        return entityManager
            .createQuery(
                "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.userManyToManies where testMapstruct.id = :id",
                TestMapstruct.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestMapstruct> fetchUserManyToManies(List<TestMapstruct> testMapstructs) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testMapstructs.size()).forEach(index -> order.put(testMapstructs.get(index).getId(), index));
        List<TestMapstruct> result = entityManager
            .createQuery(
                "select testMapstruct from TestMapstruct testMapstruct left join fetch testMapstruct.userManyToManies where testMapstruct in :testMapstructs",
                TestMapstruct.class
            )
            .setParameter(TESTMAPSTRUCTS_PARAMETER, testMapstructs)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
