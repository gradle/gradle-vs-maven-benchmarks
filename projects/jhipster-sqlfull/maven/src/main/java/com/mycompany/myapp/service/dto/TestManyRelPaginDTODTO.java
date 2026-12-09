package com.mycompany.myapp.service.dto;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.TestManyRelPaginDTO} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestManyRelPaginDTODTO implements Serializable {

    private Long id;

    private Set<TestMapstructDTO> backTestMapstructOwnerManyToManies = new HashSet<>();

    private TestMapstructDTO backTestMapstructBackOneToOne;

    private Set<TestMapstructDTO> backTestMapstructBackManyToManies = new HashSet<>();

    private TestMapstructDTO backTestMapstructBackManyToOne;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<TestMapstructDTO> getBackTestMapstructOwnerManyToManies() {
        return backTestMapstructOwnerManyToManies;
    }

    public void setBackTestMapstructOwnerManyToManies(Set<TestMapstructDTO> backTestMapstructOwnerManyToManies) {
        this.backTestMapstructOwnerManyToManies = backTestMapstructOwnerManyToManies;
    }

    public TestMapstructDTO getBackTestMapstructBackOneToOne() {
        return backTestMapstructBackOneToOne;
    }

    public void setBackTestMapstructBackOneToOne(TestMapstructDTO backTestMapstructBackOneToOne) {
        this.backTestMapstructBackOneToOne = backTestMapstructBackOneToOne;
    }

    public Set<TestMapstructDTO> getBackTestMapstructBackManyToManies() {
        return backTestMapstructBackManyToManies;
    }

    public void setBackTestMapstructBackManyToManies(Set<TestMapstructDTO> backTestMapstructBackManyToManies) {
        this.backTestMapstructBackManyToManies = backTestMapstructBackManyToManies;
    }

    public TestMapstructDTO getBackTestMapstructBackManyToOne() {
        return backTestMapstructBackManyToOne;
    }

    public void setBackTestMapstructBackManyToOne(TestMapstructDTO backTestMapstructBackManyToOne) {
        this.backTestMapstructBackManyToOne = backTestMapstructBackManyToOne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestManyRelPaginDTODTO)) {
            return false;
        }

        TestManyRelPaginDTODTO testManyRelPaginDTODTO = (TestManyRelPaginDTODTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, testManyRelPaginDTODTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestManyRelPaginDTODTO{" +
            "id=" + getId() +
            ", backTestMapstructOwnerManyToManies=" + getBackTestMapstructOwnerManyToManies() +
            ", backTestMapstructBackOneToOne=" + getBackTestMapstructBackOneToOne() +
            ", backTestMapstructBackManyToManies=" + getBackTestMapstructBackManyToManies() +
            ", backTestMapstructBackManyToOne=" + getBackTestMapstructBackManyToOne() +
            "}";
    }
}
