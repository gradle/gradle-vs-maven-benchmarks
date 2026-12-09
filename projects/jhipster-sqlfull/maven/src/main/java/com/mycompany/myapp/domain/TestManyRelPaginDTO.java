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
 * A TestManyRelPaginDTO.
 */
@Entity
@Table(name = "test_many_many_pagination_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestManyRelPaginDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "testMapstructOwnerOneToOne")
    private TestMapstruct backTestMapstructOwnerOneToOne;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "testMapstructOwnerManyToManies")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    private Set<TestMapstruct> backTestMapstructOwnerManyToManies = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "testMapstructOwnerManyToOne")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    private Set<TestMapstruct> backTestMapstructOwnerManyToOnes = new HashSet<>();

    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestMapstruct backTestMapstructBackOneToOne;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_many_many_pagination_dto__back_test_mapstruct_back__c7",
        joinColumns = @JoinColumn(name = "test_many_many_pagination_dto_id"),
        inverseJoinColumns = @JoinColumn(name = "back_test_mapstruct_back_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    private Set<TestMapstruct> backTestMapstructBackManyToManies = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "testMapstructOwnerOneToOne",
            "testMapstructOwnerManyToManies",
            "testMapstructOwnerManyToOne",
            "testMapstructBackOneToOne",
            "testMapstructBackManyToManies",
            "testMapstructBackManyToOnes",
            "userManyToOne",
            "userManyToManies",
            "userOneToOne",
        },
        allowSetters = true
    )
    private TestMapstruct backTestMapstructBackManyToOne;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TestManyRelPaginDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestMapstruct getBackTestMapstructOwnerOneToOne() {
        return this.backTestMapstructOwnerOneToOne;
    }

    public void setBackTestMapstructOwnerOneToOne(TestMapstruct testMapstruct) {
        if (this.backTestMapstructOwnerOneToOne != null) {
            this.backTestMapstructOwnerOneToOne.setTestMapstructOwnerOneToOne(null);
        }
        if (testMapstruct != null) {
            testMapstruct.setTestMapstructOwnerOneToOne(this);
        }
        this.backTestMapstructOwnerOneToOne = testMapstruct;
    }

    public TestManyRelPaginDTO backTestMapstructOwnerOneToOne(TestMapstruct testMapstruct) {
        this.setBackTestMapstructOwnerOneToOne(testMapstruct);
        return this;
    }

    public Set<TestMapstruct> getBackTestMapstructOwnerManyToManies() {
        return this.backTestMapstructOwnerManyToManies;
    }

    public void setBackTestMapstructOwnerManyToManies(Set<TestMapstruct> testMapstructs) {
        if (this.backTestMapstructOwnerManyToManies != null) {
            this.backTestMapstructOwnerManyToManies.forEach(i -> i.removeTestMapstructOwnerManyToMany(this));
        }
        if (testMapstructs != null) {
            testMapstructs.forEach(i -> i.addTestMapstructOwnerManyToMany(this));
        }
        this.backTestMapstructOwnerManyToManies = testMapstructs;
    }

    public TestManyRelPaginDTO backTestMapstructOwnerManyToManies(Set<TestMapstruct> testMapstructs) {
        this.setBackTestMapstructOwnerManyToManies(testMapstructs);
        return this;
    }

    public TestManyRelPaginDTO addBackTestMapstructOwnerManyToMany(TestMapstruct testMapstruct) {
        this.backTestMapstructOwnerManyToManies.add(testMapstruct);
        testMapstruct.getTestMapstructOwnerManyToManies().add(this);
        return this;
    }

    public TestManyRelPaginDTO removeBackTestMapstructOwnerManyToMany(TestMapstruct testMapstruct) {
        this.backTestMapstructOwnerManyToManies.remove(testMapstruct);
        testMapstruct.getTestMapstructOwnerManyToManies().remove(this);
        return this;
    }

    public Set<TestMapstruct> getBackTestMapstructOwnerManyToOnes() {
        return this.backTestMapstructOwnerManyToOnes;
    }

    public void setBackTestMapstructOwnerManyToOnes(Set<TestMapstruct> testMapstructs) {
        if (this.backTestMapstructOwnerManyToOnes != null) {
            this.backTestMapstructOwnerManyToOnes.forEach(i -> i.setTestMapstructOwnerManyToOne(null));
        }
        if (testMapstructs != null) {
            testMapstructs.forEach(i -> i.setTestMapstructOwnerManyToOne(this));
        }
        this.backTestMapstructOwnerManyToOnes = testMapstructs;
    }

    public TestManyRelPaginDTO backTestMapstructOwnerManyToOnes(Set<TestMapstruct> testMapstructs) {
        this.setBackTestMapstructOwnerManyToOnes(testMapstructs);
        return this;
    }

    public TestManyRelPaginDTO addBackTestMapstructOwnerManyToOne(TestMapstruct testMapstruct) {
        this.backTestMapstructOwnerManyToOnes.add(testMapstruct);
        testMapstruct.setTestMapstructOwnerManyToOne(this);
        return this;
    }

    public TestManyRelPaginDTO removeBackTestMapstructOwnerManyToOne(TestMapstruct testMapstruct) {
        this.backTestMapstructOwnerManyToOnes.remove(testMapstruct);
        testMapstruct.setTestMapstructOwnerManyToOne(null);
        return this;
    }

    public TestMapstruct getBackTestMapstructBackOneToOne() {
        return this.backTestMapstructBackOneToOne;
    }

    public void setBackTestMapstructBackOneToOne(TestMapstruct testMapstruct) {
        this.backTestMapstructBackOneToOne = testMapstruct;
    }

    public TestManyRelPaginDTO backTestMapstructBackOneToOne(TestMapstruct testMapstruct) {
        this.setBackTestMapstructBackOneToOne(testMapstruct);
        return this;
    }

    public Set<TestMapstruct> getBackTestMapstructBackManyToManies() {
        return this.backTestMapstructBackManyToManies;
    }

    public void setBackTestMapstructBackManyToManies(Set<TestMapstruct> testMapstructs) {
        this.backTestMapstructBackManyToManies = testMapstructs;
    }

    public TestManyRelPaginDTO backTestMapstructBackManyToManies(Set<TestMapstruct> testMapstructs) {
        this.setBackTestMapstructBackManyToManies(testMapstructs);
        return this;
    }

    public TestManyRelPaginDTO addBackTestMapstructBackManyToMany(TestMapstruct testMapstruct) {
        this.backTestMapstructBackManyToManies.add(testMapstruct);
        return this;
    }

    public TestManyRelPaginDTO removeBackTestMapstructBackManyToMany(TestMapstruct testMapstruct) {
        this.backTestMapstructBackManyToManies.remove(testMapstruct);
        return this;
    }

    public TestMapstruct getBackTestMapstructBackManyToOne() {
        return this.backTestMapstructBackManyToOne;
    }

    public void setBackTestMapstructBackManyToOne(TestMapstruct testMapstruct) {
        this.backTestMapstructBackManyToOne = testMapstruct;
    }

    public TestManyRelPaginDTO backTestMapstructBackManyToOne(TestMapstruct testMapstruct) {
        this.setBackTestMapstructBackManyToOne(testMapstruct);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestManyRelPaginDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((TestManyRelPaginDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestManyRelPaginDTO{" +
            "id=" + getId() +
            "}";
    }
}
