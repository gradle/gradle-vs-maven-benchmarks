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
 * A TestMapstruct.
 */
@Entity
@Table(name = "test_mapstruct")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestMapstruct implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private TestManyRelPaginDTO testMapstructOwnerOneToOne;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_mapstruct__test_mapstruct_owner_many_to_many",
        joinColumns = @JoinColumn(name = "test_mapstruct_id"),
        inverseJoinColumns = @JoinColumn(name = "test_mapstruct_owner_many_to_many_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    private Set<TestManyRelPaginDTO> testMapstructOwnerManyToManies = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    private TestManyRelPaginDTO testMapstructOwnerManyToOne;

    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "backTestMapstructBackOneToOne")
    private TestManyRelPaginDTO testMapstructBackOneToOne;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "backTestMapstructBackManyToManies")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    private Set<TestManyRelPaginDTO> testMapstructBackManyToManies = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "backTestMapstructBackManyToOne")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "backTestMapstructOwnerOneToOne",
            "backTestMapstructOwnerManyToManies",
            "backTestMapstructOwnerManyToOnes",
            "backTestMapstructBackOneToOne",
            "backTestMapstructBackManyToManies",
            "backTestMapstructBackManyToOne",
        },
        allowSetters = true
    )
    private Set<TestManyRelPaginDTO> testMapstructBackManyToOnes = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private User userManyToOne;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_test_mapstruct__user_many_to_many",
        joinColumns = @JoinColumn(name = "test_mapstruct_id"),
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

    public TestMapstruct id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestManyRelPaginDTO getTestMapstructOwnerOneToOne() {
        return this.testMapstructOwnerOneToOne;
    }

    public void setTestMapstructOwnerOneToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructOwnerOneToOne = testManyRelPaginDTO;
    }

    public TestMapstruct testMapstructOwnerOneToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.setTestMapstructOwnerOneToOne(testManyRelPaginDTO);
        return this;
    }

    public Set<TestManyRelPaginDTO> getTestMapstructOwnerManyToManies() {
        return this.testMapstructOwnerManyToManies;
    }

    public void setTestMapstructOwnerManyToManies(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        this.testMapstructOwnerManyToManies = testManyRelPaginDTOS;
    }

    public TestMapstruct testMapstructOwnerManyToManies(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        this.setTestMapstructOwnerManyToManies(testManyRelPaginDTOS);
        return this;
    }

    public TestMapstruct addTestMapstructOwnerManyToMany(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructOwnerManyToManies.add(testManyRelPaginDTO);
        return this;
    }

    public TestMapstruct removeTestMapstructOwnerManyToMany(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructOwnerManyToManies.remove(testManyRelPaginDTO);
        return this;
    }

    public TestManyRelPaginDTO getTestMapstructOwnerManyToOne() {
        return this.testMapstructOwnerManyToOne;
    }

    public void setTestMapstructOwnerManyToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructOwnerManyToOne = testManyRelPaginDTO;
    }

    public TestMapstruct testMapstructOwnerManyToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.setTestMapstructOwnerManyToOne(testManyRelPaginDTO);
        return this;
    }

    public TestManyRelPaginDTO getTestMapstructBackOneToOne() {
        return this.testMapstructBackOneToOne;
    }

    public void setTestMapstructBackOneToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        if (this.testMapstructBackOneToOne != null) {
            this.testMapstructBackOneToOne.setBackTestMapstructBackOneToOne(null);
        }
        if (testManyRelPaginDTO != null) {
            testManyRelPaginDTO.setBackTestMapstructBackOneToOne(this);
        }
        this.testMapstructBackOneToOne = testManyRelPaginDTO;
    }

    public TestMapstruct testMapstructBackOneToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.setTestMapstructBackOneToOne(testManyRelPaginDTO);
        return this;
    }

    public Set<TestManyRelPaginDTO> getTestMapstructBackManyToManies() {
        return this.testMapstructBackManyToManies;
    }

    public void setTestMapstructBackManyToManies(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        if (this.testMapstructBackManyToManies != null) {
            this.testMapstructBackManyToManies.forEach(i -> i.removeBackTestMapstructBackManyToMany(this));
        }
        if (testManyRelPaginDTOS != null) {
            testManyRelPaginDTOS.forEach(i -> i.addBackTestMapstructBackManyToMany(this));
        }
        this.testMapstructBackManyToManies = testManyRelPaginDTOS;
    }

    public TestMapstruct testMapstructBackManyToManies(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        this.setTestMapstructBackManyToManies(testManyRelPaginDTOS);
        return this;
    }

    public TestMapstruct addTestMapstructBackManyToMany(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructBackManyToManies.add(testManyRelPaginDTO);
        testManyRelPaginDTO.getBackTestMapstructBackManyToManies().add(this);
        return this;
    }

    public TestMapstruct removeTestMapstructBackManyToMany(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructBackManyToManies.remove(testManyRelPaginDTO);
        testManyRelPaginDTO.getBackTestMapstructBackManyToManies().remove(this);
        return this;
    }

    public Set<TestManyRelPaginDTO> getTestMapstructBackManyToOnes() {
        return this.testMapstructBackManyToOnes;
    }

    public void setTestMapstructBackManyToOnes(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        if (this.testMapstructBackManyToOnes != null) {
            this.testMapstructBackManyToOnes.forEach(i -> i.setBackTestMapstructBackManyToOne(null));
        }
        if (testManyRelPaginDTOS != null) {
            testManyRelPaginDTOS.forEach(i -> i.setBackTestMapstructBackManyToOne(this));
        }
        this.testMapstructBackManyToOnes = testManyRelPaginDTOS;
    }

    public TestMapstruct testMapstructBackManyToOnes(Set<TestManyRelPaginDTO> testManyRelPaginDTOS) {
        this.setTestMapstructBackManyToOnes(testManyRelPaginDTOS);
        return this;
    }

    public TestMapstruct addTestMapstructBackManyToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructBackManyToOnes.add(testManyRelPaginDTO);
        testManyRelPaginDTO.setBackTestMapstructBackManyToOne(this);
        return this;
    }

    public TestMapstruct removeTestMapstructBackManyToOne(TestManyRelPaginDTO testManyRelPaginDTO) {
        this.testMapstructBackManyToOnes.remove(testManyRelPaginDTO);
        testManyRelPaginDTO.setBackTestMapstructBackManyToOne(null);
        return this;
    }

    public User getUserManyToOne() {
        return this.userManyToOne;
    }

    public void setUserManyToOne(User user) {
        this.userManyToOne = user;
    }

    public TestMapstruct userManyToOne(User user) {
        this.setUserManyToOne(user);
        return this;
    }

    public Set<User> getUserManyToManies() {
        return this.userManyToManies;
    }

    public void setUserManyToManies(Set<User> users) {
        this.userManyToManies = users;
    }

    public TestMapstruct userManyToManies(Set<User> users) {
        this.setUserManyToManies(users);
        return this;
    }

    public TestMapstruct addUserManyToMany(User user) {
        this.userManyToManies.add(user);
        return this;
    }

    public TestMapstruct removeUserManyToMany(User user) {
        this.userManyToManies.remove(user);
        return this;
    }

    public User getUserOneToOne() {
        return this.userOneToOne;
    }

    public void setUserOneToOne(User user) {
        this.userOneToOne = user;
    }

    public TestMapstruct userOneToOne(User user) {
        this.setUserOneToOne(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestMapstruct)) {
            return false;
        }
        return getId() != null && getId().equals(((TestMapstruct) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestMapstruct{" +
            "id=" + getId() +
            "}";
    }
}
