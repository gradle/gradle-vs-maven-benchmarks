package com.mycompany.myapp.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.JpaFilteringOtherSide} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.JpaFilteringOtherSideResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jpa-filtering-other-sides?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringOtherSideCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter createdBy;

    private InstantFilter createdOn;

    private LongFilter requiredOneToOneOtherSideId;

    private LongFilter oneToOneOtherSideId;

    private LongFilter oneToManyOtherSideId;

    private LongFilter requiredManyToManyOtherSideId;

    private LongFilter manyToManyOtherSideId;

    private LongFilter requiredManyToOneOtherSideId;

    private LongFilter manyToOneOtherSideId;

    private Boolean distinct;

    public JpaFilteringOtherSideCriteria() {}

    public JpaFilteringOtherSideCriteria(JpaFilteringOtherSideCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdOn = other.optionalCreatedOn().map(InstantFilter::copy).orElse(null);
        this.requiredOneToOneOtherSideId = other.optionalRequiredOneToOneOtherSideId().map(LongFilter::copy).orElse(null);
        this.oneToOneOtherSideId = other.optionalOneToOneOtherSideId().map(LongFilter::copy).orElse(null);
        this.oneToManyOtherSideId = other.optionalOneToManyOtherSideId().map(LongFilter::copy).orElse(null);
        this.requiredManyToManyOtherSideId = other.optionalRequiredManyToManyOtherSideId().map(LongFilter::copy).orElse(null);
        this.manyToManyOtherSideId = other.optionalManyToManyOtherSideId().map(LongFilter::copy).orElse(null);
        this.requiredManyToOneOtherSideId = other.optionalRequiredManyToOneOtherSideId().map(LongFilter::copy).orElse(null);
        this.manyToOneOtherSideId = other.optionalManyToOneOtherSideId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JpaFilteringOtherSideCriteria copy() {
        return new JpaFilteringOtherSideCriteria(this);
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

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedOn() {
        return createdOn;
    }

    public Optional<InstantFilter> optionalCreatedOn() {
        return Optional.ofNullable(createdOn);
    }

    public InstantFilter createdOn() {
        if (createdOn == null) {
            setCreatedOn(new InstantFilter());
        }
        return createdOn;
    }

    public void setCreatedOn(InstantFilter createdOn) {
        this.createdOn = createdOn;
    }

    public LongFilter getRequiredOneToOneOtherSideId() {
        return requiredOneToOneOtherSideId;
    }

    public Optional<LongFilter> optionalRequiredOneToOneOtherSideId() {
        return Optional.ofNullable(requiredOneToOneOtherSideId);
    }

    public LongFilter requiredOneToOneOtherSideId() {
        if (requiredOneToOneOtherSideId == null) {
            setRequiredOneToOneOtherSideId(new LongFilter());
        }
        return requiredOneToOneOtherSideId;
    }

    public void setRequiredOneToOneOtherSideId(LongFilter requiredOneToOneOtherSideId) {
        this.requiredOneToOneOtherSideId = requiredOneToOneOtherSideId;
    }

    public LongFilter getOneToOneOtherSideId() {
        return oneToOneOtherSideId;
    }

    public Optional<LongFilter> optionalOneToOneOtherSideId() {
        return Optional.ofNullable(oneToOneOtherSideId);
    }

    public LongFilter oneToOneOtherSideId() {
        if (oneToOneOtherSideId == null) {
            setOneToOneOtherSideId(new LongFilter());
        }
        return oneToOneOtherSideId;
    }

    public void setOneToOneOtherSideId(LongFilter oneToOneOtherSideId) {
        this.oneToOneOtherSideId = oneToOneOtherSideId;
    }

    public LongFilter getOneToManyOtherSideId() {
        return oneToManyOtherSideId;
    }

    public Optional<LongFilter> optionalOneToManyOtherSideId() {
        return Optional.ofNullable(oneToManyOtherSideId);
    }

    public LongFilter oneToManyOtherSideId() {
        if (oneToManyOtherSideId == null) {
            setOneToManyOtherSideId(new LongFilter());
        }
        return oneToManyOtherSideId;
    }

    public void setOneToManyOtherSideId(LongFilter oneToManyOtherSideId) {
        this.oneToManyOtherSideId = oneToManyOtherSideId;
    }

    public LongFilter getRequiredManyToManyOtherSideId() {
        return requiredManyToManyOtherSideId;
    }

    public Optional<LongFilter> optionalRequiredManyToManyOtherSideId() {
        return Optional.ofNullable(requiredManyToManyOtherSideId);
    }

    public LongFilter requiredManyToManyOtherSideId() {
        if (requiredManyToManyOtherSideId == null) {
            setRequiredManyToManyOtherSideId(new LongFilter());
        }
        return requiredManyToManyOtherSideId;
    }

    public void setRequiredManyToManyOtherSideId(LongFilter requiredManyToManyOtherSideId) {
        this.requiredManyToManyOtherSideId = requiredManyToManyOtherSideId;
    }

    public LongFilter getManyToManyOtherSideId() {
        return manyToManyOtherSideId;
    }

    public Optional<LongFilter> optionalManyToManyOtherSideId() {
        return Optional.ofNullable(manyToManyOtherSideId);
    }

    public LongFilter manyToManyOtherSideId() {
        if (manyToManyOtherSideId == null) {
            setManyToManyOtherSideId(new LongFilter());
        }
        return manyToManyOtherSideId;
    }

    public void setManyToManyOtherSideId(LongFilter manyToManyOtherSideId) {
        this.manyToManyOtherSideId = manyToManyOtherSideId;
    }

    public LongFilter getRequiredManyToOneOtherSideId() {
        return requiredManyToOneOtherSideId;
    }

    public Optional<LongFilter> optionalRequiredManyToOneOtherSideId() {
        return Optional.ofNullable(requiredManyToOneOtherSideId);
    }

    public LongFilter requiredManyToOneOtherSideId() {
        if (requiredManyToOneOtherSideId == null) {
            setRequiredManyToOneOtherSideId(new LongFilter());
        }
        return requiredManyToOneOtherSideId;
    }

    public void setRequiredManyToOneOtherSideId(LongFilter requiredManyToOneOtherSideId) {
        this.requiredManyToOneOtherSideId = requiredManyToOneOtherSideId;
    }

    public LongFilter getManyToOneOtherSideId() {
        return manyToOneOtherSideId;
    }

    public Optional<LongFilter> optionalManyToOneOtherSideId() {
        return Optional.ofNullable(manyToOneOtherSideId);
    }

    public LongFilter manyToOneOtherSideId() {
        if (manyToOneOtherSideId == null) {
            setManyToOneOtherSideId(new LongFilter());
        }
        return manyToOneOtherSideId;
    }

    public void setManyToOneOtherSideId(LongFilter manyToOneOtherSideId) {
        this.manyToOneOtherSideId = manyToOneOtherSideId;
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
        final JpaFilteringOtherSideCriteria that = (JpaFilteringOtherSideCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdOn, that.createdOn) &&
            Objects.equals(requiredOneToOneOtherSideId, that.requiredOneToOneOtherSideId) &&
            Objects.equals(oneToOneOtherSideId, that.oneToOneOtherSideId) &&
            Objects.equals(oneToManyOtherSideId, that.oneToManyOtherSideId) &&
            Objects.equals(requiredManyToManyOtherSideId, that.requiredManyToManyOtherSideId) &&
            Objects.equals(manyToManyOtherSideId, that.manyToManyOtherSideId) &&
            Objects.equals(requiredManyToOneOtherSideId, that.requiredManyToOneOtherSideId) &&
            Objects.equals(manyToOneOtherSideId, that.manyToOneOtherSideId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            createdBy,
            createdOn,
            requiredOneToOneOtherSideId,
            oneToOneOtherSideId,
            oneToManyOtherSideId,
            requiredManyToManyOtherSideId,
            manyToManyOtherSideId,
            requiredManyToOneOtherSideId,
            manyToOneOtherSideId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringOtherSideCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedOn().map(f -> "createdOn=" + f + ", ").orElse("") +
            optionalRequiredOneToOneOtherSideId().map(f -> "requiredOneToOneOtherSideId=" + f + ", ").orElse("") +
            optionalOneToOneOtherSideId().map(f -> "oneToOneOtherSideId=" + f + ", ").orElse("") +
            optionalOneToManyOtherSideId().map(f -> "oneToManyOtherSideId=" + f + ", ").orElse("") +
            optionalRequiredManyToManyOtherSideId().map(f -> "requiredManyToManyOtherSideId=" + f + ", ").orElse("") +
            optionalManyToManyOtherSideId().map(f -> "manyToManyOtherSideId=" + f + ", ").orElse("") +
            optionalRequiredManyToOneOtherSideId().map(f -> "requiredManyToOneOtherSideId=" + f + ", ").orElse("") +
            optionalManyToOneOtherSideId().map(f -> "manyToOneOtherSideId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
