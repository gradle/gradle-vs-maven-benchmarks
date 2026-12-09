package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MapsIdGrandchildEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdGrandchildEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdGrandchildEntityWithDTODTO;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-grandchild-entity-with-dtos")
public class MapsIdGrandchildEntityWithDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdGrandchildEntityWithDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdGrandchildEntityWithDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdGrandchildEntityWithDTOService mapsIdGrandchildEntityWithDTOService;

    private final MapsIdGrandchildEntityWithDTORepository mapsIdGrandchildEntityWithDTORepository;

    public MapsIdGrandchildEntityWithDTOResource(
        MapsIdGrandchildEntityWithDTOService mapsIdGrandchildEntityWithDTOService,
        MapsIdGrandchildEntityWithDTORepository mapsIdGrandchildEntityWithDTORepository
    ) {
        this.mapsIdGrandchildEntityWithDTOService = mapsIdGrandchildEntityWithDTOService;
        this.mapsIdGrandchildEntityWithDTORepository = mapsIdGrandchildEntityWithDTORepository;
    }

    /**
     * {@code POST  /maps-id-grandchild-entity-with-dtos} : Create a new mapsIdGrandchildEntityWithDTO.
     *
     * @param mapsIdGrandchildEntityWithDTODTO the mapsIdGrandchildEntityWithDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdGrandchildEntityWithDTODTO, or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdGrandchildEntityWithDTODTO> createMapsIdGrandchildEntityWithDTO(
        @RequestBody MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdGrandchildEntityWithDTO : {}", mapsIdGrandchildEntityWithDTODTO);
        if (mapsIdGrandchildEntityWithDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdGrandchildEntityWithDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (Objects.isNull(mapsIdGrandchildEntityWithDTODTO.getMapsIdChildEntityWithDTO())) {
            throw new BadRequestAlertException("Invalid association value provided", ENTITY_NAME, "null");
        }
        mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOService.save(mapsIdGrandchildEntityWithDTODTO);
        return ResponseEntity.created(new URI("/api/maps-id-grandchild-entity-with-dtos/" + mapsIdGrandchildEntityWithDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    mapsIdGrandchildEntityWithDTODTO.getId().toString()
                )
            )
            .body(mapsIdGrandchildEntityWithDTODTO);
    }

    /**
     * {@code PUT  /maps-id-grandchild-entity-with-dtos/:id} : Updates an existing mapsIdGrandchildEntityWithDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithDTODTO to save.
     * @param mapsIdGrandchildEntityWithDTODTO the mapsIdGrandchildEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdGrandchildEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdGrandchildEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdGrandchildEntityWithDTODTO> updateMapsIdGrandchildEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdGrandchildEntityWithDTO : {}, {}", id, mapsIdGrandchildEntityWithDTODTO);
        if (mapsIdGrandchildEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdGrandchildEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdGrandchildEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOService.update(mapsIdGrandchildEntityWithDTODTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdGrandchildEntityWithDTODTO.getId().toString())
            )
            .body(mapsIdGrandchildEntityWithDTODTO);
    }

    /**
     * {@code PATCH  /maps-id-grandchild-entity-with-dtos/:id} : Partial updates given fields of an existing mapsIdGrandchildEntityWithDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdGrandchildEntityWithDTODTO to save.
     * @param mapsIdGrandchildEntityWithDTODTO the mapsIdGrandchildEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdGrandchildEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdGrandchildEntityWithDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdGrandchildEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdGrandchildEntityWithDTODTO> partialUpdateMapsIdGrandchildEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdGrandchildEntityWithDTODTO mapsIdGrandchildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdGrandchildEntityWithDTO : {}, {}", id, mapsIdGrandchildEntityWithDTODTO);
        if (mapsIdGrandchildEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdGrandchildEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdGrandchildEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdGrandchildEntityWithDTODTO> result = mapsIdGrandchildEntityWithDTOService.partialUpdate(
            mapsIdGrandchildEntityWithDTODTO
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdGrandchildEntityWithDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-grandchild-entity-with-dtos} : get all the Maps Id Grandchild Entity With DTOS.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Grandchild Entity With DTOS in body.
     */
    @GetMapping("")
    public List<MapsIdGrandchildEntityWithDTODTO> getAllMapsIdGrandchildEntityWithDTOS() {
        LOG.debug("REST request to get all MapsIdGrandchildEntityWithDTOS");
        return mapsIdGrandchildEntityWithDTOService.findAll();
    }

    /**
     * {@code GET  /maps-id-grandchild-entity-with-dtos/:id} : get the "id" mapsIdGrandchildEntityWithDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdGrandchildEntityWithDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapsIdGrandchildEntityWithDTODTO> getMapsIdGrandchildEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdGrandchildEntityWithDTO : {}", id);
        Optional<MapsIdGrandchildEntityWithDTODTO> mapsIdGrandchildEntityWithDTODTO = mapsIdGrandchildEntityWithDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapsIdGrandchildEntityWithDTODTO);
    }

    /**
     * {@code DELETE  /maps-id-grandchild-entity-with-dtos/:id} : delete the "id" mapsIdGrandchildEntityWithDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdGrandchildEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdGrandchildEntityWithDTO : {}", id);
        mapsIdGrandchildEntityWithDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
