package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MapsIdParentEntityWithDTO.
 */
@Entity
@Table(name = "maps_id_parent_with_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdParentEntityWithDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @JsonIgnoreProperties(value = { "mapsIdParentEntityWithDTO", "mapsIdGrandchildEntityWithDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "mapsIdParentEntityWithDTO")
    private MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MapsIdParentEntityWithDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public MapsIdParentEntityWithDTO name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MapsIdChildEntityWithDTO getMapsIdChildEntityWithDTO() {
        return this.mapsIdChildEntityWithDTO;
    }

    public void setMapsIdChildEntityWithDTO(MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO) {
        if (this.mapsIdChildEntityWithDTO != null) {
            this.mapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(null);
        }
        if (mapsIdChildEntityWithDTO != null) {
            mapsIdChildEntityWithDTO.setMapsIdParentEntityWithDTO(this);
        }
        this.mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTO;
    }

    public MapsIdParentEntityWithDTO mapsIdChildEntityWithDTO(MapsIdChildEntityWithDTO mapsIdChildEntityWithDTO) {
        this.setMapsIdChildEntityWithDTO(mapsIdChildEntityWithDTO);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdParentEntityWithDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((MapsIdParentEntityWithDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdParentEntityWithDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            "}";
    }
}
