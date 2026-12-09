package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity;
import com.mycompany.myapp.repository.FieldTestServiceClassAndJpaFilteringEntityRepository;
import com.mycompany.myapp.service.criteria.FieldTestServiceClassAndJpaFilteringEntityCriteria;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link FieldTestServiceClassAndJpaFilteringEntity} entities in the database.
 * The main input is a {@link FieldTestServiceClassAndJpaFilteringEntityCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link FieldTestServiceClassAndJpaFilteringEntity} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FieldTestServiceClassAndJpaFilteringEntityQueryService extends QueryService<FieldTestServiceClassAndJpaFilteringEntity> {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestServiceClassAndJpaFilteringEntityQueryService.class);

    private final FieldTestServiceClassAndJpaFilteringEntityRepository fieldTestServiceClassAndJpaFilteringEntityRepository;

    public FieldTestServiceClassAndJpaFilteringEntityQueryService(
        FieldTestServiceClassAndJpaFilteringEntityRepository fieldTestServiceClassAndJpaFilteringEntityRepository
    ) {
        this.fieldTestServiceClassAndJpaFilteringEntityRepository = fieldTestServiceClassAndJpaFilteringEntityRepository;
    }

    /**
     * Return a {@link List} of {@link FieldTestServiceClassAndJpaFilteringEntity} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<FieldTestServiceClassAndJpaFilteringEntity> findByCriteria(FieldTestServiceClassAndJpaFilteringEntityCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<FieldTestServiceClassAndJpaFilteringEntity> specification = createSpecification(criteria);
        return fieldTestServiceClassAndJpaFilteringEntityRepository.findAll(specification);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FieldTestServiceClassAndJpaFilteringEntityCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<FieldTestServiceClassAndJpaFilteringEntity> specification = createSpecification(criteria);
        return fieldTestServiceClassAndJpaFilteringEntityRepository.count(specification);
    }

    /**
     * Function to convert {@link FieldTestServiceClassAndJpaFilteringEntityCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<FieldTestServiceClassAndJpaFilteringEntity> createSpecification(
        FieldTestServiceClassAndJpaFilteringEntityCriteria criteria
    ) {
        Specification<FieldTestServiceClassAndJpaFilteringEntity> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), FieldTestServiceClassAndJpaFilteringEntity_.id),
                    buildStringSpecification(criteria.getStringBob(), FieldTestServiceClassAndJpaFilteringEntity_.stringBob),
                    buildStringSpecification(
                        criteria.getStringRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.stringRequiredBob
                    ),
                    buildStringSpecification(
                        criteria.getStringMinlengthBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.stringMinlengthBob
                    ),
                    buildStringSpecification(
                        criteria.getStringMaxlengthBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.stringMaxlengthBob
                    ),
                    buildStringSpecification(criteria.getStringPatternBob(), FieldTestServiceClassAndJpaFilteringEntity_.stringPatternBob),
                    buildRangeSpecification(criteria.getIntegerBob(), FieldTestServiceClassAndJpaFilteringEntity_.integerBob),
                    buildRangeSpecification(
                        criteria.getIntegerRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.integerRequiredBob
                    ),
                    buildRangeSpecification(criteria.getIntegerMinBob(), FieldTestServiceClassAndJpaFilteringEntity_.integerMinBob),
                    buildRangeSpecification(criteria.getIntegerMaxBob(), FieldTestServiceClassAndJpaFilteringEntity_.integerMaxBob),
                    buildRangeSpecification(criteria.getLongBob(), FieldTestServiceClassAndJpaFilteringEntity_.longBob),
                    buildRangeSpecification(criteria.getLongRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.longRequiredBob),
                    buildRangeSpecification(criteria.getLongMinBob(), FieldTestServiceClassAndJpaFilteringEntity_.longMinBob),
                    buildRangeSpecification(criteria.getLongMaxBob(), FieldTestServiceClassAndJpaFilteringEntity_.longMaxBob),
                    buildRangeSpecification(criteria.getFloatBob(), FieldTestServiceClassAndJpaFilteringEntity_.floatBob),
                    buildRangeSpecification(criteria.getFloatRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.floatRequiredBob),
                    buildRangeSpecification(criteria.getFloatMinBob(), FieldTestServiceClassAndJpaFilteringEntity_.floatMinBob),
                    buildRangeSpecification(criteria.getFloatMaxBob(), FieldTestServiceClassAndJpaFilteringEntity_.floatMaxBob),
                    buildRangeSpecification(criteria.getDoubleRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.doubleRequiredBob),
                    buildRangeSpecification(criteria.getDoubleMinBob(), FieldTestServiceClassAndJpaFilteringEntity_.doubleMinBob),
                    buildRangeSpecification(criteria.getDoubleMaxBob(), FieldTestServiceClassAndJpaFilteringEntity_.doubleMaxBob),
                    buildRangeSpecification(
                        criteria.getBigDecimalRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.bigDecimalRequiredBob
                    ),
                    buildRangeSpecification(criteria.getBigDecimalMinBob(), FieldTestServiceClassAndJpaFilteringEntity_.bigDecimalMinBob),
                    buildRangeSpecification(criteria.getBigDecimalMaxBob(), FieldTestServiceClassAndJpaFilteringEntity_.bigDecimalMaxBob),
                    buildRangeSpecification(criteria.getLocalDateBob(), FieldTestServiceClassAndJpaFilteringEntity_.localDateBob),
                    buildRangeSpecification(
                        criteria.getLocalDateRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.localDateRequiredBob
                    ),
                    buildRangeSpecification(criteria.getInstantBob(), FieldTestServiceClassAndJpaFilteringEntity_.instantBob),
                    buildRangeSpecification(
                        criteria.getInstanteRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.instanteRequiredBob
                    ),
                    buildRangeSpecification(criteria.getZonedDateTimeBob(), FieldTestServiceClassAndJpaFilteringEntity_.zonedDateTimeBob),
                    buildRangeSpecification(
                        criteria.getZonedDateTimeRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.zonedDateTimeRequiredBob
                    ),
                    buildRangeSpecification(criteria.getLocalTimeBob(), FieldTestServiceClassAndJpaFilteringEntity_.localTimeBob),
                    buildRangeSpecification(
                        criteria.getLocalTimeRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.localTimeRequiredBob
                    ),
                    buildRangeSpecification(criteria.getDurationBob(), FieldTestServiceClassAndJpaFilteringEntity_.durationBob),
                    buildRangeSpecification(
                        criteria.getDurationRequiredBob(),
                        FieldTestServiceClassAndJpaFilteringEntity_.durationRequiredBob
                    ),
                    buildSpecification(criteria.getBooleanBob(), FieldTestServiceClassAndJpaFilteringEntity_.booleanBob),
                    buildSpecification(criteria.getBooleanRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.booleanRequiredBob),
                    buildSpecification(criteria.getEnumBob(), FieldTestServiceClassAndJpaFilteringEntity_.enumBob),
                    buildSpecification(criteria.getEnumRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.enumRequiredBob),
                    buildSpecification(criteria.getUuidBob(), FieldTestServiceClassAndJpaFilteringEntity_.uuidBob),
                    buildSpecification(criteria.getUuidRequiredBob(), FieldTestServiceClassAndJpaFilteringEntity_.uuidRequiredBob)
                )
            );
        }
        return specification;
    }
}
