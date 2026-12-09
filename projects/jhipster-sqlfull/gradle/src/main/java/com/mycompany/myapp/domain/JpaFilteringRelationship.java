package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A JpaFilteringRelationship.
 */
@Entity
@Table(name = "jpa_filtering_relationship")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringRelationship implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_on")
    private Instant createdOn;

    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private JpaFilteringOtherSide requiredOneToOne;

    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private JpaFilteringOtherSide oneToOne;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "oneToManyOtherSide")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    private Set<JpaFilteringOtherSide> oneToManies = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    private JpaFilteringOtherSide requiredManyToOne;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    private JpaFilteringOtherSide manyToOne;

    @ManyToMany(fetch = FetchType.LAZY)
    @NotNull
    @JoinTable(
        name = "rel_jpa_filtering_relationship__required_many_to_many",
        joinColumns = @JoinColumn(name = "jpa_filtering_relationship_id"),
        inverseJoinColumns = @JoinColumn(name = "required_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    private Set<JpaFilteringOtherSide> requiredManyToManies = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_jpa_filtering_relationship__many_to_many",
        joinColumns = @JoinColumn(name = "jpa_filtering_relationship_id"),
        inverseJoinColumns = @JoinColumn(name = "many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "requiredOneToOneOtherSide",
            "oneToOneOtherSide",
            "oneToManyOtherSide",
            "requiredManyToManyOtherSides",
            "manyToManyOtherSides",
            "requiredManyToOneOtherSides",
            "manyToOneOtherSides",
        },
        allowSetters = true
    )
    private Set<JpaFilteringOtherSide> manyToManies = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public JpaFilteringRelationship id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public JpaFilteringRelationship createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedOn() {
        return this.createdOn;
    }

    public JpaFilteringRelationship createdOn(Instant createdOn) {
        this.setCreatedOn(createdOn);
        return this;
    }

    public void setCreatedOn(Instant createdOn) {
        this.createdOn = createdOn;
    }

    public JpaFilteringOtherSide getRequiredOneToOne() {
        return this.requiredOneToOne;
    }

    public void setRequiredOneToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.requiredOneToOne = jpaFilteringOtherSide;
    }

    public JpaFilteringRelationship requiredOneToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.setRequiredOneToOne(jpaFilteringOtherSide);
        return this;
    }

    public JpaFilteringOtherSide getOneToOne() {
        return this.oneToOne;
    }

    public void setOneToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.oneToOne = jpaFilteringOtherSide;
    }

    public JpaFilteringRelationship oneToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.setOneToOne(jpaFilteringOtherSide);
        return this;
    }

    public Set<JpaFilteringOtherSide> getOneToManies() {
        return this.oneToManies;
    }

    public void setOneToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        if (this.oneToManies != null) {
            this.oneToManies.forEach(i -> i.setOneToManyOtherSide(null));
        }
        if (jpaFilteringOtherSides != null) {
            jpaFilteringOtherSides.forEach(i -> i.setOneToManyOtherSide(this));
        }
        this.oneToManies = jpaFilteringOtherSides;
    }

    public JpaFilteringRelationship oneToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        this.setOneToManies(jpaFilteringOtherSides);
        return this;
    }

    public JpaFilteringRelationship addOneToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.oneToManies.add(jpaFilteringOtherSide);
        jpaFilteringOtherSide.setOneToManyOtherSide(this);
        return this;
    }

    public JpaFilteringRelationship removeOneToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.oneToManies.remove(jpaFilteringOtherSide);
        jpaFilteringOtherSide.setOneToManyOtherSide(null);
        return this;
    }

    public JpaFilteringOtherSide getRequiredManyToOne() {
        return this.requiredManyToOne;
    }

    public void setRequiredManyToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.requiredManyToOne = jpaFilteringOtherSide;
    }

    public JpaFilteringRelationship requiredManyToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.setRequiredManyToOne(jpaFilteringOtherSide);
        return this;
    }

    public JpaFilteringOtherSide getManyToOne() {
        return this.manyToOne;
    }

    public void setManyToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.manyToOne = jpaFilteringOtherSide;
    }

    public JpaFilteringRelationship manyToOne(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.setManyToOne(jpaFilteringOtherSide);
        return this;
    }

    public Set<JpaFilteringOtherSide> getRequiredManyToManies() {
        return this.requiredManyToManies;
    }

    public void setRequiredManyToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        this.requiredManyToManies = jpaFilteringOtherSides;
    }

    public JpaFilteringRelationship requiredManyToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        this.setRequiredManyToManies(jpaFilteringOtherSides);
        return this;
    }

    public JpaFilteringRelationship addRequiredManyToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.requiredManyToManies.add(jpaFilteringOtherSide);
        return this;
    }

    public JpaFilteringRelationship removeRequiredManyToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.requiredManyToManies.remove(jpaFilteringOtherSide);
        return this;
    }

    public Set<JpaFilteringOtherSide> getManyToManies() {
        return this.manyToManies;
    }

    public void setManyToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        this.manyToManies = jpaFilteringOtherSides;
    }

    public JpaFilteringRelationship manyToManies(Set<JpaFilteringOtherSide> jpaFilteringOtherSides) {
        this.setManyToManies(jpaFilteringOtherSides);
        return this;
    }

    public JpaFilteringRelationship addManyToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.manyToManies.add(jpaFilteringOtherSide);
        return this;
    }

    public JpaFilteringRelationship removeManyToMany(JpaFilteringOtherSide jpaFilteringOtherSide) {
        this.manyToManies.remove(jpaFilteringOtherSide);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JpaFilteringRelationship)) {
            return false;
        }
        return getId() != null && getId().equals(((JpaFilteringRelationship) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringRelationship{" +
            "id=" + getId() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdOn='" + getCreatedOn() + "'" +
            "}";
    }
}
