package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyRelPaginDTO;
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
public class TestManyRelPaginDTORepositoryWithBagRelationshipsImpl implements TestManyRelPaginDTORepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String TESTMANYRELPAGINDTOS_PARAMETER = "testManyRelPaginDTOS";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<TestManyRelPaginDTO> fetchBagRelationships(Optional<TestManyRelPaginDTO> testManyRelPaginDTO) {
        return testManyRelPaginDTO.map(this::fetchBackTestMapstructBackManyToManies);
    }

    @Override
    public Page<TestManyRelPaginDTO> fetchBagRelationships(Page<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        return new PageImpl<>(
            fetchBagRelationships(testManyRelPaginDTOS.getContent()),
            testManyRelPaginDTOS.getPageable(),
            testManyRelPaginDTOS.getTotalElements()
        );
    }

    @Override
    public List<TestManyRelPaginDTO> fetchBagRelationships(List<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        return Optional.of(testManyRelPaginDTOS).map(this::fetchBackTestMapstructBackManyToManies).orElse(List.of());
    }

    TestManyRelPaginDTO fetchBackTestMapstructBackManyToManies(TestManyRelPaginDTO result) {
        return entityManager
            .createQuery(
                "select testManyRelPaginDTO from TestManyRelPaginDTO testManyRelPaginDTO left join fetch testManyRelPaginDTO.backTestMapstructBackManyToManies where testManyRelPaginDTO.id = :id",
                TestManyRelPaginDTO.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<TestManyRelPaginDTO> fetchBackTestMapstructBackManyToManies(List<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, testManyRelPaginDTOS.size()).forEach(index -> order.put(testManyRelPaginDTOS.get(index).getId(), index));
        List<TestManyRelPaginDTO> result = entityManager
            .createQuery(
                "select testManyRelPaginDTO from TestManyRelPaginDTO testManyRelPaginDTO left join fetch testManyRelPaginDTO.backTestMapstructBackManyToManies where testManyRelPaginDTO in :testManyRelPaginDTOS",
                TestManyRelPaginDTO.class
            )
            .setParameter(TESTMANYRELPAGINDTOS_PARAMETER, testManyRelPaginDTOS)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
