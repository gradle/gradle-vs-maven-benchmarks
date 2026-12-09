package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FieldTestServiceClassAndJpaFilteringEntityCriteriaTest {

    @Test
    void newFieldTestServiceClassAndJpaFilteringEntityCriteriaHasAllFiltersNullTest() {
        var fieldTestServiceClassAndJpaFilteringEntityCriteria = new FieldTestServiceClassAndJpaFilteringEntityCriteria();
        assertThat(fieldTestServiceClassAndJpaFilteringEntityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fieldTestServiceClassAndJpaFilteringEntityCriteriaFluentMethodsCreatesFiltersTest() {
        var fieldTestServiceClassAndJpaFilteringEntityCriteria = new FieldTestServiceClassAndJpaFilteringEntityCriteria();

        setAllFilters(fieldTestServiceClassAndJpaFilteringEntityCriteria);

        assertThat(fieldTestServiceClassAndJpaFilteringEntityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fieldTestServiceClassAndJpaFilteringEntityCriteriaCopyCreatesNullFilterTest() {
        var fieldTestServiceClassAndJpaFilteringEntityCriteria = new FieldTestServiceClassAndJpaFilteringEntityCriteria();
        var copy = fieldTestServiceClassAndJpaFilteringEntityCriteria.copy();

        assertThat(fieldTestServiceClassAndJpaFilteringEntityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fieldTestServiceClassAndJpaFilteringEntityCriteria)
        );
    }

    @Test
    void fieldTestServiceClassAndJpaFilteringEntityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fieldTestServiceClassAndJpaFilteringEntityCriteria = new FieldTestServiceClassAndJpaFilteringEntityCriteria();
        setAllFilters(fieldTestServiceClassAndJpaFilteringEntityCriteria);

        var copy = fieldTestServiceClassAndJpaFilteringEntityCriteria.copy();

        assertThat(fieldTestServiceClassAndJpaFilteringEntityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fieldTestServiceClassAndJpaFilteringEntityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fieldTestServiceClassAndJpaFilteringEntityCriteria = new FieldTestServiceClassAndJpaFilteringEntityCriteria();

        assertThat(fieldTestServiceClassAndJpaFilteringEntityCriteria).hasToString("FieldTestServiceClassAndJpaFilteringEntityCriteria{}");
    }

    private static void setAllFilters(
        FieldTestServiceClassAndJpaFilteringEntityCriteria fieldTestServiceClassAndJpaFilteringEntityCriteria
    ) {
        fieldTestServiceClassAndJpaFilteringEntityCriteria.id();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.stringBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.stringRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.stringMinlengthBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.stringMaxlengthBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.stringPatternBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.integerBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.integerRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.integerMinBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.integerMaxBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.longBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.longRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.longMinBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.longMaxBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.floatBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.floatRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.floatMinBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.floatMaxBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.doubleRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.doubleMinBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.doubleMaxBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.bigDecimalRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.bigDecimalMinBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.bigDecimalMaxBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.localDateBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.localDateRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.instantBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.instanteRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.zonedDateTimeBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.zonedDateTimeRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.localTimeBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.localTimeRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.durationBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.durationRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.booleanBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.booleanRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.enumBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.enumRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.uuidBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.uuidRequiredBob();
        fieldTestServiceClassAndJpaFilteringEntityCriteria.distinct();
    }

    private static Condition<FieldTestServiceClassAndJpaFilteringEntityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getStringBob()) &&
                condition.apply(criteria.getStringRequiredBob()) &&
                condition.apply(criteria.getStringMinlengthBob()) &&
                condition.apply(criteria.getStringMaxlengthBob()) &&
                condition.apply(criteria.getStringPatternBob()) &&
                condition.apply(criteria.getIntegerBob()) &&
                condition.apply(criteria.getIntegerRequiredBob()) &&
                condition.apply(criteria.getIntegerMinBob()) &&
                condition.apply(criteria.getIntegerMaxBob()) &&
                condition.apply(criteria.getLongBob()) &&
                condition.apply(criteria.getLongRequiredBob()) &&
                condition.apply(criteria.getLongMinBob()) &&
                condition.apply(criteria.getLongMaxBob()) &&
                condition.apply(criteria.getFloatBob()) &&
                condition.apply(criteria.getFloatRequiredBob()) &&
                condition.apply(criteria.getFloatMinBob()) &&
                condition.apply(criteria.getFloatMaxBob()) &&
                condition.apply(criteria.getDoubleRequiredBob()) &&
                condition.apply(criteria.getDoubleMinBob()) &&
                condition.apply(criteria.getDoubleMaxBob()) &&
                condition.apply(criteria.getBigDecimalRequiredBob()) &&
                condition.apply(criteria.getBigDecimalMinBob()) &&
                condition.apply(criteria.getBigDecimalMaxBob()) &&
                condition.apply(criteria.getLocalDateBob()) &&
                condition.apply(criteria.getLocalDateRequiredBob()) &&
                condition.apply(criteria.getInstantBob()) &&
                condition.apply(criteria.getInstanteRequiredBob()) &&
                condition.apply(criteria.getZonedDateTimeBob()) &&
                condition.apply(criteria.getZonedDateTimeRequiredBob()) &&
                condition.apply(criteria.getLocalTimeBob()) &&
                condition.apply(criteria.getLocalTimeRequiredBob()) &&
                condition.apply(criteria.getDurationBob()) &&
                condition.apply(criteria.getDurationRequiredBob()) &&
                condition.apply(criteria.getBooleanBob()) &&
                condition.apply(criteria.getBooleanRequiredBob()) &&
                condition.apply(criteria.getEnumBob()) &&
                condition.apply(criteria.getEnumRequiredBob()) &&
                condition.apply(criteria.getUuidBob()) &&
                condition.apply(criteria.getUuidRequiredBob()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FieldTestServiceClassAndJpaFilteringEntityCriteria> copyFiltersAre(
        FieldTestServiceClassAndJpaFilteringEntityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getStringBob(), copy.getStringBob()) &&
                condition.apply(criteria.getStringRequiredBob(), copy.getStringRequiredBob()) &&
                condition.apply(criteria.getStringMinlengthBob(), copy.getStringMinlengthBob()) &&
                condition.apply(criteria.getStringMaxlengthBob(), copy.getStringMaxlengthBob()) &&
                condition.apply(criteria.getStringPatternBob(), copy.getStringPatternBob()) &&
                condition.apply(criteria.getIntegerBob(), copy.getIntegerBob()) &&
                condition.apply(criteria.getIntegerRequiredBob(), copy.getIntegerRequiredBob()) &&
                condition.apply(criteria.getIntegerMinBob(), copy.getIntegerMinBob()) &&
                condition.apply(criteria.getIntegerMaxBob(), copy.getIntegerMaxBob()) &&
                condition.apply(criteria.getLongBob(), copy.getLongBob()) &&
                condition.apply(criteria.getLongRequiredBob(), copy.getLongRequiredBob()) &&
                condition.apply(criteria.getLongMinBob(), copy.getLongMinBob()) &&
                condition.apply(criteria.getLongMaxBob(), copy.getLongMaxBob()) &&
                condition.apply(criteria.getFloatBob(), copy.getFloatBob()) &&
                condition.apply(criteria.getFloatRequiredBob(), copy.getFloatRequiredBob()) &&
                condition.apply(criteria.getFloatMinBob(), copy.getFloatMinBob()) &&
                condition.apply(criteria.getFloatMaxBob(), copy.getFloatMaxBob()) &&
                condition.apply(criteria.getDoubleRequiredBob(), copy.getDoubleRequiredBob()) &&
                condition.apply(criteria.getDoubleMinBob(), copy.getDoubleMinBob()) &&
                condition.apply(criteria.getDoubleMaxBob(), copy.getDoubleMaxBob()) &&
                condition.apply(criteria.getBigDecimalRequiredBob(), copy.getBigDecimalRequiredBob()) &&
                condition.apply(criteria.getBigDecimalMinBob(), copy.getBigDecimalMinBob()) &&
                condition.apply(criteria.getBigDecimalMaxBob(), copy.getBigDecimalMaxBob()) &&
                condition.apply(criteria.getLocalDateBob(), copy.getLocalDateBob()) &&
                condition.apply(criteria.getLocalDateRequiredBob(), copy.getLocalDateRequiredBob()) &&
                condition.apply(criteria.getInstantBob(), copy.getInstantBob()) &&
                condition.apply(criteria.getInstanteRequiredBob(), copy.getInstanteRequiredBob()) &&
                condition.apply(criteria.getZonedDateTimeBob(), copy.getZonedDateTimeBob()) &&
                condition.apply(criteria.getZonedDateTimeRequiredBob(), copy.getZonedDateTimeRequiredBob()) &&
                condition.apply(criteria.getLocalTimeBob(), copy.getLocalTimeBob()) &&
                condition.apply(criteria.getLocalTimeRequiredBob(), copy.getLocalTimeRequiredBob()) &&
                condition.apply(criteria.getDurationBob(), copy.getDurationBob()) &&
                condition.apply(criteria.getDurationRequiredBob(), copy.getDurationRequiredBob()) &&
                condition.apply(criteria.getBooleanBob(), copy.getBooleanBob()) &&
                condition.apply(criteria.getBooleanRequiredBob(), copy.getBooleanRequiredBob()) &&
                condition.apply(criteria.getEnumBob(), copy.getEnumBob()) &&
                condition.apply(criteria.getEnumRequiredBob(), copy.getEnumRequiredBob()) &&
                condition.apply(criteria.getUuidBob(), copy.getUuidBob()) &&
                condition.apply(criteria.getUuidRequiredBob(), copy.getUuidRequiredBob()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
