package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TestEntity.
 */
@Entity
@Table(name = "test_entity")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testEntity")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testEntity",
            "testServiceClass",
            "testServiceImpl",
            "testInfiniteScroll",
            "testPagination",
            "testCustomTableName",
            "superMegaLargeTestEntity",
        },
        allowSetters = true
    )
    private Set<TestManyToOne> testManyToOnes = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "testEntities")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testEntities",
            "testServiceClasses",
            "testServiceImpls",
            "testInfiniteScrolls",
            "testPaginations",
            "testCustomTableNames",
            "superMegaLargeTestEntities",
        },
        allowSetters = true
    )
    private Set<TestManyToMany> testManyToManies = new HashSet<>();

    @JsonIgnoreProperties(
        value = {
            "testEntity",
            "testServiceClass",
            "testServiceImpl",
            "testInfiniteScroll",
            "testPagination",
            "testCustomTableName",
            "superMegaLargeTestEntity",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "testEntity")
    private TestOneToOne testOneToOne;

    @ManyToOne(optional = false)
    @NotNull
    private User userOneToMany;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_entity__user_many_to_many",
        joinColumns = @JoinColumn(name = "test_entity_id"),
        inverseJoinColumns = @JoinColumn(name = "user_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    private Set<User> userManyToManies = new HashSet<>();

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User userOneToOne;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testEntity")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testManyToOnes",
            "testManyToManies",
            "testOneToOne",
            "testEntity",
            "userOneToMany",
            "userManyToManies",
            "userOneToOne",
            "superMegaLargeTestEntity",
        },
        allowSetters = true
    )
    private Set<TestCustomTableName> testCustomTableNames = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "firstRelationship")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "firstRelationship",
            "secondRelationship",
            "userOne",
            "userTwo",
            "firstUniqueRequiredRelation",
            "secondUniqueRequiredRelation",
        },
        allowSetters = true
    )
    private Set<TestTwoRelationshipsSameEntity> firstTestTwoRelationshipsSameEntities = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "secondRelationship")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "firstRelationship",
            "secondRelationship",
            "userOne",
            "userTwo",
            "firstUniqueRequiredRelation",
            "secondUniqueRequiredRelation",
        },
        allowSetters = true
    )
    private Set<TestTwoRelationshipsSameEntity> secondTestTwoRelationshipsSameEntities = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestEntity id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<TestManyToOne> getTestManyToOnes() {
        return this.testManyToOnes;
    }

    public void setTestManyToOnes(Set<TestManyToOne> testManyToOnes) {
        if (this.testManyToOnes != null) {
            this.testManyToOnes.forEach(i -> i.setTestEntity(null));
        }
        if (testManyToOnes != null) {
            testManyToOnes.forEach(i -> i.setTestEntity(this));
        }
        this.testManyToOnes = testManyToOnes;
    }

    public TestEntity testManyToOnes(Set<TestManyToOne> testManyToOnes) {
        this.setTestManyToOnes(testManyToOnes);
        return this;
    }

    public TestEntity addTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.add(testManyToOne);
        testManyToOne.setTestEntity(this);
        return this;
    }

    public TestEntity removeTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.remove(testManyToOne);
        testManyToOne.setTestEntity(null);
        return this;
    }

    public Set<TestManyToMany> getTestManyToManies() {
        return this.testManyToManies;
    }

    public void setTestManyToManies(Set<TestManyToMany> testManyToManies) {
        if (this.testManyToManies != null) {
            this.testManyToManies.forEach(i -> i.removeTestEntity(this));
        }
        if (testManyToManies != null) {
            testManyToManies.forEach(i -> i.addTestEntity(this));
        }
        this.testManyToManies = testManyToManies;
    }

    public TestEntity testManyToManies(Set<TestManyToMany> testManyToManies) {
        this.setTestManyToManies(testManyToManies);
        return this;
    }

    public TestEntity addTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.add(testManyToMany);
        testManyToMany.getTestEntities().add(this);
        return this;
    }

    public TestEntity removeTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.remove(testManyToMany);
        testManyToMany.getTestEntities().remove(this);
        return this;
    }

    public TestOneToOne getTestOneToOne() {
        return this.testOneToOne;
    }

    public void setTestOneToOne(TestOneToOne testOneToOne) {
        if (this.testOneToOne != null) {
            this.testOneToOne.setTestEntity(null);
        }
        if (testOneToOne != null) {
            testOneToOne.setTestEntity(this);
        }
        this.testOneToOne = testOneToOne;
    }

    public TestEntity testOneToOne(TestOneToOne testOneToOne) {
        this.setTestOneToOne(testOneToOne);
        return this;
    }

    public User getUserOneToMany() {
        return this.userOneToMany;
    }

    public void setUserOneToMany(User user) {
        this.userOneToMany = user;
    }

    public TestEntity userOneToMany(User user) {
        this.setUserOneToMany(user);
        return this;
    }

    public Set<User> getUserManyToManies() {
        return this.userManyToManies;
    }

    public void setUserManyToManies(Set<User> users) {
        this.userManyToManies = users;
    }

    public TestEntity userManyToManies(Set<User> users) {
        this.setUserManyToManies(users);
        return this;
    }

    public TestEntity addUserManyToMany(User user) {
        this.userManyToManies.add(user);
        return this;
    }

    public TestEntity removeUserManyToMany(User user) {
        this.userManyToManies.remove(user);
        return this;
    }

    public User getUserOneToOne() {
        return this.userOneToOne;
    }

    public void setUserOneToOne(User user) {
        this.userOneToOne = user;
    }

    public TestEntity userOneToOne(User user) {
        this.setUserOneToOne(user);
        return this;
    }

    public Set<TestCustomTableName> getTestCustomTableNames() {
        return this.testCustomTableNames;
    }

    public void setTestCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        if (this.testCustomTableNames != null) {
            this.testCustomTableNames.forEach(i -> i.setTestEntity(null));
        }
        if (testCustomTableNames != null) {
            testCustomTableNames.forEach(i -> i.setTestEntity(this));
        }
        this.testCustomTableNames = testCustomTableNames;
    }

    public TestEntity testCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        this.setTestCustomTableNames(testCustomTableNames);
        return this;
    }

    public TestEntity addTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.testCustomTableNames.add(testCustomTableName);
        testCustomTableName.setTestEntity(this);
        return this;
    }

    public TestEntity removeTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.testCustomTableNames.remove(testCustomTableName);
        testCustomTableName.setTestEntity(null);
        return this;
    }

    public Set<TestTwoRelationshipsSameEntity> getFirstTestTwoRelationshipsSameEntities() {
        return this.firstTestTwoRelationshipsSameEntities;
    }

    public void setFirstTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        if (this.firstTestTwoRelationshipsSameEntities != null) {
            this.firstTestTwoRelationshipsSameEntities.forEach(i -> i.setFirstRelationship(null));
        }
        if (testTwoRelationshipsSameEntities != null) {
            testTwoRelationshipsSameEntities.forEach(i -> i.setFirstRelationship(this));
        }
        this.firstTestTwoRelationshipsSameEntities = testTwoRelationshipsSameEntities;
    }

    public TestEntity firstTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        this.setFirstTestTwoRelationshipsSameEntities(testTwoRelationshipsSameEntities);
        return this;
    }

    public TestEntity addFirstTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.firstTestTwoRelationshipsSameEntities.add(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setFirstRelationship(this);
        return this;
    }

    public TestEntity removeFirstTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.firstTestTwoRelationshipsSameEntities.remove(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setFirstRelationship(null);
        return this;
    }

    public Set<TestTwoRelationshipsSameEntity> getSecondTestTwoRelationshipsSameEntities() {
        return this.secondTestTwoRelationshipsSameEntities;
    }

    public void setSecondTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        if (this.secondTestTwoRelationshipsSameEntities != null) {
            this.secondTestTwoRelationshipsSameEntities.forEach(i -> i.setSecondRelationship(null));
        }
        if (testTwoRelationshipsSameEntities != null) {
            testTwoRelationshipsSameEntities.forEach(i -> i.setSecondRelationship(this));
        }
        this.secondTestTwoRelationshipsSameEntities = testTwoRelationshipsSameEntities;
    }

    public TestEntity secondTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        this.setSecondTestTwoRelationshipsSameEntities(testTwoRelationshipsSameEntities);
        return this;
    }

    public TestEntity addSecondTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.secondTestTwoRelationshipsSameEntities.add(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setSecondRelationship(this);
        return this;
    }

    public TestEntity removeSecondTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.secondTestTwoRelationshipsSameEntities.remove(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setSecondRelationship(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestEntity)) {
            return false;
        }
        return getId() != null && getId().equals(((TestEntity) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestEntity{" +
            "id=" + getId() +
            "}";
    }
}
