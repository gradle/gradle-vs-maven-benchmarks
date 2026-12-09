package com.mycompany.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.JpaFilteringRelationship} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringRelationshipDTO implements Serializable {

    private Long id;

    private String createdBy;

    private Instant createdOn;

    @NotNull
    private JpaFilteringOtherSideDTO requiredOneToOne;

    private JpaFilteringOtherSideDTO oneToOne;

    private JpaFilteringOtherSideDTO requiredManyToOne;

    private JpaFilteringOtherSideDTO manyToOne;

    @NotNull
    private Set<JpaFilteringOtherSideDTO> requiredManyToManies = new HashSet<>();

    private Set<JpaFilteringOtherSideDTO> manyToManies = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Instant createdOn) {
        this.createdOn = createdOn;
    }

    public JpaFilteringOtherSideDTO getRequiredOneToOne() {
        return requiredOneToOne;
    }

    public void setRequiredOneToOne(JpaFilteringOtherSideDTO requiredOneToOne) {
        this.requiredOneToOne = requiredOneToOne;
    }

    public JpaFilteringOtherSideDTO getOneToOne() {
        return oneToOne;
    }

    public void setOneToOne(JpaFilteringOtherSideDTO oneToOne) {
        this.oneToOne = oneToOne;
    }

    public JpaFilteringOtherSideDTO getRequiredManyToOne() {
        return requiredManyToOne;
    }

    public void setRequiredManyToOne(JpaFilteringOtherSideDTO requiredManyToOne) {
        this.requiredManyToOne = requiredManyToOne;
    }

    public JpaFilteringOtherSideDTO getManyToOne() {
        return manyToOne;
    }

    public void setManyToOne(JpaFilteringOtherSideDTO manyToOne) {
        this.manyToOne = manyToOne;
    }

    public Set<JpaFilteringOtherSideDTO> getRequiredManyToManies() {
        return requiredManyToManies;
    }

    public void setRequiredManyToManies(Set<JpaFilteringOtherSideDTO> requiredManyToManies) {
        this.requiredManyToManies = requiredManyToManies;
    }

    public Set<JpaFilteringOtherSideDTO> getManyToManies() {
        return manyToManies;
    }

    public void setManyToManies(Set<JpaFilteringOtherSideDTO> manyToManies) {
        this.manyToManies = manyToManies;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JpaFilteringRelationshipDTO)) {
            return false;
        }

        JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO = (JpaFilteringRelationshipDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jpaFilteringRelationshipDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringRelationshipDTO{" +
            "id=" + getId() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdOn='" + getCreatedOn() + "'" +
            ", requiredOneToOne=" + getRequiredOneToOne() +
            ", oneToOne=" + getOneToOne() +
            ", requiredManyToOne=" + getRequiredManyToOne() +
            ", manyToOne=" + getManyToOne() +
            ", requiredManyToManies=" + getRequiredManyToManies() +
            ", manyToManies=" + getManyToManies() +
            "}";
    }
}
