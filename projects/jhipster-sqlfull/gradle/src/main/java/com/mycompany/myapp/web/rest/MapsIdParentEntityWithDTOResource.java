package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MapsIdParentEntityWithDTORepository;
import com.mycompany.myapp.service.MapsIdParentEntityWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdParentEntityWithDTODTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdParentEntityWithDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-parent-entity-with-dtos")
public class MapsIdParentEntityWithDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdParentEntityWithDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdParentEntityWithDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdParentEntityWithDTOService mapsIdParentEntityWithDTOService;

    private final MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository;

    public MapsIdParentEntityWithDTOResource(
        MapsIdParentEntityWithDTOService mapsIdParentEntityWithDTOService,
        MapsIdParentEntityWithDTORepository mapsIdParentEntityWithDTORepository
    ) {
        this.mapsIdParentEntityWithDTOService = mapsIdParentEntityWithDTOService;
        this.mapsIdParentEntityWithDTORepository = mapsIdParentEntityWithDTORepository;
    }

    /**
     * {@code POST  /maps-id-parent-entity-with-dtos} : Create a new mapsIdParentEntityWithDTO.
     *
     * @param mapsIdParentEntityWithDTODTO the mapsIdParentEntityWithDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdParentEntityWithDTODTO, or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdParentEntityWithDTODTO> createMapsIdParentEntityWithDTO(
        @RequestBody MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdParentEntityWithDTO : {}", mapsIdParentEntityWithDTODTO);
        if (mapsIdParentEntityWithDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdParentEntityWithDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOService.save(mapsIdParentEntityWithDTODTO);
        return ResponseEntity.created(new URI("/api/maps-id-parent-entity-with-dtos/" + mapsIdParentEntityWithDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithDTODTO.getId().toString())
            )
            .body(mapsIdParentEntityWithDTODTO);
    }

    /**
     * {@code PUT  /maps-id-parent-entity-with-dtos/:id} : Updates an existing mapsIdParentEntityWithDTO.
     *
     * @param id the id of the mapsIdParentEntityWithDTODTO to save.
     * @param mapsIdParentEntityWithDTODTO the mapsIdParentEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdParentEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdParentEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdParentEntityWithDTODTO> updateMapsIdParentEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdParentEntityWithDTO : {}, {}", id, mapsIdParentEntityWithDTODTO);
        if (mapsIdParentEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdParentEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdParentEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOService.update(mapsIdParentEntityWithDTODTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithDTODTO.getId().toString())
            )
            .body(mapsIdParentEntityWithDTODTO);
    }

    /**
     * {@code PATCH  /maps-id-parent-entity-with-dtos/:id} : Partial updates given fields of an existing mapsIdParentEntityWithDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdParentEntityWithDTODTO to save.
     * @param mapsIdParentEntityWithDTODTO the mapsIdParentEntityWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdParentEntityWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdParentEntityWithDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdParentEntityWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdParentEntityWithDTODTO> partialUpdateMapsIdParentEntityWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdParentEntityWithDTODTO mapsIdParentEntityWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdParentEntityWithDTO : {}, {}", id, mapsIdParentEntityWithDTODTO);
        if (mapsIdParentEntityWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdParentEntityWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdParentEntityWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdParentEntityWithDTODTO> result = mapsIdParentEntityWithDTOService.partialUpdate(mapsIdParentEntityWithDTODTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-parent-entity-with-dtos} : get all the Maps Id Parent Entity With DTOS.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Parent Entity With DTOS in body.
     */
    @GetMapping("")
    public List<MapsIdParentEntityWithDTODTO> getAllMapsIdParentEntityWithDTOS(
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("mapsidchildentitywithdto-is-null".equals(filter)) {
            LOG.debug("REST request to get all MapsIdParentEntityWithDTOs where mapsIdChildEntityWithDTO is null");
            return mapsIdParentEntityWithDTOService.findAllWhereMapsIdChildEntityWithDTOIsNull();
        }
        LOG.debug("REST request to get all MapsIdParentEntityWithDTOS");
        return mapsIdParentEntityWithDTOService.findAll();
    }

    /**
     * {@code GET  /maps-id-parent-entity-with-dtos/:id} : get the "id" mapsIdParentEntityWithDTO.
     *
     * @param id the id of the mapsIdParentEntityWithDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdParentEntityWithDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapsIdParentEntityWithDTODTO> getMapsIdParentEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdParentEntityWithDTO : {}", id);
        Optional<MapsIdParentEntityWithDTODTO> mapsIdParentEntityWithDTODTO = mapsIdParentEntityWithDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapsIdParentEntityWithDTODTO);
    }

    /**
     * {@code DELETE  /maps-id-parent-entity-with-dtos/:id} : delete the "id" mapsIdParentEntityWithDTO.
     *
     * @param id the id of the mapsIdParentEntityWithDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdParentEntityWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdParentEntityWithDTO : {}", id);
        mapsIdParentEntityWithDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
