package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TestOneToOne.
 */
@Entity
@Table(name = "test_one_to_one")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestOneToOne implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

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
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestEntity testEntity;

    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestServiceClass testServiceClass;

    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestServiceImpl testServiceImpl;

    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestInfiniteScroll testInfiniteScroll;

    @JsonIgnoreProperties(
        value = { "testManyToOnes", "testManyToManies", "testOneToOne", "userOneToMany", "userManyToManies", "userOneToOne" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestPagination testPagination;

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
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestCustomTableName testCustomTableName;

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
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private SuperMegaLargeTestEntity superMegaLargeTestEntity;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestOneToOne id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestEntity getTestEntity() {
        return this.testEntity;
    }

    public void setTestEntity(TestEntity testEntity) {
        this.testEntity = testEntity;
    }

    public TestOneToOne testEntity(TestEntity testEntity) {
        this.setTestEntity(testEntity);
        return this;
    }

    public TestServiceClass getTestServiceClass() {
        return this.testServiceClass;
    }

    public void setTestServiceClass(TestServiceClass testServiceClass) {
        this.testServiceClass = testServiceClass;
    }

    public TestOneToOne testServiceClass(TestServiceClass testServiceClass) {
        this.setTestServiceClass(testServiceClass);
        return this;
    }

    public TestServiceImpl getTestServiceImpl() {
        return this.testServiceImpl;
    }

    public void setTestServiceImpl(TestServiceImpl testServiceImpl) {
        this.testServiceImpl = testServiceImpl;
    }

    public TestOneToOne testServiceImpl(TestServiceImpl testServiceImpl) {
        this.setTestServiceImpl(testServiceImpl);
        return this;
    }

    public TestInfiniteScroll getTestInfiniteScroll() {
        return this.testInfiniteScroll;
    }

    public void setTestInfiniteScroll(TestInfiniteScroll testInfiniteScroll) {
        this.testInfiniteScroll = testInfiniteScroll;
    }

    public TestOneToOne testInfiniteScroll(TestInfiniteScroll testInfiniteScroll) {
        this.setTestInfiniteScroll(testInfiniteScroll);
        return this;
    }

    public TestPagination getTestPagination() {
        return this.testPagination;
    }

    public void setTestPagination(TestPagination testPagination) {
        this.testPagination = testPagination;
    }

    public TestOneToOne testPagination(TestPagination testPagination) {
        this.setTestPagination(testPagination);
        return this;
    }

    public TestCustomTableName getTestCustomTableName() {
        return this.testCustomTableName;
    }

    public void setTestCustomTableName(TestCustomTableName testCustomTableName) {
        this.testCustomTableName = testCustomTableName;
    }

    public TestOneToOne testCustomTableName(TestCustomTableName testCustomTableName) {
        this.setTestCustomTableName(testCustomTableName);
        return this;
    }

    public SuperMegaLargeTestEntity getSuperMegaLargeTestEntity() {
        return this.superMegaLargeTestEntity;
    }

    public void setSuperMegaLargeTestEntity(SuperMegaLargeTestEntity superMegaLargeTestEntity) {
        this.superMegaLargeTestEntity = superMegaLargeTestEntity;
    }

    public TestOneToOne superMegaLargeTestEntity(SuperMegaLargeTestEntity superMegaLargeTestEntity) {
        this.setSuperMegaLargeTestEntity(superMegaLargeTestEntity);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestOneToOne)) {
            return false;
        }
        return getId() != null && getId().equals(((TestOneToOne) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestOneToOne{" +
            "id=" + getId() +
            "}";
    }
}
