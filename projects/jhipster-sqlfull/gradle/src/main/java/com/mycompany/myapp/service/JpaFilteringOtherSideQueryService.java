package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.JpaFilteringOtherSide;
import com.mycompany.myapp.repository.JpaFilteringOtherSideRepository;
import com.mycompany.myapp.service.criteria.JpaFilteringOtherSideCriteria;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
import com.mycompany.myapp.service.mapper.JpaFilteringOtherSideMapper;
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
 * Service for executing complex queries for {@link JpaFilteringOtherSide} entities in the database.
 * The main input is a {@link JpaFilteringOtherSideCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JpaFilteringOtherSideDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JpaFilteringOtherSideQueryService extends QueryService<JpaFilteringOtherSide> {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringOtherSideQueryService.class);

    private final JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository;

    private final JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper;

    public JpaFilteringOtherSideQueryService(
        JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository,
        JpaFilteringOtherSideMapper jpaFilteringOtherSideMapper
    ) {
        this.jpaFilteringOtherSideRepository = jpaFilteringOtherSideRepository;
        this.jpaFilteringOtherSideMapper = jpaFilteringOtherSideMapper;
    }

    /**
     * Return a {@link Page} of {@link JpaFilteringOtherSideDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JpaFilteringOtherSideDTO> findByCriteria(JpaFilteringOtherSideCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JpaFilteringOtherSide> specification = createSpecification(criteria);
        return jpaFilteringOtherSideRepository.findAll(specification, page).map(jpaFilteringOtherSideMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JpaFilteringOtherSideCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JpaFilteringOtherSide> specification = createSpecification(criteria);
        return jpaFilteringOtherSideRepository.count(specification);
    }

    /**
     * Function to convert {@link JpaFilteringOtherSideCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JpaFilteringOtherSide> createSpecification(JpaFilteringOtherSideCriteria criteria) {
        Specification<JpaFilteringOtherSide> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(JpaFilteringOtherSide_.oneToManyOtherSide, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), JpaFilteringOtherSide_.id),
                    buildStringSpecification(criteria.getCreatedBy(), JpaFilteringOtherSide_.createdBy),
                    buildRangeSpecification(criteria.getCreatedOn(), JpaFilteringOtherSide_.createdOn),
                    buildSpecification(criteria.getRequiredOneToOneOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.requiredOneToOneOtherSide, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getOneToOneOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.oneToOneOtherSide, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getOneToManyOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.oneToManyOtherSide, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getRequiredManyToManyOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.requiredManyToManyOtherSides, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getManyToManyOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.manyToManyOtherSides, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getRequiredManyToOneOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.requiredManyToOneOtherSides, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    ),
                    buildSpecification(criteria.getManyToOneOtherSideId(), root ->
                        root.join(JpaFilteringOtherSide_.manyToOneOtherSides, JoinType.LEFT).get(JpaFilteringRelationship_.id)
                    )
                )
            );
        }
        return specification;
    }
}
