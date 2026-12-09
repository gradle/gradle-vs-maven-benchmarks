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
 * A TestServiceImpl.
 */
@Entity
@Table(name = "test_service_impl")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestServiceImpl implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testServiceImpl")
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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "testServiceImpls")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "testServiceImpl")
    private TestOneToOne testOneToOne;

    @ManyToOne(fetch = FetchType.LAZY)
    private User userOneToMany;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_service_impl__user_many_to_many",
        joinColumns = @JoinColumn(name = "test_service_impl_id"),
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

    public TestServiceImpl id(Long id) {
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
            this.testManyToOnes.forEach(i -> i.setTestServiceImpl(null));
        }
        if (testManyToOnes != null) {
            testManyToOnes.forEach(i -> i.setTestServiceImpl(this));
        }
        this.testManyToOnes = testManyToOnes;
    }

    public TestServiceImpl testManyToOnes(Set<TestManyToOne> testManyToOnes) {
        this.setTestManyToOnes(testManyToOnes);
        return this;
    }

    public TestServiceImpl addTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.add(testManyToOne);
        testManyToOne.setTestServiceImpl(this);
        return this;
    }

    public TestServiceImpl removeTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.remove(testManyToOne);
        testManyToOne.setTestServiceImpl(null);
        return this;
    }

    public Set<TestManyToMany> getTestManyToManies() {
        return this.testManyToManies;
    }

    public void setTestManyToManies(Set<TestManyToMany> testManyToManies) {
        if (this.testManyToManies != null) {
            this.testManyToManies.forEach(i -> i.removeTestServiceImpl(this));
        }
        if (testManyToManies != null) {
            testManyToManies.forEach(i -> i.addTestServiceImpl(this));
        }
        this.testManyToManies = testManyToManies;
    }

    public TestServiceImpl testManyToManies(Set<TestManyToMany> testManyToManies) {
        this.setTestManyToManies(testManyToManies);
        return this;
    }

    public TestServiceImpl addTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.add(testManyToMany);
        testManyToMany.getTestServiceImpls().add(this);
        return this;
    }

    public TestServiceImpl removeTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.remove(testManyToMany);
        testManyToMany.getTestServiceImpls().remove(this);
        return this;
    }

    public TestOneToOne getTestOneToOne() {
        return this.testOneToOne;
    }

    public void setTestOneToOne(TestOneToOne testOneToOne) {
        if (this.testOneToOne != null) {
            this.testOneToOne.setTestServiceImpl(null);
        }
        if (testOneToOne != null) {
            testOneToOne.setTestServiceImpl(this);
        }
        this.testOneToOne = testOneToOne;
    }

    public TestServiceImpl testOneToOne(TestOneToOne testOneToOne) {
        this.setTestOneToOne(testOneToOne);
        return this;
    }

    public User getUserOneToMany() {
        return this.userOneToMany;
    }

    public void setUserOneToMany(User user) {
        this.userOneToMany = user;
    }

    public TestServiceImpl userOneToMany(User user) {
        this.setUserOneToMany(user);
        return this;
    }

    public Set<User> getUserManyToManies() {
        return this.userManyToManies;
    }

    public void setUserManyToManies(Set<User> users) {
        this.userManyToManies = users;
    }

    public TestServiceImpl userManyToManies(Set<User> users) {
        this.setUserManyToManies(users);
        return this;
    }

    public TestServiceImpl addUserManyToMany(User user) {
        this.userManyToManies.add(user);
        return this;
    }

    public TestServiceImpl removeUserManyToMany(User user) {
        this.userManyToManies.remove(user);
        return this;
    }

    public User getUserOneToOne() {
        return this.userOneToOne;
    }

    public void setUserOneToOne(User user) {
        this.userOneToOne = user;
    }

    public TestServiceImpl userOneToOne(User user) {
        this.setUserOneToOne(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestServiceImpl)) {
            return false;
        }
        return getId() != null && getId().equals(((TestServiceImpl) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestServiceImpl{" +
            "id=" + getId() +
            "}";
    }
}
