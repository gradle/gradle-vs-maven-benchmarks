package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A JpaFilteringOtherSide.
 */
@Entity
@Table(name = "jpa_filtering_other_side")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JpaFilteringOtherSide implements Serializable {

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
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "requiredOneToOne")
    private JpaFilteringRelationship requiredOneToOneOtherSide;

    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "oneToOne")
    private JpaFilteringRelationship oneToOneOtherSide;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    private JpaFilteringRelationship oneToManyOtherSide;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "requiredManyToManies")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    private Set<JpaFilteringRelationship> requiredManyToManyOtherSides = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "manyToManies")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    private Set<JpaFilteringRelationship> manyToManyOtherSides = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "requiredManyToOne")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    private Set<JpaFilteringRelationship> requiredManyToOneOtherSides = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "manyToOne")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "requiredOneToOne", "oneToOne", "oneToManies", "requiredManyToOne", "manyToOne", "requiredManyToManies", "manyToManies" },
        allowSetters = true
    )
    private Set<JpaFilteringRelationship> manyToOneOtherSides = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public JpaFilteringOtherSide id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public JpaFilteringOtherSide createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedOn() {
        return this.createdOn;
    }

    public JpaFilteringOtherSide createdOn(Instant createdOn) {
        this.setCreatedOn(createdOn);
        return this;
    }

    public void setCreatedOn(Instant createdOn) {
        this.createdOn = createdOn;
    }

    public JpaFilteringRelationship getRequiredOneToOneOtherSide() {
        return this.requiredOneToOneOtherSide;
    }

    public void setRequiredOneToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        if (this.requiredOneToOneOtherSide != null) {
            this.requiredOneToOneOtherSide.setRequiredOneToOne(null);
        }
        if (jpaFilteringRelationship != null) {
            jpaFilteringRelationship.setRequiredOneToOne(this);
        }
        this.requiredOneToOneOtherSide = jpaFilteringRelationship;
    }

    public JpaFilteringOtherSide requiredOneToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.setRequiredOneToOneOtherSide(jpaFilteringRelationship);
        return this;
    }

    public JpaFilteringRelationship getOneToOneOtherSide() {
        return this.oneToOneOtherSide;
    }

    public void setOneToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        if (this.oneToOneOtherSide != null) {
            this.oneToOneOtherSide.setOneToOne(null);
        }
        if (jpaFilteringRelationship != null) {
            jpaFilteringRelationship.setOneToOne(this);
        }
        this.oneToOneOtherSide = jpaFilteringRelationship;
    }

    public JpaFilteringOtherSide oneToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.setOneToOneOtherSide(jpaFilteringRelationship);
        return this;
    }

    public JpaFilteringRelationship getOneToManyOtherSide() {
        return this.oneToManyOtherSide;
    }

    public void setOneToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.oneToManyOtherSide = jpaFilteringRelationship;
    }

    public JpaFilteringOtherSide oneToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.setOneToManyOtherSide(jpaFilteringRelationship);
        return this;
    }

    public Set<JpaFilteringRelationship> getRequiredManyToManyOtherSides() {
        return this.requiredManyToManyOtherSides;
    }

    public void setRequiredManyToManyOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        if (this.requiredManyToManyOtherSides != null) {
            this.requiredManyToManyOtherSides.forEach(i -> i.removeRequiredManyToMany(this));
        }
        if (jpaFilteringRelationships != null) {
            jpaFilteringRelationships.forEach(i -> i.addRequiredManyToMany(this));
        }
        this.requiredManyToManyOtherSides = jpaFilteringRelationships;
    }

    public JpaFilteringOtherSide requiredManyToManyOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        this.setRequiredManyToManyOtherSides(jpaFilteringRelationships);
        return this;
    }

    public JpaFilteringOtherSide addRequiredManyToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.requiredManyToManyOtherSides.add(jpaFilteringRelationship);
        jpaFilteringRelationship.getRequiredManyToManies().add(this);
        return this;
    }

    public JpaFilteringOtherSide removeRequiredManyToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.requiredManyToManyOtherSides.remove(jpaFilteringRelationship);
        jpaFilteringRelationship.getRequiredManyToManies().remove(this);
        return this;
    }

    public Set<JpaFilteringRelationship> getManyToManyOtherSides() {
        return this.manyToManyOtherSides;
    }

    public void setManyToManyOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        if (this.manyToManyOtherSides != null) {
            this.manyToManyOtherSides.forEach(i -> i.removeManyToMany(this));
        }
        if (jpaFilteringRelationships != null) {
            jpaFilteringRelationships.forEach(i -> i.addManyToMany(this));
        }
        this.manyToManyOtherSides = jpaFilteringRelationships;
    }

    public JpaFilteringOtherSide manyToManyOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        this.setManyToManyOtherSides(jpaFilteringRelationships);
        return this;
    }

    public JpaFilteringOtherSide addManyToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.manyToManyOtherSides.add(jpaFilteringRelationship);
        jpaFilteringRelationship.getManyToManies().add(this);
        return this;
    }

    public JpaFilteringOtherSide removeManyToManyOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.manyToManyOtherSides.remove(jpaFilteringRelationship);
        jpaFilteringRelationship.getManyToManies().remove(this);
        return this;
    }

    public Set<JpaFilteringRelationship> getRequiredManyToOneOtherSides() {
        return this.requiredManyToOneOtherSides;
    }

    public void setRequiredManyToOneOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        if (this.requiredManyToOneOtherSides != null) {
            this.requiredManyToOneOtherSides.forEach(i -> i.setRequiredManyToOne(null));
        }
        if (jpaFilteringRelationships != null) {
            jpaFilteringRelationships.forEach(i -> i.setRequiredManyToOne(this));
        }
        this.requiredManyToOneOtherSides = jpaFilteringRelationships;
    }

    public JpaFilteringOtherSide requiredManyToOneOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        this.setRequiredManyToOneOtherSides(jpaFilteringRelationships);
        return this;
    }

    public JpaFilteringOtherSide addRequiredManyToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.requiredManyToOneOtherSides.add(jpaFilteringRelationship);
        jpaFilteringRelationship.setRequiredManyToOne(this);
        return this;
    }

    public JpaFilteringOtherSide removeRequiredManyToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.requiredManyToOneOtherSides.remove(jpaFilteringRelationship);
        jpaFilteringRelationship.setRequiredManyToOne(null);
        return this;
    }

    public Set<JpaFilteringRelationship> getManyToOneOtherSides() {
        return this.manyToOneOtherSides;
    }

    public void setManyToOneOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        if (this.manyToOneOtherSides != null) {
            this.manyToOneOtherSides.forEach(i -> i.setManyToOne(null));
        }
        if (jpaFilteringRelationships != null) {
            jpaFilteringRelationships.forEach(i -> i.setManyToOne(this));
        }
        this.manyToOneOtherSides = jpaFilteringRelationships;
    }

    public JpaFilteringOtherSide manyToOneOtherSides(Set<JpaFilteringRelationship> jpaFilteringRelationships) {
        this.setManyToOneOtherSides(jpaFilteringRelationships);
        return this;
    }

    public JpaFilteringOtherSide addManyToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.manyToOneOtherSides.add(jpaFilteringRelationship);
        jpaFilteringRelationship.setManyToOne(this);
        return this;
    }

    public JpaFilteringOtherSide removeManyToOneOtherSide(JpaFilteringRelationship jpaFilteringRelationship) {
        this.manyToOneOtherSides.remove(jpaFilteringRelationship);
        jpaFilteringRelationship.setManyToOne(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JpaFilteringOtherSide)) {
            return false;
        }
        return getId() != null && getId().equals(((JpaFilteringOtherSide) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JpaFilteringOtherSide{" +
            "id=" + getId() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdOn='" + getCreatedOn() + "'" +
            "}";
    }
}
