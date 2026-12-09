package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.JpaFilteringRelationship;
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
public class JpaFilteringRelationshipRepositoryWithBagRelationshipsImpl implements JpaFilteringRelationshipRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String JPAFILTERINGRELATIONSHIPS_PARAMETER = "jpaFilteringRelationships";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<JpaFilteringRelationship> fetchBagRelationships(Optional<JpaFilteringRelationship> jpaFilteringRelationship) {
        return jpaFilteringRelationship.map(this::fetchRequiredManyToManies).map(this::fetchManyToManies);
    }

    @Override
    public Page<JpaFilteringRelationship> fetchBagRelationships(Page<JpaFilteringRelationship> jpaFilteringRelationships) {
        return new PageImpl<>(
            fetchBagRelationships(jpaFilteringRelationships.getContent()),
            jpaFilteringRelationships.getPageable(),
            jpaFilteringRelationships.getTotalElements()
        );
    }

    @Override
    public List<JpaFilteringRelationship> fetchBagRelationships(List<JpaFilteringRelationship> jpaFilteringRelationships) {
        return Optional.of(jpaFilteringRelationships).map(this::fetchRequiredManyToManies).map(this::fetchManyToManies).orElse(List.of());
    }

    JpaFilteringRelationship fetchRequiredManyToManies(JpaFilteringRelationship result) {
        return entityManager
            .createQuery(
                "select jpaFilteringRelationship from JpaFilteringRelationship jpaFilteringRelationship left join fetch jpaFilteringRelationship.requiredManyToManies where jpaFilteringRelationship.id = :id",
                JpaFilteringRelationship.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<JpaFilteringRelationship> fetchRequiredManyToManies(List<JpaFilteringRelationship> jpaFilteringRelationships) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, jpaFilteringRelationships.size()).forEach(index ->
            order.put(jpaFilteringRelationships.get(index).getId(), index)
        );
        List<JpaFilteringRelationship> result = entityManager
            .createQuery(
                "select jpaFilteringRelationship from JpaFilteringRelationship jpaFilteringRelationship left join fetch jpaFilteringRelationship.requiredManyToManies where jpaFilteringRelationship in :jpaFilteringRelationships",
                JpaFilteringRelationship.class
            )
            .setParameter(JPAFILTERINGRELATIONSHIPS_PARAMETER, jpaFilteringRelationships)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    JpaFilteringRelationship fetchManyToManies(JpaFilteringRelationship result) {
        return entityManager
            .createQuery(
                "select jpaFilteringRelationship from JpaFilteringRelationship jpaFilteringRelationship left join fetch jpaFilteringRelationship.manyToManies where jpaFilteringRelationship.id = :id",
                JpaFilteringRelationship.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<JpaFilteringRelationship> fetchManyToManies(List<JpaFilteringRelationship> jpaFilteringRelationships) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, jpaFilteringRelationships.size()).forEach(index ->
            order.put(jpaFilteringRelationships.get(index).getId(), index)
        );
        List<JpaFilteringRelationship> result = entityManager
            .createQuery(
                "select jpaFilteringRelationship from JpaFilteringRelationship jpaFilteringRelationship left join fetch jpaFilteringRelationship.manyToManies where jpaFilteringRelationship in :jpaFilteringRelationships",
                JpaFilteringRelationship.class
            )
            .setParameter(JPAFILTERINGRELATIONSHIPS_PARAMETER, jpaFilteringRelationships)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
