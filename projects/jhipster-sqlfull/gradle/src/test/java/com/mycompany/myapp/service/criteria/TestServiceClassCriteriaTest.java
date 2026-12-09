package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TestServiceClassCriteriaTest {

    @Test
    void newTestServiceClassCriteriaHasAllFiltersNullTest() {
        var testServiceClassCriteria = new TestServiceClassCriteria();
        assertThat(testServiceClassCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void testServiceClassCriteriaFluentMethodsCreatesFiltersTest() {
        var testServiceClassCriteria = new TestServiceClassCriteria();

        setAllFilters(testServiceClassCriteria);

        assertThat(testServiceClassCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void testServiceClassCriteriaCopyCreatesNullFilterTest() {
        var testServiceClassCriteria = new TestServiceClassCriteria();
        var copy = testServiceClassCriteria.copy();

        assertThat(testServiceClassCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(testServiceClassCriteria)
        );
    }

    @Test
    void testServiceClassCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var testServiceClassCriteria = new TestServiceClassCriteria();
        setAllFilters(testServiceClassCriteria);

        var copy = testServiceClassCriteria.copy();

        assertThat(testServiceClassCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(testServiceClassCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var testServiceClassCriteria = new TestServiceClassCriteria();

        assertThat(testServiceClassCriteria).hasToString("TestServiceClassCriteria{}");
    }

    private static void setAllFilters(TestServiceClassCriteria testServiceClassCriteria) {
        testServiceClassCriteria.id();
        testServiceClassCriteria.testManyToOneId();
        testServiceClassCriteria.testManyToManyId();
        testServiceClassCriteria.testOneToOneId();
        testServiceClassCriteria.userOneToManyId();
        testServiceClassCriteria.userManyToManyId();
        testServiceClassCriteria.userOneToOneId();
        testServiceClassCriteria.distinct();
    }

    private static Condition<TestServiceClassCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTestManyToOneId()) &&
                condition.apply(criteria.getTestManyToManyId()) &&
                condition.apply(criteria.getTestOneToOneId()) &&
                condition.apply(criteria.getUserOneToManyId()) &&
                condition.apply(criteria.getUserManyToManyId()) &&
                condition.apply(criteria.getUserOneToOneId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TestServiceClassCriteria> copyFiltersAre(
        TestServiceClassCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTestManyToOneId(), copy.getTestManyToOneId()) &&
                condition.apply(criteria.getTestManyToManyId(), copy.getTestManyToManyId()) &&
                condition.apply(criteria.getTestOneToOneId(), copy.getTestOneToOneId()) &&
                condition.apply(criteria.getUserOneToManyId(), copy.getUserOneToManyId()) &&
                condition.apply(criteria.getUserManyToManyId(), copy.getUserManyToManyId()) &&
                condition.apply(criteria.getUserOneToOneId(), copy.getUserOneToOneId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
