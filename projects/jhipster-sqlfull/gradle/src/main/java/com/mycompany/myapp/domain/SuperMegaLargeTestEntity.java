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
 * A SuperMegaLargeTestEntity.
 */
@Entity
@Table(name = "super_mega_large_test_entity")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SuperMegaLargeTestEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "superMegaLargeTestEntity")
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
    private Set<TestManyToOne> superMegaLargeTestManyToOnes = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "superMegaLargeTestEntities")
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
    private Set<TestManyToMany> superMegaLargeTestManyToManies = new HashSet<>();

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
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "superMegaLargeTestEntity")
    private TestOneToOne superMegaLargeTestOneToOne;

    @ManyToOne(optional = false)
    @NotNull
    private User superMegaLargeUserOneToMany;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_super_mega_large_test_entity__super_mega_large_user_many_3f",
        joinColumns = @JoinColumn(name = "super_mega_large_test_entity_id"),
        inverseJoinColumns = @JoinColumn(name = "super_mega_large_user_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    private Set<User> superMegaLargeUserManyToManies = new HashSet<>();

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User superMegaLargeUserOneToOne;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "superMegaLargeTestEntity")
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
    private Set<TestCustomTableName> superMegaLargeTestCustomTableNames = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SuperMegaLargeTestEntity id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<TestManyToOne> getSuperMegaLargeTestManyToOnes() {
        return this.superMegaLargeTestManyToOnes;
    }

    public void setSuperMegaLargeTestManyToOnes(Set<TestManyToOne> testManyToOnes) {
        if (this.superMegaLargeTestManyToOnes != null) {
            this.superMegaLargeTestManyToOnes.forEach(i -> i.setSuperMegaLargeTestEntity(null));
        }
        if (testManyToOnes != null) {
            testManyToOnes.forEach(i -> i.setSuperMegaLargeTestEntity(this));
        }
        this.superMegaLargeTestManyToOnes = testManyToOnes;
    }

    public SuperMegaLargeTestEntity superMegaLargeTestManyToOnes(Set<TestManyToOne> testManyToOnes) {
        this.setSuperMegaLargeTestManyToOnes(testManyToOnes);
        return this;
    }

    public SuperMegaLargeTestEntity addSuperMegaLargeTestManyToOne(TestManyToOne testManyToOne) {
        this.superMegaLargeTestManyToOnes.add(testManyToOne);
        testManyToOne.setSuperMegaLargeTestEntity(this);
        return this;
    }

    public SuperMegaLargeTestEntity removeSuperMegaLargeTestManyToOne(TestManyToOne testManyToOne) {
        this.superMegaLargeTestManyToOnes.remove(testManyToOne);
        testManyToOne.setSuperMegaLargeTestEntity(null);
        return this;
    }

    public Set<TestManyToMany> getSuperMegaLargeTestManyToManies() {
        return this.superMegaLargeTestManyToManies;
    }

    public void setSuperMegaLargeTestManyToManies(Set<TestManyToMany> testManyToManies) {
        if (this.superMegaLargeTestManyToManies != null) {
            this.superMegaLargeTestManyToManies.forEach(i -> i.removeSuperMegaLargeTestEntity(this));
        }
        if (testManyToManies != null) {
            testManyToManies.forEach(i -> i.addSuperMegaLargeTestEntity(this));
        }
        this.superMegaLargeTestManyToManies = testManyToManies;
    }

    public SuperMegaLargeTestEntity superMegaLargeTestManyToManies(Set<TestManyToMany> testManyToManies) {
        this.setSuperMegaLargeTestManyToManies(testManyToManies);
        return this;
    }

    public SuperMegaLargeTestEntity addSuperMegaLargeTestManyToMany(TestManyToMany testManyToMany) {
        this.superMegaLargeTestManyToManies.add(testManyToMany);
        testManyToMany.getSuperMegaLargeTestEntities().add(this);
        return this;
    }

    public SuperMegaLargeTestEntity removeSuperMegaLargeTestManyToMany(TestManyToMany testManyToMany) {
        this.superMegaLargeTestManyToManies.remove(testManyToMany);
        testManyToMany.getSuperMegaLargeTestEntities().remove(this);
        return this;
    }

    public TestOneToOne getSuperMegaLargeTestOneToOne() {
        return this.superMegaLargeTestOneToOne;
    }

    public void setSuperMegaLargeTestOneToOne(TestOneToOne testOneToOne) {
        if (this.superMegaLargeTestOneToOne != null) {
            this.superMegaLargeTestOneToOne.setSuperMegaLargeTestEntity(null);
        }
        if (testOneToOne != null) {
            testOneToOne.setSuperMegaLargeTestEntity(this);
        }
        this.superMegaLargeTestOneToOne = testOneToOne;
    }

    public SuperMegaLargeTestEntity superMegaLargeTestOneToOne(TestOneToOne testOneToOne) {
        this.setSuperMegaLargeTestOneToOne(testOneToOne);
        return this;
    }

    public User getSuperMegaLargeUserOneToMany() {
        return this.superMegaLargeUserOneToMany;
    }

    public void setSuperMegaLargeUserOneToMany(User user) {
        this.superMegaLargeUserOneToMany = user;
    }

    public SuperMegaLargeTestEntity superMegaLargeUserOneToMany(User user) {
        this.setSuperMegaLargeUserOneToMany(user);
        return this;
    }

    public Set<User> getSuperMegaLargeUserManyToManies() {
        return this.superMegaLargeUserManyToManies;
    }

    public void setSuperMegaLargeUserManyToManies(Set<User> users) {
        this.superMegaLargeUserManyToManies = users;
    }

    public SuperMegaLargeTestEntity superMegaLargeUserManyToManies(Set<User> users) {
        this.setSuperMegaLargeUserManyToManies(users);
        return this;
    }

    public SuperMegaLargeTestEntity addSuperMegaLargeUserManyToMany(User user) {
        this.superMegaLargeUserManyToManies.add(user);
        return this;
    }

    public SuperMegaLargeTestEntity removeSuperMegaLargeUserManyToMany(User user) {
        this.superMegaLargeUserManyToManies.remove(user);
        return this;
    }

    public User getSuperMegaLargeUserOneToOne() {
        return this.superMegaLargeUserOneToOne;
    }

    public void setSuperMegaLargeUserOneToOne(User user) {
        this.superMegaLargeUserOneToOne = user;
    }

    public SuperMegaLargeTestEntity superMegaLargeUserOneToOne(User user) {
        this.setSuperMegaLargeUserOneToOne(user);
        return this;
    }

    public Set<TestCustomTableName> getSuperMegaLargeTestCustomTableNames() {
        return this.superMegaLargeTestCustomTableNames;
    }

    public void setSuperMegaLargeTestCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        if (this.superMegaLargeTestCustomTableNames != null) {
            this.superMegaLargeTestCustomTableNames.forEach(i -> i.setSuperMegaLargeTestEntity(null));
        }
        if (testCustomTableNames != null) {
            testCustomTableNames.forEach(i -> i.setSuperMegaLargeTestEntity(this));
        }
        this.superMegaLargeTestCustomTableNames = testCustomTableNames;
    }

    public SuperMegaLargeTestEntity superMegaLargeTestCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        this.setSuperMegaLargeTestCustomTableNames(testCustomTableNames);
        return this;
    }

    public SuperMegaLargeTestEntity addSuperMegaLargeTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.superMegaLargeTestCustomTableNames.add(testCustomTableName);
        testCustomTableName.setSuperMegaLargeTestEntity(this);
        return this;
    }

    public SuperMegaLargeTestEntity removeSuperMegaLargeTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.superMegaLargeTestCustomTableNames.remove(testCustomTableName);
        testCustomTableName.setSuperMegaLargeTestEntity(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SuperMegaLargeTestEntity)) {
            return false;
        }
        return getId() != null && getId().equals(((SuperMegaLargeTestEntity) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SuperMegaLargeTestEntity{" +
            "id=" + getId() +
            "}";
    }
}
