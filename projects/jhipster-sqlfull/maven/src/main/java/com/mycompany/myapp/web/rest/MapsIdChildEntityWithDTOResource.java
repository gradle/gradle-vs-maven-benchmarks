package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MapsIdChildEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdChildEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdChildEntityWithDTODTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdChildEntityWithDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-child-entity-with-dtos")
public class MapsIdChildEntityWithDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdChildEntityWithDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdChildEntityWithDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdChildEntityWithDTOService mapsIdChildEntityWithDTOService;

    private final MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository;

    public MapsIdChildEntityWithDTOResource(
        MapsIdChildEntityWithDTOService mapsIdChildEntityWithDTOService,
        MapsIdChildEntityWithDTORepository mapsIdChildEntityWithDTORepository
    ) {
        this.mapsIdChildEntityWithDTOService = mapsIdChildEntityWithDTOService;
        this.mapsIdChildEntityWithDTORepository = mapsIdChildEntityWithDTORepository;
    }

    /**
     * {@code POST  /maps-id-child-entity-with-dtos} : Create a new mapsIdChildEntityWithDTO.
     *
     * @param mapsIdChildEntityWithDTODTO the mapsIdChildEntityWithDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdChildEntityWithDTODTO, or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdChildEntityWithDTODTO> createMapsIdChildEntityWithDTO(
        @RequestBody MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdChildEntityWithDTO : {}", mapsIdChildEntityWithDTODTO);
        if (mapsIdChildEntityWithDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdChildEntityWithDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (Objects.isNull(mapsIdChildEntityWithDTODTO.getMapsIdParentEntityWithDTO())) {
            throw new BadRequestAlertException("Invalid association value provided", ENTITY_NAME, "null");
        }
        mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOService.save(mapsIdChildEntityWithDTODTO);
        return ResponseEntity.created(new URI("/api/maps-id-child-entity-with-dtos/" + mapsIdChildEntityWithDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithDTODTO.getId().toString())
            )
            .body(mapsIdChildEntityWithDTODTO);
    }

    /**
     * {@code PUT  /maps-id-child-entity-with-dtos/:id} : Updates an existing mapsIdChildEntityWithDTO.
     *
     * @param id the id of the mapsIdChildEntityWithDTODTO to save.
     * @param mapsIdChildEntityWithDTODTO the mapsIdChildEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdChildEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdChildEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdChildEntityWithDTODTO> updateMapsIdChildEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdChildEntityWithDTO : {}, {}", id, mapsIdChildEntityWithDTODTO);
        if (mapsIdChildEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdChildEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdChildEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOService.update(mapsIdChildEntityWithDTODTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithDTODTO.getId().toString()))
            .body(mapsIdChildEntityWithDTODTO);
    }

    /**
     * {@code PATCH  /maps-id-child-entity-with-dtos/:id} : Partial updates given fields of an existing mapsIdChildEntityWithDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdChildEntityWithDTODTO to save.
     * @param mapsIdChildEntityWithDTODTO the mapsIdChildEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdChildEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdChildEntityWithDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdChildEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdChildEntityWithDTODTO> partialUpdateMapsIdChildEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdChildEntityWithDTODTO mapsIdChildEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdChildEntityWithDTO : {}, {}", id, mapsIdChildEntityWithDTODTO);
        if (mapsIdChildEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdChildEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdChildEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdChildEntityWithDTODTO> result = mapsIdChildEntityWithDTOService.partialUpdate(mapsIdChildEntityWithDTODTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-child-entity-with-dtos} : get all the Maps Id Child Entity With DTOS.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Child Entity With DTOS in body.
     */
    @GetMapping("")
    public List<MapsIdChildEntityWithDTODTO> getAllMapsIdChildEntityWithDTOS(
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("mapsidgrandchildentitywithdto-is-null".equals(filter)) {
            LOG.debug("REST request to get all MapsIdChildEntityWithDTOs where mapsIdGrandchildEntityWithDTO is null");
            return mapsIdChildEntityWithDTOService.findAllWhereMapsIdGrandchildEntityWithDTOIsNull();
        }
        LOG.debug("REST request to get all MapsIdChildEntityWithDTOS");
        return mapsIdChildEntityWithDTOService.findAll();
    }

    /**
     * {@code GET  /maps-id-child-entity-with-dtos/:id} : get the "id" mapsIdChildEntityWithDTO.
     *
     * @param id the id of the mapsIdChildEntityWithDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdChildEntityWithDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapsIdChildEntityWithDTODTO> getMapsIdChildEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdChildEntityWithDTO : {}", id);
        Optional<MapsIdChildEntityWithDTODTO> mapsIdChildEntityWithDTODTO = mapsIdChildEntityWithDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapsIdChildEntityWithDTODTO);
    }

    /**
     * {@code DELETE  /maps-id-child-entity-with-dtos/:id} : delete the "id" mapsIdChildEntityWithDTO.
     *
     * @param id the id of the mapsIdChildEntityWithDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdChildEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdChildEntityWithDTO : {}", id);
        mapsIdChildEntityWithDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
