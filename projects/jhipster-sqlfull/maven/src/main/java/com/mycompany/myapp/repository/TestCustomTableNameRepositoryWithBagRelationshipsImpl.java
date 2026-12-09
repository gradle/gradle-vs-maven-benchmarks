package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestCustomTableName;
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
public class TestCustomTableNameRepositoryWithBagRelationshipsImpl implements TestCustomTableNameRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTCUSTOMTABLENAMES_PARAMETER = "testCustomTableNames";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestCustomTableName> fetchBagRelationships(Optional<TestCustomTableName> testCustomTableName) {
        return testCustomTableName.map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestCustomTableName> fetchBagRelationships(Page<TestCustomTableName> testCustomTableNames) {
        return new PageImpl<>(
            fetchBagRelationships(testCustomTableNames.getContent()),
            testCustomTableNames.getPageable(),
            testCustomTableNames.getTotalElements()
        );
    }

    @Override
    public List<TestCustomTableName> fetchBagRelationships(List<TestCustomTableName> testCustomTableNames) {
        return Optional.of(testCustomTableNames).map(this::fetchUserManyToManies).orElse(List.of());
    }

    TestCustomTableName fetchUserManyToManies(TestCustomTableName result) {
        return entityManager
            .createQuery(
                "select testCustomTableName from TestCustomTableName testCustomTableName left join fetch testCustomTableName.userManyToManies where testCustomTableName.id = :id",
                TestCustomTableName.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestCustomTableName> fetchUserManyToManies(List<TestCustomTableName> testCustomTableNames) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testCustomTableNames.size()).forEach(index -> order.put(testCustomTableNames.get(index).getId(), index));
        List<TestCustomTableName> result = entityManager
            .createQuery(
                "select testCustomTableName from TestCustomTableName testCustomTableName left join fetch testCustomTableName.userManyToManies where testCustomTableName in :testCustomTableNames",
                TestCustomTableName.class
            )
            .setParameter(TESTCUSTOMTABLENAMES_PARAMETER, testCustomTableNames)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
