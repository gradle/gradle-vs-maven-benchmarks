package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TestTwoRelationshipsSameEntity.
 */
@Entity
@Table(name = "test_multiple_rel")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestTwoRelationshipsSameEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "testManyToOnes",
            "testManyToManies",
            "testOneToOne",
            "userOneToMany",
            "userManyToManies",
            "userOneToOne",
            "testCustomTableNames",
            "firstTestTwoRelationshipsSameEntities",
            "secondTestTwoRelationshipsSameEntities",
        },
        allowSetters = true
    )
    private TestEntity firstRelationship;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "testManyToOnes",
            "testManyToManies",
            "testOneToOne",
            "userOneToMany",
            "userManyToManies",
            "userOneToOne",
            "testCustomTableNames",
            "firstTestTwoRelationshipsSameEntities",
            "secondTestTwoRelationshipsSameEntities",
        },
        allowSetters = true
    )
    private TestEntity secondRelationship;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User userOne;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User userTwo;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "divisionsPlaces", "preferredPlaces", "firstTestTwoRelationshipsSameEntities", "secondTestTwoRelationshipsSameEntities" },
        allowSetters = true
    )
    private Division firstUniqueRequiredRelation;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "divisionsPlaces", "preferredPlaces", "firstTestTwoRelationshipsSameEntities", "secondTestTwoRelationshipsSameEntities" },
        allowSetters = true
    )
    private Division secondUniqueRequiredRelation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestTwoRelationshipsSameEntity id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestEntity getFirstRelationship() {
        return this.firstRelationship;
    }

    public void setFirstRelationship(TestEntity testEntity) {
        this.firstRelationship = testEntity;
    }

    public TestTwoRelationshipsSameEntity firstRelationship(TestEntity testEntity) {
        this.setFirstRelationship(testEntity);
        return this;
    }

    public TestEntity getSecondRelationship() {
        return this.secondRelationship;
    }

    public void setSecondRelationship(TestEntity testEntity) {
        this.secondRelationship = testEntity;
    }

    public TestTwoRelationshipsSameEntity secondRelationship(TestEntity testEntity) {
        this.setSecondRelationship(testEntity);
        return this;
    }

    public User getUserOne() {
        return this.userOne;
    }

    public void setUserOne(User user) {
        this.userOne = user;
    }

    public TestTwoRelationshipsSameEntity userOne(User user) {
        this.setUserOne(user);
        return this;
    }

    public User getUserTwo() {
        return this.userTwo;
    }

    public void setUserTwo(User user) {
        this.userTwo = user;
    }

    public TestTwoRelationshipsSameEntity userTwo(User user) {
        this.setUserTwo(user);
        return this;
    }

    public Division getFirstUniqueRequiredRelation() {
        return this.firstUniqueRequiredRelation;
    }

    public void setFirstUniqueRequiredRelation(Division division) {
        this.firstUniqueRequiredRelation = division;
    }

    public TestTwoRelationshipsSameEntity firstUniqueRequiredRelation(Division division) {
        this.setFirstUniqueRequiredRelation(division);
        return this;
    }

    public Division getSecondUniqueRequiredRelation() {
        return this.secondUniqueRequiredRelation;
    }

    public void setSecondUniqueRequiredRelation(Division division) {
        this.secondUniqueRequiredRelation = division;
    }

    public TestTwoRelationshipsSameEntity secondUniqueRequiredRelation(Division division) {
        this.setSecondUniqueRequiredRelation(division);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestTwoRelationshipsSameEntity)) {
            return false;
        }
        return getId() != null && getId().equals(((TestTwoRelationshipsSameEntity) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestTwoRelationshipsSameEntity{" +
            "id=" + getId() +
            "}";
    }
}
