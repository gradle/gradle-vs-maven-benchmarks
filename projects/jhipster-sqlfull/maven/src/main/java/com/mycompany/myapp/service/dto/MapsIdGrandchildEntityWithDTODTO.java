package com.mycompany.myapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdGrandchildEntityWithDTODTO implements Serializable {

    private Long id;

    private Instant date;

    private MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTO;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public MapsIdChildEntityWithDTODTO getMapsIdChildEntityWithDTO() {
        return mapsIdChildEntityWithDTO;
    }

    public void setMapsIdChildEntityWithDTO(MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTO) {
        this.mapsIdChildEntityWithDTO = mapsIdChildEntityWithDTO;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdGrandchildEntityWithDTODTO)) {
            return false;
        }

        MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO = (MapsIdGrandchildEntityWithDTODTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mapsIdGrandchildEntityWithDTODTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdGrandchildEntityWithDTODTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            ", mapsIdChildEntityWithDTO=" + getMapsIdChildEntityWithDTO() +
            "}";
    }
}
