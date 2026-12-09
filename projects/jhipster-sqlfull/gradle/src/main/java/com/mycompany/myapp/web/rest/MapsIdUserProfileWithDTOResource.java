package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MapsIdUserProfileWithDTORepository;
import com.mycompany.myapp.service.MapsIdUserProfileWithDTOService;
import com.mycompany.myapp.service.dto.MapsIdUserProfileWithDTODTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdUserProfileWithDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-user-profile-with-dtos")
public class MapsIdUserProfileWithDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdUserProfileWithDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdUserProfileWithDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdUserProfileWithDTOService mapsIdUserProfileWithDTOService;

    private final MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepository;

    public MapsIdUserProfileWithDTOResource(
        MapsIdUserProfileWithDTOService mapsIdUserProfileWithDTOService,
        MapsIdUserProfileWithDTORepository mapsIdUserProfileWithDTORepository
    ) {
        this.mapsIdUserProfileWithDTOService = mapsIdUserProfileWithDTOService;
        this.mapsIdUserProfileWithDTORepository = mapsIdUserProfileWithDTORepository;
    }

    /**
     * {@code POST  /maps-id-user-profile-with-dtos} : Create a new mapsIdUserProfileWithDTO.
     *
     * @param mapsIdUserProfileWithDTODTO the mapsIdUserProfileWithDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdUserProfileWithDTODTO, or with status {@code 400 (Bad Request)} if the mapsIdUserProfileWithDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdUserProfileWithDTODTO> createMapsIdUserProfileWithDTO(
        @RequestBody MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdUserProfileWithDTO : {}", mapsIdUserProfileWithDTODTO);
        if (mapsIdUserProfileWithDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdUserProfileWithDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (Objects.isNull(mapsIdUserProfileWithDTODTO.getUser())) {
            throw new BadRequestAlertException("Invalid association value provided", ENTITY_NAME, "null");
        }
        mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOService.save(mapsIdUserProfileWithDTODTO);
        return ResponseEntity.created(new URI("/api/maps-id-user-profile-with-dtos/" + mapsIdUserProfileWithDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapsIdUserProfileWithDTODTO.getId().toString())
            )
            .body(mapsIdUserProfileWithDTODTO);
    }

    /**
     * {@code PUT  /maps-id-user-profile-with-dtos/:id} : Updates an existing mapsIdUserProfileWithDTO.
     *
     * @param id the id of the mapsIdUserProfileWithDTODTO to save.
     * @param mapsIdUserProfileWithDTODTO the mapsIdUserProfileWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdUserProfileWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdUserProfileWithDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdUserProfileWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdUserProfileWithDTODTO> updateMapsIdUserProfileWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdUserProfileWithDTO : {}, {}", id, mapsIdUserProfileWithDTODTO);
        if (mapsIdUserProfileWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdUserProfileWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdUserProfileWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOService.update(mapsIdUserProfileWithDTODTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdUserProfileWithDTODTO.getId().toString()))
            .body(mapsIdUserProfileWithDTODTO);
    }

    /**
     * {@code PATCH  /maps-id-user-profile-with-dtos/:id} : Partial updates given fields of an existing mapsIdUserProfileWithDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdUserProfileWithDTODTO to save.
     * @param mapsIdUserProfileWithDTODTO the mapsIdUserProfileWithDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdUserProfileWithDTODTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdUserProfileWithDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdUserProfileWithDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdUserProfileWithDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdUserProfileWithDTODTO> partialUpdateMapsIdUserProfileWithDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdUserProfileWithDTODTO mapsIdUserProfileWithDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdUserProfileWithDTO : {}, {}", id, mapsIdUserProfileWithDTODTO);
        if (mapsIdUserProfileWithDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdUserProfileWithDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdUserProfileWithDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdUserProfileWithDTODTO> result = mapsIdUserProfileWithDTOService.partialUpdate(mapsIdUserProfileWithDTODTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdUserProfileWithDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-user-profile-with-dtos} : get all the Maps Id User Profile With DTOS.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id User Profile With DTOS in body.
     */
    @GetMapping("")
    public List<MapsIdUserProfileWithDTODTO> getAllMapsIdUserProfileWithDTOS(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MapsIdUserProfileWithDTOS");
        if (eagerload) {
            return mapsIdUserProfileWithDTOService.findAllWithEagerRelationships();
        } else {
            return mapsIdUserProfileWithDTOService.findAll();
        }
    }

    /**
     * {@code GET  /maps-id-user-profile-with-dtos/:id} : get the "id" mapsIdUserProfileWithDTO.
     *
     * @param id the id of the mapsIdUserProfileWithDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdUserProfileWithDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapsIdUserProfileWithDTODTO> getMapsIdUserProfileWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdUserProfileWithDTO : {}", id);
        Optional<MapsIdUserProfileWithDTODTO> mapsIdUserProfileWithDTODTO = mapsIdUserProfileWithDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapsIdUserProfileWithDTODTO);
    }

    /**
     * {@code DELETE  /maps-id-user-profile-with-dtos/:id} : delete the "id" mapsIdUserProfileWithDTO.
     *
     * @param id the id of the mapsIdUserProfileWithDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdUserProfileWithDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdUserProfileWithDTO : {}", id);
        mapsIdUserProfileWithDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
