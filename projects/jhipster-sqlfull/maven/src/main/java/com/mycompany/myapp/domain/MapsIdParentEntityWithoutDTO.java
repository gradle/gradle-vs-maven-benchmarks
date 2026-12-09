package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MapsIdParentEntityWithoutDTO.
 */
@Entity
@Table(name = "maps_id_parent_wo_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdParentEntityWithoutDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @JsonIgnoreProperties(value = { "mapsIdParentEntityWithoutDTO", "mapsIdGrandchildEntityWithoutDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "mapsIdParentEntityWithoutDTO")
    private MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MapsIdParentEntityWithoutDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public MapsIdParentEntityWithoutDTO name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MapsIdChildEntityWithoutDTO getMapsIdChildEntityWithoutDTO() {
        return this.mapsIdChildEntityWithoutDTO;
    }

    public void setMapsIdChildEntityWithoutDTO(MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO) {
        if (this.mapsIdChildEntityWithoutDTO != null) {
            this.mapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(null);
        }
        if (mapsIdChildEntityWithoutDTO != null) {
            mapsIdChildEntityWithoutDTO.setMapsIdParentEntityWithoutDTO(this);
        }
        this.mapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTO;
    }

    public MapsIdParentEntityWithoutDTO mapsIdChildEntityWithoutDTO(MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO) {
        this.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdParentEntityWithoutDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((MapsIdParentEntityWithoutDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdParentEntityWithoutDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            "}";
    }
}
