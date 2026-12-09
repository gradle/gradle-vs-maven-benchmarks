package com.mycompany.myapp.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.JpaFilteringRelationship} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.JpaFilteringRelationshipResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jpa-filtering-relationships?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringRelationshipCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter createdBy;

    private InstantFilter createdOn;

    private LongFilter requiredOneToOneId;

    private LongFilter oneToOneId;

    private LongFilter oneToManyId;

    private LongFilter requiredManyToOneId;

    private LongFilter manyToOneId;

    private LongFilter requiredManyToManyId;

    private LongFilter manyToManyId;

    private Boolean distinct;

    public JpaFilteringRelationshipCriteria() {}

    public JpaFilteringRelationshipCriteria(JpaFilteringRelationshipCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdOn = other.optionalCreatedOn().map(InstantFilter::copy).orElse(null);
        this.requiredOneToOneId = other.optionalRequiredOneToOneId().map(LongFilter::copy).orElse(null);
        this.oneToOneId = other.optionalOneToOneId().map(LongFilter::copy).orElse(null);
        this.oneToManyId = other.optionalOneToManyId().map(LongFilter::copy).orElse(null);
        this.requiredManyToOneId = other.optionalRequiredManyToOneId().map(LongFilter::copy).orElse(null);
        this.manyToOneId = other.optionalManyToOneId().map(LongFilter::copy).orElse(null);
        this.requiredManyToManyId = other.optionalRequiredManyToManyId().map(LongFilter::copy).orElse(null);
        this.manyToManyId = other.optionalManyToManyId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JpaFilteringRelationshipCriteria copy() {
        return new JpaFilteringRelationshipCriteria(this);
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

    public LongFilter getRequiredOneToOneId() {
        return requiredOneToOneId;
    }

    public Optional<LongFilter> optionalRequiredOneToOneId() {
        return Optional.ofNullable(requiredOneToOneId);
    }

    public LongFilter requiredOneToOneId() {
        if (requiredOneToOneId == null) {
            setRequiredOneToOneId(new LongFilter());
        }
        return requiredOneToOneId;
    }

    public void setRequiredOneToOneId(LongFilter requiredOneToOneId) {
        this.requiredOneToOneId = requiredOneToOneId;
    }

    public LongFilter getOneToOneId() {
        return oneToOneId;
    }

    public Optional<LongFilter> optionalOneToOneId() {
        return Optional.ofNullable(oneToOneId);
    }

    public LongFilter oneToOneId() {
        if (oneToOneId == null) {
            setOneToOneId(new LongFilter());
        }
        return oneToOneId;
    }

    public void setOneToOneId(LongFilter oneToOneId) {
        this.oneToOneId = oneToOneId;
    }

    public LongFilter getOneToManyId() {
        return oneToManyId;
    }

    public Optional<LongFilter> optionalOneToManyId() {
        return Optional.ofNullable(oneToManyId);
    }

    public LongFilter oneToManyId() {
        if (oneToManyId == null) {
            setOneToManyId(new LongFilter());
        }
        return oneToManyId;
    }

    public void setOneToManyId(LongFilter oneToManyId) {
        this.oneToManyId = oneToManyId;
    }

    public LongFilter getRequiredManyToOneId() {
        return requiredManyToOneId;
    }

    public Optional<LongFilter> optionalRequiredManyToOneId() {
        return Optional.ofNullable(requiredManyToOneId);
    }

    public LongFilter requiredManyToOneId() {
        if (requiredManyToOneId == null) {
            setRequiredManyToOneId(new LongFilter());
        }
        return requiredManyToOneId;
    }

    public void setRequiredManyToOneId(LongFilter requiredManyToOneId) {
        this.requiredManyToOneId = requiredManyToOneId;
    }

    public LongFilter getManyToOneId() {
        return manyToOneId;
    }

    public Optional<LongFilter> optionalManyToOneId() {
        return Optional.ofNullable(manyToOneId);
    }

    public LongFilter manyToOneId() {
        if (manyToOneId == null) {
            setManyToOneId(new LongFilter());
        }
        return manyToOneId;
    }

    public void setManyToOneId(LongFilter manyToOneId) {
        this.manyToOneId = manyToOneId;
    }

    public LongFilter getRequiredManyToManyId() {
        return requiredManyToManyId;
    }

    public Optional<LongFilter> optionalRequiredManyToManyId() {
        return Optional.ofNullable(requiredManyToManyId);
    }

    public LongFilter requiredManyToManyId() {
        if (requiredManyToManyId == null) {
            setRequiredManyToManyId(new LongFilter());
        }
        return requiredManyToManyId;
    }

    public void setRequiredManyToManyId(LongFilter requiredManyToManyId) {
        this.requiredManyToManyId = requiredManyToManyId;
    }

    public LongFilter getManyToManyId() {
        return manyToManyId;
    }

    public Optional<LongFilter> optionalManyToManyId() {
        return Optional.ofNullable(manyToManyId);
    }

    public LongFilter manyToManyId() {
        if (manyToManyId == null) {
            setManyToManyId(new LongFilter());
        }
        return manyToManyId;
    }

    public void setManyToManyId(LongFilter manyToManyId) {
        this.manyToManyId = manyToManyId;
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
        final JpaFilteringRelationshipCriteria that = (JpaFilteringRelationshipCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdOn, that.createdOn) &&
            Objects.equals(requiredOneToOneId, that.requiredOneToOneId) &&
            Objects.equals(oneToOneId, that.oneToOneId) &&
            Objects.equals(oneToManyId, that.oneToManyId) &&
            Objects.equals(requiredManyToOneId, that.requiredManyToOneId) &&
            Objects.equals(manyToOneId, that.manyToOneId) &&
            Objects.equals(requiredManyToManyId, that.requiredManyToManyId) &&
            Objects.equals(manyToManyId, that.manyToManyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            createdBy,
            createdOn,
            requiredOneToOneId,
            oneToOneId,
            oneToManyId,
            requiredManyToOneId,
            manyToOneId,
            requiredManyToManyId,
            manyToManyId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringRelationshipCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedOn().map(f -> "createdOn=" + f + ", ").orElse("") +
            optionalRequiredOneToOneId().map(f -> "requiredOneToOneId=" + f + ", ").orElse("") +
            optionalOneToOneId().map(f -> "oneToOneId=" + f + ", ").orElse("") +
            optionalOneToManyId().map(f -> "oneToManyId=" + f + ", ").orElse("") +
            optionalRequiredManyToOneId().map(f -> "requiredManyToOneId=" + f + ", ").orElse("") +
            optionalManyToOneId().map(f -> "manyToOneId=" + f + ", ").orElse("") +
            optionalRequiredManyToManyId().map(f -> "requiredManyToManyId=" + f + ", ").orElse("") +
            optionalManyToManyId().map(f -> "manyToManyId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
