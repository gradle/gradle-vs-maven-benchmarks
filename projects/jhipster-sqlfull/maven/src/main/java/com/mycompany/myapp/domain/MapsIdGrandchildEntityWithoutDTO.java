package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MapsIdGrandchildEntityWithoutDTO.
 */
@Entity
@Table(name = "maps_id_grandchild_wo_dto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdGrandchildEntityWithoutDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "date")
    private Instant date;

    @JsonIgnoreProperties(value = { "mapsIdParentEntityWithoutDTO", "mapsIdGrandchildEntityWithoutDTO" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id")
    private MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MapsIdGrandchildEntityWithoutDTO id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDate() {
        return this.date;
    }

    public MapsIdGrandchildEntityWithoutDTO date(Instant date) {
        this.setDate(date);
        return this;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public MapsIdChildEntityWithoutDTO getMapsIdChildEntityWithoutDTO() {
        return this.mapsIdChildEntityWithoutDTO;
    }

    public void setMapsIdChildEntityWithoutDTO(MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO) {
        this.mapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTO;
    }

    public MapsIdGrandchildEntityWithoutDTO mapsIdChildEntityWithoutDTO(MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO) {
        this.setMapsIdChildEntityWithoutDTO(mapsIdChildEntityWithoutDTO);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdGrandchildEntityWithoutDTO)) {
            return false;
        }
        return getId() != null && getId().equals(((MapsIdGrandchildEntityWithoutDTO) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdGrandchildEntityWithoutDTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            "}";
    }
}
