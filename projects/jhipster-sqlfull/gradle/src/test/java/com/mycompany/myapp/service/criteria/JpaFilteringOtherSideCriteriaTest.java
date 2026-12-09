package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class JpaFilteringOtherSideCriteriaTest {

    @Test
    void newJpaFilteringOtherSideCriteriaHasAllFiltersNullTest() {
        var jpaFilteringOtherSideCriteria = new JpaFilteringOtherSideCriteria();
        assertThat(jpaFilteringOtherSideCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void jpaFilteringOtherSideCriteriaFluentMethodsCreatesFiltersTest() {
        var jpaFilteringOtherSideCriteria = new JpaFilteringOtherSideCriteria();

        setAllFilters(jpaFilteringOtherSideCriteria);

        assertThat(jpaFilteringOtherSideCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void jpaFilteringOtherSideCriteriaCopyCreatesNullFilterTest() {
        var jpaFilteringOtherSideCriteria = new JpaFilteringOtherSideCriteria();
        var copy = jpaFilteringOtherSideCriteria.copy();

        assertThat(jpaFilteringOtherSideCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(jpaFilteringOtherSideCriteria)
        );
    }

    @Test
    void jpaFilteringOtherSideCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var jpaFilteringOtherSideCriteria = new JpaFilteringOtherSideCriteria();
        setAllFilters(jpaFilteringOtherSideCriteria);

        var copy = jpaFilteringOtherSideCriteria.copy();

        assertThat(jpaFilteringOtherSideCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(jpaFilteringOtherSideCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var jpaFilteringOtherSideCriteria = new JpaFilteringOtherSideCriteria();

        assertThat(jpaFilteringOtherSideCriteria).hasToString("JpaFilteringOtherSideCriteria{}");
    }

    private static void setAllFilters(JpaFilteringOtherSideCriteria jpaFilteringOtherSideCriteria) {
        jpaFilteringOtherSideCriteria.id();
        jpaFilteringOtherSideCriteria.createdBy();
        jpaFilteringOtherSideCriteria.createdOn();
        jpaFilteringOtherSideCriteria.requiredOneToOneOtherSideId();
        jpaFilteringOtherSideCriteria.oneToOneOtherSideId();
        jpaFilteringOtherSideCriteria.oneToManyOtherSideId();
        jpaFilteringOtherSideCriteria.requiredManyToManyOtherSideId();
        jpaFilteringOtherSideCriteria.manyToManyOtherSideId();
        jpaFilteringOtherSideCriteria.requiredManyToOneOtherSideId();
        jpaFilteringOtherSideCriteria.manyToOneOtherSideId();
        jpaFilteringOtherSideCriteria.distinct();
    }

    private static Condition<JpaFilteringOtherSideCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedOn()) &&
                condition.apply(criteria.getRequiredOneToOneOtherSideId()) &&
                condition.apply(criteria.getOneToOneOtherSideId()) &&
                condition.apply(criteria.getOneToManyOtherSideId()) &&
                condition.apply(criteria.getRequiredManyToManyOtherSideId()) &&
                condition.apply(criteria.getManyToManyOtherSideId()) &&
                condition.apply(criteria.getRequiredManyToOneOtherSideId()) &&
                condition.apply(criteria.getManyToOneOtherSideId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<JpaFilteringOtherSideCriteria> copyFiltersAre(
        JpaFilteringOtherSideCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedOn(), copy.getCreatedOn()) &&
                condition.apply(criteria.getRequiredOneToOneOtherSideId(), copy.getRequiredOneToOneOtherSideId()) &&
                condition.apply(criteria.getOneToOneOtherSideId(), copy.getOneToOneOtherSideId()) &&
                condition.apply(criteria.getOneToManyOtherSideId(), copy.getOneToManyOtherSideId()) &&
                condition.apply(criteria.getRequiredManyToManyOtherSideId(), copy.getRequiredManyToManyOtherSideId()) &&
                condition.apply(criteria.getManyToManyOtherSideId(), copy.getManyToManyOtherSideId()) &&
                condition.apply(criteria.getRequiredManyToOneOtherSideId(), copy.getRequiredManyToOneOtherSideId()) &&
                condition.apply(criteria.getManyToOneOtherSideId(), copy.getManyToOneOtherSideId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
