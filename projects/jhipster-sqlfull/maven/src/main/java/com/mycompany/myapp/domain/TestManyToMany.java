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
 * A TestManyToMany.
 */
@Entity
@Table(name = "test_many_to_many")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestManyToMany implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_entity",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_entity_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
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
    private Set<TestEntity> testEntities = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_service_class",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_service_class_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    private Set<TestServiceClass> testServiceClasses = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_service_impl",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_service_impl_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    private Set<TestServiceImpl> testServiceImpls = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_infinite_scroll",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_infinite_scroll_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    private Set<TestInfiniteScroll> testInfiniteScrolls = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_pagination",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_pagination_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    private Set<TestPagination> testPaginations = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__test_custom_table_name",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "test_custom_table_name_id")
    )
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

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_to_many__super_mega_large_test_entity",
        joinColumns = @JoinColumn(name = "test_many_to_many_id"),
        inverseJoinColumns = @JoinColumn(name = "super_mega_large_test_entity_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "superMegaLargeTestManyToOnes",
            "superMegaLargeTestManyToManies",
            "superMegaLargeTestOneToOne",
            "superMegaLargeUserOneToMany",
            "superMegaLargeUserManyToManies",
            "superMegaLargeUserOneToOne",
            "superMegaLargeTestCustomTableNames",
        },
        allowSetters = true
    )
    private Set<SuperMegaLargeTestEntity> superMegaLargeTestEntities = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestManyToMany id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<TestEntity> getTestEntities() {
        return this.testEntities;
    }

    public void setTestEntities(Set<TestEntity> testEntities) {
        this.testEntities = testEntities;
    }

    public TestManyToMany testEntities(Set<TestEntity> testEntities) {
        this.setTestEntities(testEntities);
        return this;
    }

    public TestManyToMany addTestEntity(TestEntity testEntity) {
        this.testEntities.add(testEntity);
        return this;
    }

    public TestManyToMany removeTestEntity(TestEntity testEntity) {
        this.testEntities.remove(testEntity);
        return this;
    }

    public Set<TestServiceClass> getTestServiceClasses() {
        return this.testServiceClasses;
    }

    public void setTestServiceClasses(Set<TestServiceClass> testServiceClasses) {
        this.testServiceClasses = testServiceClasses;
    }

    public TestManyToMany testServiceClasses(Set<TestServiceClass> testServiceClasses) {
        this.setTestServiceClasses(testServiceClasses);
        return this;
    }

    public TestManyToMany addTestServiceClass(TestServiceClass testServiceClass) {
        this.testServiceClasses.add(testServiceClass);
        return this;
    }

    public TestManyToMany removeTestServiceClass(TestServiceClass testServiceClass) {
        this.testServiceClasses.remove(testServiceClass);
        return this;
    }

    public Set<TestServiceImpl> getTestServiceImpls() {
        return this.testServiceImpls;
    }

    public void setTestServiceImpls(Set<TestServiceImpl> testServiceImpls) {
        this.testServiceImpls = testServiceImpls;
    }

    public TestManyToMany testServiceImpls(Set<TestServiceImpl> testServiceImpls) {
        this.setTestServiceImpls(testServiceImpls);
        return this;
    }

    public TestManyToMany addTestServiceImpl(TestServiceImpl testServiceImpl) {
        this.testServiceImpls.add(testServiceImpl);
        return this;
    }

    public TestManyToMany removeTestServiceImpl(TestServiceImpl testServiceImpl) {
        this.testServiceImpls.remove(testServiceImpl);
        return this;
    }

    public Set<TestInfiniteScroll> getTestInfiniteScrolls() {
        return this.testInfiniteScrolls;
    }

    public void setTestInfiniteScrolls(Set<TestInfiniteScroll> testInfiniteScrolls) {
        this.testInfiniteScrolls = testInfiniteScrolls;
    }

    public TestManyToMany testInfiniteScrolls(Set<TestInfiniteScroll> testInfiniteScrolls) {
        this.setTestInfiniteScrolls(testInfiniteScrolls);
        return this;
    }

    public TestManyToMany addTestInfiniteScroll(TestInfiniteScroll testInfiniteScroll) {
        this.testInfiniteScrolls.add(testInfiniteScroll);
        return this;
    }

    public TestManyToMany removeTestInfiniteScroll(TestInfiniteScroll testInfiniteScroll) {
        this.testInfiniteScrolls.remove(testInfiniteScroll);
        return this;
    }

    public Set<TestPagination> getTestPaginations() {
        return this.testPaginations;
    }

    public void setTestPaginations(Set<TestPagination> testPaginations) {
        this.testPaginations = testPaginations;
    }

    public TestManyToMany testPaginations(Set<TestPagination> testPaginations) {
        this.setTestPaginations(testPaginations);
        return this;
    }

    public TestManyToMany addTestPagination(TestPagination testPagination) {
        this.testPaginations.add(testPagination);
        return this;
    }

    public TestManyToMany removeTestPagination(TestPagination testPagination) {
        this.testPaginations.remove(testPagination);
        return this;
    }

    public Set<TestCustomTableName> getTestCustomTableNames() {
        return this.testCustomTableNames;
    }

    public void setTestCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        this.testCustomTableNames = testCustomTableNames;
    }

    public TestManyToMany testCustomTableNames(Set<TestCustomTableName> testCustomTableNames) {
        this.setTestCustomTableNames(testCustomTableNames);
        return this;
    }

    public TestManyToMany addTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.testCustomTableNames.add(testCustomTableName);
        return this;
    }

    public TestManyToMany removeTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.testCustomTableNames.remove(testCustomTableName);
        return this;
    }

    public Set<SuperMegaLargeTestEntity> getSuperMegaLargeTestEntities() {
        return this.superMegaLargeTestEntities;
    }

    public void setSuperMegaLargeTestEntities(Set<SuperMegaLargeTestEntity> superMegaLargeTestEntities) {
        this.superMegaLargeTestEntities = superMegaLargeTestEntities;
    }

    public TestManyToMany superMegaLargeTestEntities(Set<SuperMegaLargeTestEntity> superMegaLargeTestEntities) {
        this.setSuperMegaLargeTestEntities(superMegaLargeTestEntities);
        return this;
    }

    public TestManyToMany addSuperMegaLargeTestEntity(SuperMegaLargeTestEntity superMegaLargeTestEntity) {
        this.superMegaLargeTestEntities.add(superMegaLargeTestEntity);
        return this;
    }

    public TestManyToMany removeSuperMegaLargeTestEntity(SuperMegaLargeTestEntity superMegaLargeTestEntity) {
        this.superMegaLargeTestEntities.remove(superMegaLargeTestEntity);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestManyToMany)) {
            return false;
        }
        return getId() != null && getId().equals(((TestManyToMany) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestManyToMany{" +
            "id=" + getId() +
            "}";
    }
}
