package com.mycompany.myapp.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.TestServiceClass} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.TestServiceClassResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /test-service-classes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestServiceClassCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LongFilter testManyToOneId;

    private LongFilter testManyToManyId;

    private LongFilter testOneToOneId;

    private LongFilter userOneToManyId;

    private LongFilter userManyToManyId;

    private LongFilter userOneToOneId;

    private Boolean distinct;

    public TestServiceClassCriteria() {}

    public TestServiceClassCriteria(TestServiceClassCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.testManyToOneId = other.optionalTestManyToOneId().map(LongFilter::copy).orElse(null);
        this.testManyToManyId = other.optionalTestManyToManyId().map(LongFilter::copy).orElse(null);
        this.testOneToOneId = other.optionalTestOneToOneId().map(LongFilter::copy).orElse(null);
        this.userOneToManyId = other.optionalUserOneToManyId().map(LongFilter::copy).orElse(null);
        this.userManyToManyId = other.optionalUserManyToManyId().map(LongFilter::copy).orElse(null);
        this.userOneToOneId = other.optionalUserOneToOneId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TestServiceClassCriteria copy() {
        return new TestServiceClassCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getTestManyToOneId() {
        return testManyToOneId;
    }

    public Optional<LongFilter> optionalTestManyToOneId() {
        return Optional.ofNullable(testManyToOneId);
    }

    public LongFilter testManyToOneId() {
        if (testManyToOneId == null) {
            setTestManyToOneId(new LongFilter());
        }
        return testManyToOneId;
    }

    public void setTestManyToOneId(LongFilter testManyToOneId) {
        this.testManyToOneId = testManyToOneId;
    }

    public LongFilter getTestManyToManyId() {
        return testManyToManyId;
    }

    public Optional<LongFilter> optionalTestManyToManyId() {
        return Optional.ofNullable(testManyToManyId);
    }

    public LongFilter testManyToManyId() {
        if (testManyToManyId == null) {
            setTestManyToManyId(new LongFilter());
        }
        return testManyToManyId;
    }

    public void setTestManyToManyId(LongFilter testManyToManyId) {
        this.testManyToManyId = testManyToManyId;
    }

    public LongFilter getTestOneToOneId() {
        return testOneToOneId;
    }

    public Optional<LongFilter> optionalTestOneToOneId() {
        return Optional.ofNullable(testOneToOneId);
    }

    public LongFilter testOneToOneId() {
        if (testOneToOneId == null) {
            setTestOneToOneId(new LongFilter());
        }
        return testOneToOneId;
    }

    public void setTestOneToOneId(LongFilter testOneToOneId) {
        this.testOneToOneId = testOneToOneId;
    }

    public LongFilter getUserOneToManyId() {
        return userOneToManyId;
    }

    public Optional<LongFilter> optionalUserOneToManyId() {
        return Optional.ofNullable(userOneToManyId);
    }

    public LongFilter userOneToManyId() {
        if (userOneToManyId == null) {
            setUserOneToManyId(new LongFilter());
        }
        return userOneToManyId;
    }

    public void setUserOneToManyId(LongFilter userOneToManyId) {
        this.userOneToManyId = userOneToManyId;
    }

    public LongFilter getUserManyToManyId() {
        return userManyToManyId;
    }

    public Optional<LongFilter> optionalUserManyToManyId() {
        return Optional.ofNullable(userManyToManyId);
    }

    public LongFilter userManyToManyId() {
        if (userManyToManyId == null) {
            setUserManyToManyId(new LongFilter());
        }
        return userManyToManyId;
    }

    public void setUserManyToManyId(LongFilter userManyToManyId) {
        this.userManyToManyId = userManyToManyId;
    }

    public LongFilter getUserOneToOneId() {
        return userOneToOneId;
    }

    public Optional<LongFilter> optionalUserOneToOneId() {
        return Optional.ofNullable(userOneToOneId);
    }

    public LongFilter userOneToOneId() {
        if (userOneToOneId == null) {
            setUserOneToOneId(new LongFilter());
        }
        return userOneToOneId;
    }

    public void setUserOneToOneId(LongFilter userOneToOneId) {
        this.userOneToOneId = userOneToOneId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final TestServiceClassCriteria that = (TestServiceClassCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(testManyToOneId, that.testManyToOneId) &&
            Objects.equals(testManyToManyId, that.testManyToManyId) &&
            Objects.equals(testOneToOneId, that.testOneToOneId) &&
            Objects.equals(userOneToManyId, that.userOneToManyId) &&
            Objects.equals(userManyToManyId, that.userManyToManyId) &&
            Objects.equals(userOneToOneId, that.userOneToOneId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            testManyToOneId,
            testManyToManyId,
            testOneToOneId,
            userOneToManyId,
            userManyToManyId,
            userOneToOneId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestServiceClassCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTestManyToOneId().map(f -> "testManyToOneId=" + f + ", ").orElse("") +
            optionalTestManyToManyId().map(f -> "testManyToManyId=" + f + ", ").orElse("") +
            optionalTestOneToOneId().map(f -> "testOneToOneId=" + f + ", ").orElse("") +
            optionalUserOneToManyId().map(f -> "userOneToManyId=" + f + ", ").orElse("") +
            optionalUserManyToManyId().map(f -> "userManyToManyId=" + f + ", ").orElse("") +
            optionalUserOneToOneId().map(f -> "userOneToOneId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
