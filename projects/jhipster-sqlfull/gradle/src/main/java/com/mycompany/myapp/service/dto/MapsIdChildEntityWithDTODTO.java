package com.mycompany.myapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.MapsIdChildEntityWithDTO} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MapsIdChildEntityWithDTODTO implements Serializable {

    private Long id;

    private Instant date;

    private MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTO;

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

    public MapsIdParentEntityWithDTODTO getMapsIdParentEntityWithDTO() {
        return mapsIdParentEntityWithDTO;
    }

    public void setMapsIdParentEntityWithDTO(MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTO) {
        this.mapsIdParentEntityWithDTO = mapsIdParentEntityWithDTO;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapsIdChildEntityWithDTODTO)) {
            return false;
        }

        MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO = (MapsIdChildEntityWithDTODTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mapsIdChildEntityWithDTODTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapsIdChildEntityWithDTODTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            ", mapsIdParentEntityWithDTO=" + getMapsIdParentEntityWithDTO() +
            "}";
    }
}
