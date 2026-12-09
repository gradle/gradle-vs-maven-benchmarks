package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.TestServiceClass;
import com.mycompany.myapp.repository.TestServiceClassRepository;
import com.mycompany.myapp.service.criteria.TestServiceClassCriteria;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TestServiceClass} entities in the database.
 * The main input is a {@link TestServiceClassCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link TestServiceClass} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TestServiceClassQueryService extends QueryService<TestServiceClass> {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceClassQueryService.class);

    private final TestServiceClassRepository testServiceClassRepository;

    public TestServiceClassQueryService(TestServiceClassRepository testServiceClassRepository) {
        this.testServiceClassRepository = testServiceClassRepository;
    }

    /**
     * Return a {@link List} of {@link TestServiceClass} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<TestServiceClass> findByCriteria(TestServiceClassCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<TestServiceClass> specification = createSpecification(criteria);
        return testServiceClassRepository.fetchBagRelationships(testServiceClassRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TestServiceClassCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TestServiceClass> specification = createSpecification(criteria);
        return testServiceClassRepository.count(specification);
    }

    /**
     * Function to convert {@link TestServiceClassCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TestServiceClass> createSpecification(TestServiceClassCriteria criteria) {
        Specification<TestServiceClass> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(TestServiceClass_.userOneToMany, JoinType.LEFT);
                root.fetch(TestServiceClass_.userOneToOne, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), TestServiceClass_.id),
                    buildSpecification(criteria.getTestManyToOneId(), root ->
                        root.join(TestServiceClass_.testManyToOnes, JoinType.LEFT).get(TestManyToOne_.id)
                    ),
                    buildSpecification(criteria.getTestManyToManyId(), root ->
                        root.join(TestServiceClass_.testManyToManies, JoinType.LEFT).get(TestManyToMany_.id)
                    ),
                    buildSpecification(criteria.getTestOneToOneId(), root ->
                        root.join(TestServiceClass_.testOneToOne, JoinType.LEFT).get(TestOneToOne_.id)
                    ),
                    buildSpecification(criteria.getUserOneToManyId(), root ->
                        root.join(TestServiceClass_.userOneToMany, JoinType.LEFT).get(User_.id)
                    ),
                    buildSpecification(criteria.getUserManyToManyId(), root ->
                        root.join(TestServiceClass_.userManyToManies, JoinType.LEFT).get(User_.id)
                    ),
                    buildSpecification(criteria.getUserOneToOneId(), root ->
                        root.join(TestServiceClass_.userOneToOne, JoinType.LEFT).get(User_.id)
                    )
                )
            );
        }
        return specification;
    }
}
