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
 * A TestPagination.
 */
@Entity
@Table(name = "test_pagination")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestPagination implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testPagination")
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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "testPaginations")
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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "testPagination")
    private TestOneToOne testOneToOne;

    @ManyToOne(fetch = FetchType.LAZY)
    private User userOneToMany;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_pagination__user_many_to_many",
        joinColumns = @JoinColumn(name = "test_pagination_id"),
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

    public TestPagination id(Long id) {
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
            this.testManyToOnes.forEach(i -> i.setTestPagination(null));
        }
        if (testManyToOnes != null) {
            testManyToOnes.forEach(i -> i.setTestPagination(this));
        }
        this.testManyToOnes = testManyToOnes;
    }

    public TestPagination testManyToOnes(Set<TestManyToOne> testManyToOnes) {
        this.setTestManyToOnes(testManyToOnes);
        return this;
    }

    public TestPagination addTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.add(testManyToOne);
        testManyToOne.setTestPagination(this);
        return this;
    }

    public TestPagination removeTestManyToOne(TestManyToOne testManyToOne) {
        this.testManyToOnes.remove(testManyToOne);
        testManyToOne.setTestPagination(null);
        return this;
    }

    public Set<TestManyToMany> getTestManyToManies() {
        return this.testManyToManies;
    }

    public void setTestManyToManies(Set<TestManyToMany> testManyToManies) {
        if (this.testManyToManies != null) {
            this.testManyToManies.forEach(i -> i.removeTestPagination(this));
        }
        if (testManyToManies != null) {
            testManyToManies.forEach(i -> i.addTestPagination(this));
        }
        this.testManyToManies = testManyToManies;
    }

    public TestPagination testManyToManies(Set<TestManyToMany> testManyToManies) {
        this.setTestManyToManies(testManyToManies);
        return this;
    }

    public TestPagination addTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.add(testManyToMany);
        testManyToMany.getTestPaginations().add(this);
        return this;
    }

    public TestPagination removeTestManyToMany(TestManyToMany testManyToMany) {
        this.testManyToManies.remove(testManyToMany);
        testManyToMany.getTestPaginations().remove(this);
        return this;
    }

    public TestOneToOne getTestOneToOne() {
        return this.testOneToOne;
    }

    public void setTestOneToOne(TestOneToOne testOneToOne) {
        if (this.testOneToOne != null) {
            this.testOneToOne.setTestPagination(null);
        }
        if (testOneToOne != null) {
            testOneToOne.setTestPagination(this);
        }
        this.testOneToOne = testOneToOne;
    }

    public TestPagination testOneToOne(TestOneToOne testOneToOne) {
        this.setTestOneToOne(testOneToOne);
        return this;
    }

    public User getUserOneToMany() {
        return this.userOneToMany;
    }

    public void setUserOneToMany(User user) {
        this.userOneToMany = user;
    }

    public TestPagination userOneToMany(User user) {
        this.setUserOneToMany(user);
        return this;
    }

    public Set<User> getUserManyToManies() {
        return this.userManyToManies;
    }

    public void setUserManyToManies(Set<User> users) {
        this.userManyToManies = users;
    }

    public TestPagination userManyToManies(Set<User> users) {
        this.setUserManyToManies(users);
        return this;
    }

    public TestPagination addUserManyToMany(User user) {
        this.userManyToManies.add(user);
        return this;
    }

    public TestPagination removeUserManyToMany(User user) {
        this.userManyToManies.remove(user);
        return this;
    }

    public User getUserOneToOne() {
        return this.userOneToOne;
    }

    public void setUserOneToOne(User user) {
        this.userOneToOne = user;
    }

    public TestPagination userOneToOne(User user) {
        this.setUserOneToOne(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestPagination)) {
            return false;
        }
        return getId() != null && getId().equals(((TestPagination) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestPagination{" +
            "id=" + getId() +
            "}";
    }
}
