package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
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
public class SuperMegaLargeTestEntityRepositoryWithBagRelationshipsImpl implements SuperMegaLargeTestEntityRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String SUPERMEGALARGETESTENTITIES_PARAMETER = "superMegaLargeTestEntities";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<SuperMegaLargeTestEntity> fetchBagRelationships(Optional<SuperMegaLargeTestEntity> superMegaLargeTestEntity) {
        return superMegaLargeTestEntity.map(this::fetchSuperMegaLargeUserManyToManies);
    }

    @Override
    public Page<SuperMegaLargeTestEntity> fetchBagRelationships(Page<SuperMegaLargeTestEntity> superMegaLargeTestEntities) {
        return new PageImpl<>(
            fetchBagRelationships(superMegaLargeTestEntities.getContent()),
            superMegaLargeTestEntities.getPageable(),
            superMegaLargeTestEntities.getTotalElements()
        );
    }

    @Override
    public List<SuperMegaLargeTestEntity> fetchBagRelationships(List<SuperMegaLargeTestEntity> superMegaLargeTestEntities) {
        return Optional.of(superMegaLargeTestEntities).map(this::fetchSuperMegaLargeUserManyToManies).orElse(List.of());
    }

    SuperMegaLargeTestEntity fetchSuperMegaLargeUserManyToManies(SuperMegaLargeTestEntity result) {
        return entityManager
            .createQuery(
                "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity left join fetch superMegaLargeTestEntity.superMegaLargeUserManyToManies where superMegaLargeTestEntity.id = :id",
                SuperMegaLargeTestEntity.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<SuperMegaLargeTestEntity> fetchSuperMegaLargeUserManyToManies(List<SuperMegaLargeTestEntity> superMegaLargeTestEntities) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, superMegaLargeTestEntities.size()).forEach(index ->
            order.put(superMegaLargeTestEntities.get(index).getId(), index)
        );
        List<SuperMegaLargeTestEntity> result = entityManager
            .createQuery(
                "select superMegaLargeTestEntity from SuperMegaLargeTestEntity superMegaLargeTestEntity left join fetch superMegaLargeTestEntity.superMegaLargeUserManyToManies where superMegaLargeTestEntity in :superMegaLargeTestEntities",
                SuperMegaLargeTestEntity.class
            )
            .setParameter(SUPERMEGALARGETESTENTITIES_PARAMETER, superMegaLargeTestEntities)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
