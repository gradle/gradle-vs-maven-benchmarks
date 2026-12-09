package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithoutDTORepository;
import com.mycompany.myapp.repository.MapsIdGrandchildEntityWithoutDTORepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-grandchild-entity-without-dtos")
@Transactional(rollbackFor = Exception.class)
public class MapsIdGrandchildEntityWithoutDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdGrandchildEntityWithoutDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdGrandchildEntityWithoutDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdGrandchildEntityWithoutDTORepository mapsIdGrandchildEntityWithoutDTORepository;

    private final MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository;

    public MapsIdGrandchildEntityWithoutDTOResource(
        MapsIdGrandchildEntityWithoutDTORepository mapsIdGrandchildEntityWithoutDTORepository,
        MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository
    ) {
        this.mapsIdGrandchildEntityWithoutDTORepository = mapsIdGrandchildEntityWithoutDTORepository;
        this.mapsIdChildEntityWithoutDTORepository = mapsIdChildEntityWithoutDTORepository;
    }

    /**
     * {@code POST  /maps-id-grandchild-entity-without-dtos} : Create a new mapsIdGrandchildEntityWithoutDTO.
     *
     * @param mapsIdGrandchildEntityWithoutDTO the mapsIdGrandchildEntityWithoutDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdGrandchildEntityWithoutDTO, or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithoutDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdGrandchildEntityWithoutDTO> createMapsIdGrandchildEntityWithoutDTO(
        @RequestBody MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdGrandchildEntityWithoutDTO : {}", mapsIdGrandchildEntityWithoutDTO);
        if (mapsIdGrandchildEntityWithoutDTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdGrandchildEntityWithoutDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (Objects.isNull(mapsIdGrandchildEntityWithoutDTO.getMapsIdChildEntityWithoutDTO())) {
            throw new BadRequestAlertException("Invalid association value provided", ENTITY_NAME, "null");
        }
        Long mapsIdChildEntityWithoutDTOId = mapsIdGrandchildEntityWithoutDTO.getMapsIdChildEntityWithoutDTO().getId();
        mapsIdChildEntityWithoutDTORepository
            .findById(mapsIdChildEntityWithoutDTOId)
            .ifPresent(mapsIdGrandchildEntityWithoutDTO::mapsIdChildEntityWithoutDTO);
        mapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.save(mapsIdGrandchildEntityWithoutDTO);
        return ResponseEntity.created(new URI("/api/maps-id-grandchild-entity-without-dtos/" + mapsIdGrandchildEntityWithoutDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    mapsIdGrandchildEntityWithoutDTO.getId().toString()
                )
            )
            .body(mapsIdGrandchildEntityWithoutDTO);
    }

    /**
     * {@code PUT  /maps-id-grandchild-entity-without-dtos/:id} : Updates an existing mapsIdGrandchildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithoutDTO to save.
     * @param mapsIdGrandchildEntityWithoutDTO the mapsIdGrandchildEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdGrandchildEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithoutDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdGrandchildEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdGrandchildEntityWithoutDTO> updateMapsIdGrandchildEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdGrandchildEntityWithoutDTO : {}, {}", id, mapsIdGrandchildEntityWithoutDTO);
        if (mapsIdGrandchildEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdGrandchildEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdGrandchildEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.save(mapsIdGrandchildEntityWithoutDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdGrandchildEntityWithoutDTO.getId().toString())
            )
            .body(mapsIdGrandchildEntityWithoutDTO);
    }

    /**
     * {@code PATCH  /maps-id-grandchild-entity-without-dtos/:id} : Partial updates given fields of an existing mapsIdGrandchildEntityWithoutDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdGrandchildEntityWithoutDTO to save.
     * @param mapsIdGrandchildEntityWithoutDTO the mapsIdGrandchildEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdGrandchildEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdGrandchildEntityWithoutDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdGrandchildEntityWithoutDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdGrandchildEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdGrandchildEntityWithoutDTO> partialUpdateMapsIdGrandchildEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdGrandchildEntityWithoutDTO mapsIdGrandchildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdGrandchildEntityWithoutDTO : {}, {}", id, mapsIdGrandchildEntityWithoutDTO);
        if (mapsIdGrandchildEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdGrandchildEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdGrandchildEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdGrandchildEntityWithoutDTO> result = mapsIdGrandchildEntityWithoutDTORepository
            .findById(mapsIdGrandchildEntityWithoutDTO.getId())
            .map(existingMapsIdGrandchildEntityWithoutDTO -> {
                updateIfPresent(existingMapsIdGrandchildEntityWithoutDTO::setDate, mapsIdGrandchildEntityWithoutDTO.getDate());

                return existingMapsIdGrandchildEntityWithoutDTO;
            })
            .map(mapsIdGrandchildEntityWithoutDTORepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdGrandchildEntityWithoutDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-grandchild-entity-without-dtos} : get all the Maps Id Grandchild Entity Without DTOS.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Grandchild Entity Without DTOS in body.
     */
    @GetMapping("")
    @Transactional(readOnly = true)
    public List<MapsIdGrandchildEntityWithoutDTO> getAllMapsIdGrandchildEntityWithoutDTOS() {
        LOG.debug("REST request to get all MapsIdGrandchildEntityWithoutDTOS");
        return mapsIdGrandchildEntityWithoutDTORepository.findAll();
    }

    /**
     * {@code GET  /maps-id-grandchild-entity-without-dtos/:id} : get the "id" mapsIdGrandchildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithoutDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdGrandchildEntityWithoutDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<MapsIdGrandchildEntityWithoutDTO> getMapsIdGrandchildEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdGrandchildEntityWithoutDTO : {}", id);
        Optional<MapsIdGrandchildEntityWithoutDTO> mapsIdGrandchildEntityWithoutDTO = mapsIdGrandchildEntityWithoutDTORepository.findById(
            id
        );
        return ResponseUtil.wrapOrNotFound(mapsIdGrandchildEntityWithoutDTO);
    }

    /**
     * {@code DELETE  /maps-id-grandchild-entity-without-dtos/:id} : delete the "id" mapsIdGrandchildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdGrandchildEntityWithoutDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdGrandchildEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdGrandchildEntityWithoutDTO : {}", id);
        mapsIdGrandchildEntityWithoutDTORepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
