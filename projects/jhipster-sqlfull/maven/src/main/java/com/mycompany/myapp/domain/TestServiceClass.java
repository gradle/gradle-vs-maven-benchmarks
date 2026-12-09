package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TestServiceClass.
 */
@Entity
@Table(name = "test_service_class")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestServiceClass implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testServiceClass")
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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "testServiceClasses")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "testServiceClass")
    private TestOneToOne testOneToOne;

    @ManyToOne(fetch = FetchType.LAZY)
    private User userOneToMany;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_service_class__user_many_to_many",
        joinColumns = @JoinColumn(name = "test_service_class_id"),
        inverseJoinColumns = @JoinColumn(name = "user_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    private Set<User> userManyToManies = new HashSet<>();

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User userOneToOne;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestServiceClass id(Long id) {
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
            this.testManyToOnes.forEach(i -> i.setTestServiceClass(null));
        }
        if (testManyToOnes != null) {
            testManyToOnes.forEach(i -> i.setTestServiceClass(this));
        }
        this.testManyToOnes = testManyToOnes;
    }

    public TestServiceClass testManyToOnes(Set<TestManyToOne> testManyToOnes) {
        this.setTestManyToOnes(testManyToOnes);
        return this;
    }

    public TestServiceClass addTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.add(testManyToOne);
        testManyToOne.setTestServiceClass(this);
        return this;
    }

    public TestServiceClass removeTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.remove(testManyToOne);
        testManyToOne.setTestServiceClass(null);
        return this;
    }

    public Set<TestManyToMany> getTestManyToManies() {
        return this.testManyToManies;
    }

    public void setTestManyToManies(Set<TestManyToMany> testManyToManies) {
        if (this.testManyToManies != null) {
            this.testManyToManies.forEach(i -> i.removeTestServiceClass(this));
        }
        if (testManyToManies != null) {
            testManyToManies.forEach(i -> i.addTestServiceClass(this));
        }
        this.testManyToManies = testManyToManies;
    }

    public TestServiceClass testManyToManies(Set<TestManyToMany> testManyToManies) {
        this.setTestManyToManies(testManyToManies);
        return this;
    }

    public TestServiceClass addTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.add(testManyToMany);
        testManyToMany.getTestServiceClasses().add(this);
        return this;
    }

    public TestServiceClass removeTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.remove(testManyToMany);
        testManyToMany.getTestServiceClasses().remove(this);
        return this;
    }

    public TestOneToOne getTestOneToOne() {
        return this.testOneToOne;
    }

    public void setTestOneToOne(TestOneToOne testOneToOne) {
        if (this.testOneToOne != null) {
            this.testOneToOne.setTestServiceClass(null);
        }
        if (testOneToOne != null) {
            testOneToOne.setTestServiceClass(this);
        }
        this.testOneToOne = testOneToOne;
    }

    public TestServiceClass testOneToOne(TestOneToOne testOneToOne) {
        this.setTestOneToOne(testOneToOne);
        return this;
    }

    public User getUserOneToMany() {
        return this.userOneToMany;
    }

    public void setUserOneToMany(User user) {
        this.userOneToMany = user;
    }

    public TestServiceClass userOneToMany(User user) {
        this.setUserOneToMany(user);
        return this;
    }

    public Set<User> getUserManyToManies() {
        return this.userManyToManies;
    }

    public void setUserManyToManies(Set<User> users) {
        this.userManyToManies = users;
    }

    public TestServiceClass userManyToManies(Set<User> users) {
        this.setUserManyToManies(users);
        return this;
    }

    public TestServiceClass addUserManyToMany(User user) {
        this.userManyToManies.add(user);
        return this;
    }

    public TestServiceClass removeUserManyToMany(User user) {
        this.userManyToManies.remove(user);
        return this;
    }

    public User getUserOneToOne() {
        return this.userOneToOne;
    }

    public void setUserOneToOne(User user) {
        this.userOneToOne = user;
    }

    public TestServiceClass userOneToOne(User user) {
        this.setUserOneToOne(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestServiceClass)) {
            return false;
        }
        return getId() != null && getId().equals(((TestServiceClass) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestServiceClass{" +
            "id=" + getId() +
            "}";
    }
}
