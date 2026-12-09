package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MapsIdChildEntityWithDTO.
 */
@Entity
@Table(name = "maps_id_child_with_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdChildEntityWithDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "date")
    private Instant date;

    @JsonIgnoreProperties(value = { "mapsIdChildEntityWithDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id")
    private MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO;

    @JsonIgnoreProperties(value = { "mapsIdChildEntityWithDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "mapsIdChildEntityWithDTO")
    private MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MapsIdChildEntityWithDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDate() {
        return this.date;
    }

    public MapsIdChildEntityWithDTO date(Instant date) {
        this.setDate(date);
        return this;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public MapsIdParentEntityWithDTO getMapsIdParentEntityWithDTO() {
        return this.mapsIdParentEntityWithDTO;
    }

    public void setMapsIdParentEntityWithDTO(MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO) {
        this.mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTO;
    }

    public MapsIdChildEntityWithDTO mapsIdParentEntityWithDTO(MapsIdParentEntityWithDTO mapsIdParentEntityWithDTO) {
        this.setMapsIdParentEntityWithDTO(mapsIdParentEntityWithDTO);
        return this;
    }

    public MapsIdGrandchildEntityWithDTO getMapsIdGrandchildEntityWithDTO() {
        return this.mapsIdGrandchildEntityWithDTO;
    }

    public void setMapsIdGrandchildEntityWithDTO(MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO) {
        if (this.mapsIdGrandchildEntityWithDTO != null) {
            this.mapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(null);
        }
        if (mapsIdGrandchildEntityWithDTO != null) {
            mapsIdGrandchildEntityWithDTO.setMapsIdChildEntityWithDTO(this);
        }
        this.mapsIdGrandchildEntityWithDTO = mapsIdGrandchildEntityWithDTO;
    }

    public MapsIdChildEntityWithDTO mapsIdGrandchildEntityWithDTO(MapsIdGrandchildEntityWithDTO mapsIdGrandchildEntityWithDTO) {
        this.setMapsIdGrandchildEntityWithDTO(mapsIdGrandchildEntityWithDTO);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdChildEntityWithDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((MapsIdChildEntityWithDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdChildEntityWithDTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            "}";
    }
}
