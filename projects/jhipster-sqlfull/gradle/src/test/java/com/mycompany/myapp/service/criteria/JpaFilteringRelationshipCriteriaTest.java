package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class JpaFilteringRelationshipCriteriaTest {

    @Test
    void newJpaFilteringRelationshipCriteriaHasAllFiltersNullTest() {
        var jpaFilteringRelationshipCriteria = new JpaFilteringRelationshipCriteria();
        assertThat(jpaFilteringRelationshipCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void jpaFilteringRelationshipCriteriaFluentMethodsCreatesFiltersTest() {
        var jpaFilteringRelationshipCriteria = new JpaFilteringRelationshipCriteria();

        setAllFilters(jpaFilteringRelationshipCriteria);

        assertThat(jpaFilteringRelationshipCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void jpaFilteringRelationshipCriteriaCopyCreatesNullFilterTest() {
        var jpaFilteringRelationshipCriteria = new JpaFilteringRelationshipCriteria();
        var copy = jpaFilteringRelationshipCriteria.copy();

        assertThat(jpaFilteringRelationshipCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(jpaFilteringRelationshipCriteria)
        );
    }

    @Test
    void jpaFilteringRelationshipCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var jpaFilteringRelationshipCriteria = new JpaFilteringRelationshipCriteria();
        setAllFilters(jpaFilteringRelationshipCriteria);

        var copy = jpaFilteringRelationshipCriteria.copy();

        assertThat(jpaFilteringRelationshipCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(jpaFilteringRelationshipCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var jpaFilteringRelationshipCriteria = new JpaFilteringRelationshipCriteria();

        assertThat(jpaFilteringRelationshipCriteria).hasToString("JpaFilteringRelationshipCriteria{}");
    }

    private static void setAllFilters(JpaFilteringRelationshipCriteria jpaFilteringRelationshipCriteria) {
        jpaFilteringRelationshipCriteria.id();
        jpaFilteringRelationshipCriteria.createdBy();
        jpaFilteringRelationshipCriteria.createdOn();
        jpaFilteringRelationshipCriteria.requiredOneToOneId();
        jpaFilteringRelationshipCriteria.oneToOneId();
        jpaFilteringRelationshipCriteria.oneToManyId();
        jpaFilteringRelationshipCriteria.requiredManyToOneId();
        jpaFilteringRelationshipCriteria.manyToOneId();
        jpaFilteringRelationshipCriteria.requiredManyToManyId();
        jpaFilteringRelationshipCriteria.manyToManyId();
        jpaFilteringRelationshipCriteria.distinct();
    }

    private static Condition<JpaFilteringRelationshipCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedOn()) &&
                condition.apply(criteria.getRequiredOneToOneId()) &&
                condition.apply(criteria.getOneToOneId()) &&
                condition.apply(criteria.getOneToManyId()) &&
                condition.apply(criteria.getRequiredManyToOneId()) &&
                condition.apply(criteria.getManyToOneId()) &&
                condition.apply(criteria.getRequiredManyToManyId()) &&
                condition.apply(criteria.getManyToManyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<JpaFilteringRelationshipCriteria> copyFiltersAre(
        JpaFilteringRelationshipCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedOn(), copy.getCreatedOn()) &&
                condition.apply(criteria.getRequiredOneToOneId(), copy.getRequiredOneToOneId()) &&
                condition.apply(criteria.getOneToOneId(), copy.getOneToOneId()) &&
                condition.apply(criteria.getOneToManyId(), copy.getOneToManyId()) &&
                condition.apply(criteria.getRequiredManyToOneId(), copy.getRequiredManyToOneId()) &&
                condition.apply(criteria.getManyToOneId(), copy.getManyToOneId()) &&
                condition.apply(criteria.getRequiredManyToManyId(), copy.getRequiredManyToManyId()) &&
                condition.apply(criteria.getManyToManyId(), copy.getManyToManyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
