package com.mycompany.myapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.JpaFilteringOtherSide} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringOtherSideDTO implements Serializable {

    private Long id;

    private String createdBy;

    private Instant createdOn;

    private JpaFilteringRelationshipDTO oneToManyOtherSide;

    private Set<JpaFilteringRelationshipDTO> requiredManyToManyOtherSides = new HashSet<>();

    private Set<JpaFilteringRelationshipDTO> manyToManyOtherSides = new HashSet<>();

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

    public JpaFilteringRelationshipDTO getOneToManyOtherSide() {
        return oneToManyOtherSide;
    }

    public void setOneToManyOtherSide(JpaFilteringRelationshipDTO oneToManyOtherSide) {
        this.oneToManyOtherSide = oneToManyOtherSide;
    }

    public Set<JpaFilteringRelationshipDTO> getRequiredManyToManyOtherSides() {
        return requiredManyToManyOtherSides;
    }

    public void setRequiredManyToManyOtherSides(Set<JpaFilteringRelationshipDTO> requiredManyToManyOtherSides) {
        this.requiredManyToManyOtherSides = requiredManyToManyOtherSides;
    }

    public Set<JpaFilteringRelationshipDTO> getManyToManyOtherSides() {
        return manyToManyOtherSides;
    }

    public void setManyToManyOtherSides(Set<JpaFilteringRelationshipDTO> manyToManyOtherSides) {
        this.manyToManyOtherSides = manyToManyOtherSides;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JpaFilteringOtherSideDTO)) {
            return false;
        }

        JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO = (JpaFilteringOtherSideDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jpaFilteringOtherSideDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringOtherSideDTO{" +
            "id=" + getId() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdOn='" + getCreatedOn() + "'" +
            ", oneToManyOtherSide=" + getOneToManyOtherSide() +
            ", requiredManyToManyOtherSides=" + getRequiredManyToManyOtherSides() +
            ", manyToManyOtherSides=" + getManyToManyOtherSides() +
            "}";
    }
}
