package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.TestServiceImpl;
import com.mycompany.myapp.repository.TestServiceImplRepository;
import com.mycompany.myapp.service.criteria.TestServiceImplCriteria;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TestServiceImpl} entities in the database.
 * The main input is a {@link TestServiceImplCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link TestServiceImpl} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TestServiceImplQueryService extends QueryService<TestServiceImpl> {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceImplQueryService.class);

    private final TestServiceImplRepository testServiceImplRepository;

    public TestServiceImplQueryService(TestServiceImplRepository testServiceImplRepository) {
        this.testServiceImplRepository = testServiceImplRepository;
    }

    /**
     * Return a {@link List} of {@link TestServiceImpl} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<TestServiceImpl> findByCriteria(TestServiceImplCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<TestServiceImpl> specification = createSpecification(criteria);
        return testServiceImplRepository.fetchBagRelationships(testServiceImplRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TestServiceImplCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TestServiceImpl> specification = createSpecification(criteria);
        return testServiceImplRepository.count(specification);
    }

    /**
     * Function to convert {@link TestServiceImplCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TestServiceImpl> createSpecification(TestServiceImplCriteria criteria) {
        Specification<TestServiceImpl> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(TestServiceImpl_.userOneToMany, JoinType.LEFT);
                root.fetch(TestServiceImpl_.userOneToOne, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), TestServiceImpl_.id),
                    buildSpecification(criteria.getTestManyToOneId(), root ->
                        root.join(TestServiceImpl_.testManyToOnes, JoinType.LEFT).get(TestManyToOne_.id)
                    ),
                    buildSpecification(criteria.getTestManyToManyId(), root ->
                        root.join(TestServiceImpl_.testManyToManies, JoinType.LEFT).get(TestManyToMany_.id)
                    ),
                    buildSpecification(criteria.getTestOneToOneId(), root ->
                        root.join(TestServiceImpl_.testOneToOne, JoinType.LEFT).get(TestOneToOne_.id)
                    ),
                    buildSpecification(criteria.getUserOneToManyId(), root ->
                        root.join(TestServiceImpl_.userOneToMany, JoinType.LEFT).get(User_.id)
                    ),
                    buildSpecification(criteria.getUserManyToManyId(), root ->
                        root.join(TestServiceImpl_.userManyToManies, JoinType.LEFT).get(User_.id)
                    ),
                    buildSpecification(criteria.getUserOneToOneId(), root ->
                        root.join(TestServiceImpl_.userOneToOne, JoinType.LEFT).get(User_.id)
                    )
                )
            );
        }
        return specification;
    }
}
