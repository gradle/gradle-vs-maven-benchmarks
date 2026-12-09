package com.mycompany.myapp.service.dto;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.TestMapstruct} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TestMapstructDTO implements Serializable {

    private Long id;

    private TestManyRelPaginDTODTO testMapstructOwnerOneToOne;

    private Set<TestManyRelPaginDTODTO> testMapstructOwnerManyToManies = new HashSet<>();

    private TestManyRelPaginDTODTO testMapstructOwnerManyToOne;

    private Set<TestManyRelPaginDTODTO> testMapstructBackManyToManies = new HashSet<>();

    private UserDTO userManyToOne;

    private Set<UserDTO> userManyToManies = new HashSet<>();

    private UserDTO userOneToOne;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestManyRelPaginDTODTO getTestMapstructOwnerOneToOne() {
        return testMapstructOwnerOneToOne;
    }

    public void setTestMapstructOwnerOneToOne(TestManyRelPaginDTODTO testMapstructOwnerOneToOne) {
        this.testMapstructOwnerOneToOne = testMapstructOwnerOneToOne;
    }

    public Set<TestManyRelPaginDTODTO> getTestMapstructOwnerManyToManies() {
        return testMapstructOwnerManyToManies;
    }

    public void setTestMapstructOwnerManyToManies(Set<TestManyRelPaginDTODTO> testMapstructOwnerManyToManies) {
        this.testMapstructOwnerManyToManies = testMapstructOwnerManyToManies;
    }

    public TestManyRelPaginDTODTO getTestMapstructOwnerManyToOne() {
        return testMapstructOwnerManyToOne;
    }

    public void setTestMapstructOwnerManyToOne(TestManyRelPaginDTODTO testMapstructOwnerManyToOne) {
        this.testMapstructOwnerManyToOne = testMapstructOwnerManyToOne;
    }

    public Set<TestManyRelPaginDTODTO> getTestMapstructBackManyToManies() {
        return testMapstructBackManyToManies;
    }

    public void setTestMapstructBackManyToManies(Set<TestManyRelPaginDTODTO> testMapstructBackManyToManies) {
        this.testMapstructBackManyToManies = testMapstructBackManyToManies;
    }

    public UserDTO getUserManyToOne() {
        return userManyToOne;
    }

    public void setUserManyToOne(UserDTO userManyToOne) {
        this.userManyToOne = userManyToOne;
    }

    public Set<UserDTO> getUserManyToManies() {
        return userManyToManies;
    }

    public void setUserManyToManies(Set<UserDTO> userManyToManies) {
        this.userManyToManies = userManyToManies;
    }

    public UserDTO getUserOneToOne() {
        return userOneToOne;
    }

    public void setUserOneToOne(UserDTO userOneToOne) {
        this.userOneToOne = userOneToOne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestMapstructDTO)) {
            return false;
        }

        TestMapstructDTO testMapstructDTO = (TestMapstructDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, testMapstructDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestMapstructDTO{" +
            "id=" + getId() +
            ", testMapstructOwnerOneToOne=" + getTestMapstructOwnerOneToOne() +
            ", testMapstructOwnerManyToManies=" + getTestMapstructOwnerManyToManies() +
            ", testMapstructOwnerManyToOne=" + getTestMapstructOwnerManyToOne() +
            ", testMapstructBackManyToManies=" + getTestMapstructBackManyToManies() +
            ", userManyToOne=" + getUserManyToOne() +
            ", userManyToManies=" + getUserManyToManies() +
            ", userOneToOne=" + getUserOneToOne() +
            "}";
    }
}
