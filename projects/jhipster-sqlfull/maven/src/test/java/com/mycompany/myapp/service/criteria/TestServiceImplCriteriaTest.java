package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TestServiceImplCriteriaTest {

    @Test
    void newTestServiceImplCriteriaHasAllFiltersNullTest() {
        var testServiceImplCriteria = new TestServiceImplCriteria();
        assertThat(testServiceImplCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void testServiceImplCriteriaFluentMethodsCreatesFiltersTest() {
        var testServiceImplCriteria = new TestServiceImplCriteria();

        setAllFilters(testServiceImplCriteria);

        assertThat(testServiceImplCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void testServiceImplCriteriaCopyCreatesNullFilterTest() {
        var testServiceImplCriteria = new TestServiceImplCriteria();
        var copy = testServiceImplCriteria.copy();

        assertThat(testServiceImplCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(testServiceImplCriteria)
        );
    }

    @Test
    void testServiceImplCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var testServiceImplCriteria = new TestServiceImplCriteria();
        setAllFilters(testServiceImplCriteria);

        var copy = testServiceImplCriteria.copy();

        assertThat(testServiceImplCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(testServiceImplCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var testServiceImplCriteria = new TestServiceImplCriteria();

        assertThat(testServiceImplCriteria).hasToString("TestServiceImplCriteria{}");
    }

    private static void setAllFilters(TestServiceImplCriteria testServiceImplCriteria) {
        testServiceImplCriteria.id();
        testServiceImplCriteria.testManyToOneId();
        testServiceImplCriteria.testManyToManyId();
        testServiceImplCriteria.testOneToOneId();
        testServiceImplCriteria.userOneToManyId();
        testServiceImplCriteria.userManyToManyId();
        testServiceImplCriteria.userOneToOneId();
        testServiceImplCriteria.distinct();
    }

    private static Condition<TestServiceImplCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<TestServiceImplCriteria> copyFiltersAre(
        TestServiceImplCriteria copy,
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
