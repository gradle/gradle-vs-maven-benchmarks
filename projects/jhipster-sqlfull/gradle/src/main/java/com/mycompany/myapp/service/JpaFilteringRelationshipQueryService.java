package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.JpaFilteringRelationship;
import com.mycompany.myapp.repository.JpaFilteringRelationshipRepository;
import com.mycompany.myapp.service.criteria.JpaFilteringRelationshipCriteria;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringRelationshipMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link JpaFilteringRelationship} entities in the database.
 * The main input is a {@link JpaFilteringRelationshipCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JpaFilteringRelationshipDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JpaFilteringRelationshipQueryService extends QueryService<JpaFilteringRelationship> {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringRelationshipQueryService.class);

    private final JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository;

    private final JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper;

    public JpaFilteringRelationshipQueryService(
        JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository,
        JpaFilteringRelationshipMapper jpaFilteringRelationshipMapper
    ) {
        this.jpaFilteringRelationshipRepository = jpaFilteringRelationshipRepository;
        this.jpaFilteringRelationshipMapper = jpaFilteringRelationshipMapper;
    }

    /**
     * Return a {@link Page} of {@link JpaFilteringRelationshipDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JpaFilteringRelationshipDTO> findByCriteria(JpaFilteringRelationshipCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JpaFilteringRelationship> specification = createSpecification(criteria);
        return jpaFilteringRelationshipRepository
            .fetchBagRelationships(jpaFilteringRelationshipRepository.findAll(specification, page))
            .map(jpaFilteringRelationshipMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JpaFilteringRelationshipCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JpaFilteringRelationship> specification = createSpecification(criteria);
        return jpaFilteringRelationshipRepository.count(specification);
    }

    /**
     * Function to convert {@link JpaFilteringRelationshipCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JpaFilteringRelationship> createSpecification(JpaFilteringRelationshipCriteria criteria) {
        Specification<JpaFilteringRelationship> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(JpaFilteringRelationship_.requiredOneToOne, JoinType.LEFT);
                root.fetch(JpaFilteringRelationship_.oneToOne, JoinType.LEFT);
                root.fetch(JpaFilteringRelationship_.requiredManyToOne, JoinType.LEFT);
                root.fetch(JpaFilteringRelationship_.manyToOne, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), JpaFilteringRelationship_.id),
                    buildStringSpecification(criteria.getCreatedBy(), JpaFilteringRelationship_.createdBy),
                    buildRangeSpecification(criteria.getCreatedOn(), JpaFilteringRelationship_.createdOn),
                    buildSpecification(criteria.getRequiredOneToOneId(), root ->
                        root.join(JpaFilteringRelationship_.requiredOneToOne, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getOneToOneId(), root ->
                        root.join(JpaFilteringRelationship_.oneToOne, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getOneToManyId(), root ->
                        root.join(JpaFilteringRelationship_.oneToManies, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getRequiredManyToOneId(), root ->
                        root.join(JpaFilteringRelationship_.requiredManyToOne, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getManyToOneId(), root ->
                        root.join(JpaFilteringRelationship_.manyToOne, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getRequiredManyToManyId(), root ->
                        root.join(JpaFilteringRelationship_.requiredManyToManies, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    ),
                    buildSpecification(criteria.getManyToManyId(), root ->
                        root.join(JpaFilteringRelationship_.manyToManies, JoinType.LEFT).get(JpaFilteringOtherSide_.id)
                    )
                )
            );
        }
        return specification;
    }
}
