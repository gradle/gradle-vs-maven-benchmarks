package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MapsIdChildEntityWithoutDTO.
 */
@Entity
@Table(name = "maps_id_child_wo_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdChildEntityWithoutDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "date")
    private Instant date;

    @JsonIgnoreProperties(value = { "mapsIdChildEntityWithoutDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id")
    private MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO;

    @JsonIgnoreProperties(value = { "mapsIdChildEntityWithoutDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "mapsIdChildEntityWithoutDTO")
    private MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MapsIdChildEntityWithoutDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDate() {
        return this.date;
    }

    public MapsIdChildEntityWithoutDTO date(Instant date) {
        this.setDate(date);
        return this;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public MapsIdParentEntityWithoutDTO getMapsIdParentEntityWithoutDTO() {
        return this.mapsIdParentEntityWithoutDTO;
    }

    public void setMapsIdParentEntityWithoutDTO(MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO) {
        this.mapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTO;
    }

    public MapsIdChildEntityWithoutDTO mapsIdParentEntityWithoutDTO(MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO) {
        this.setMapsIdParentEntityWithoutDTO(mapsIdParentEntityWithoutDTO);
        return this;
    }

    public MapsIdGrandchildEntityWithoutDTO getMapsIdGrandchildEntityWithoutDTO() {
        return this.mapsIdGrandchildEntityWithoutDTO;
    }

    public void setMapsIdGrandchildEntityWithoutDTO(MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO) {
        if (this.mapsIdGrandchildEntityWithoutDTO != null) {
            this.mapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(null);
        }
        if (mapsIdGrandchildEntityWithoutDTO != null) {
            mapsIdGrandchildEntityWithoutDTO.setMapsIdChildEntityWithoutDTO(this);
        }
        this.mapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTO;
    }

    public MapsIdChildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO(MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO) {
        this.setMapsIdGrandchildEntityWithoutDTO(mapsIdGrandchildEntityWithoutDTO);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdChildEntityWithoutDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((MapsIdChildEntityWithoutDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdChildEntityWithoutDTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            "}";
    }
}
