package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestServiceImpl;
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
public class TestServiceImplRepositoryWithBagRelationshipsImpl implements TestServiceImplRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTSERVICEIMPLS_PARAMETER = "testServiceImpls";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestServiceImpl> fetchBagRelationships(Optional<TestServiceImpl> testServiceImpl) {
        return testServiceImpl.map(this::fetchUserManyToManies);
    }

    @Override
    public Page<TestServiceImpl> fetchBagRelationships(Page<TestServiceImpl> testServiceImpls) {
        return new PageImpl<>(
            fetchBagRelationships(testServiceImpls.getContent()),
            testServiceImpls.getPageable(),
            testServiceImpls.getTotalElements()
        );
    }

    @Override
    public List<TestServiceImpl> fetchBagRelationships(List<TestServiceImpl> testServiceImpls) {
        return Optional.of(testServiceImpls).map(this::fetchUserManyToManies).orElse(List.of());
    }

    TestServiceImpl fetchUserManyToManies(TestServiceImpl result) {
        return entityManager
            .createQuery(
                "select testServiceImpl from TestServiceImpl testServiceImpl left join fetch testServiceImpl.userManyToManies where testServiceImpl.id = :id",
                TestServiceImpl.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestServiceImpl> fetchUserManyToManies(List<TestServiceImpl> testServiceImpls) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testServiceImpls.size()).forEach(index -> order.put(testServiceImpls.get(index).getId(), index));
        List<TestServiceImpl> result = entityManager
            .createQuery(
                "select testServiceImpl from TestServiceImpl testServiceImpl left join fetch testServiceImpl.userManyToManies where testServiceImpl in :testServiceImpls",
                TestServiceImpl.class
            )
            .setParameter(TESTSERVICEIMPLS_PARAMETER, testServiceImpls)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
