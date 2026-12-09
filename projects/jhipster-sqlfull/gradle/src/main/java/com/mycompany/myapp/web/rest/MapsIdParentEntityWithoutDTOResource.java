package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdParentEntityWithoutDTORepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-parent-entity-without-dtos")
@Transactional(rollbackFor = Exception.class)
public class MapsIdParentEntityWithoutDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdParentEntityWithoutDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdParentEntityWithoutDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository;

    public MapsIdParentEntityWithoutDTOResource(MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository) {
        this.mapsIdParentEntityWithoutDTORepository = mapsIdParentEntityWithoutDTORepository;
    }

    /**
     * {@code POST  /maps-id-parent-entity-without-dtos} : Create a new mapsIdParentEntityWithoutDTO.
     *
     * @param mapsIdParentEntityWithoutDTO the mapsIdParentEntityWithoutDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdParentEntityWithoutDTO, or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithoutDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdParentEntityWithoutDTO> createMapsIdParentEntityWithoutDTO(
        @RequestBody MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdParentEntityWithoutDTO : {}", mapsIdParentEntityWithoutDTO);
        if (mapsIdParentEntityWithoutDTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdParentEntityWithoutDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.save(mapsIdParentEntityWithoutDTO);
        return ResponseEntity.created(new URI("/api/maps-id-parent-entity-without-dtos/" + mapsIdParentEntityWithoutDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithoutDTO.getId().toString())
            )
            .body(mapsIdParentEntityWithoutDTO);
    }

    /**
     * {@code PUT  /maps-id-parent-entity-without-dtos/:id} : Updates an existing mapsIdParentEntityWithoutDTO.
     *
     * @param id the id of the mapsIdParentEntityWithoutDTO to save.
     * @param mapsIdParentEntityWithoutDTO the mapsIdParentEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdParentEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithoutDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdParentEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdParentEntityWithoutDTO> updateMapsIdParentEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdParentEntityWithoutDTO : {}, {}", id, mapsIdParentEntityWithoutDTO);
        if (mapsIdParentEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdParentEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdParentEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.save(mapsIdParentEntityWithoutDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithoutDTO.getId().toString())
            )
            .body(mapsIdParentEntityWithoutDTO);
    }

    /**
     * {@code PATCH  /maps-id-parent-entity-without-dtos/:id} : Partial updates given fields of an existing mapsIdParentEntityWithoutDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdParentEntityWithoutDTO to save.
     * @param mapsIdParentEntityWithoutDTO the mapsIdParentEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdParentEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdParentEntityWithoutDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdParentEntityWithoutDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdParentEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdParentEntityWithoutDTO> partialUpdateMapsIdParentEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdParentEntityWithoutDTO mapsIdParentEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdParentEntityWithoutDTO : {}, {}", id, mapsIdParentEntityWithoutDTO);
        if (mapsIdParentEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdParentEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdParentEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdParentEntityWithoutDTO> result = mapsIdParentEntityWithoutDTORepository
            .findById(mapsIdParentEntityWithoutDTO.getId())
            .map(existingMapsIdParentEntityWithoutDTO -> {
                updateIfPresent(existingMapsIdParentEntityWithoutDTO::setName, mapsIdParentEntityWithoutDTO.getName());

                return existingMapsIdParentEntityWithoutDTO;
            })
            .map(mapsIdParentEntityWithoutDTORepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdParentEntityWithoutDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-parent-entity-without-dtos} : get all the Maps Id Parent Entity Without DTOS.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Parent Entity Without DTOS in body.
     */
    @GetMapping("")
    public List<MapsIdParentEntityWithoutDTO> getAllMapsIdParentEntityWithoutDTOS(
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("mapsidchildentitywithoutdto-is-null".equals(filter)) {
            LOG.debug("REST request to get all MapsIdParentEntityWithoutDTOs where mapsIdChildEntityWithoutDTO is null");
            return StreamSupport.stream(mapsIdParentEntityWithoutDTORepository.findAll().spliterator(), false)
                .filter(mapsIdParentEntityWithoutDTO -> mapsIdParentEntityWithoutDTO.getMapsIdChildEntityWithoutDTO() == null)
                .toList();
        }
        LOG.debug("REST request to get all MapsIdParentEntityWithoutDTOS");
        return mapsIdParentEntityWithoutDTORepository.findAll();
    }

    /**
     * {@code GET  /maps-id-parent-entity-without-dtos/:id} : get the "id" mapsIdParentEntityWithoutDTO.
     *
     * @param id the id of the mapsIdParentEntityWithoutDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdParentEntityWithoutDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapsIdParentEntityWithoutDTO> getMapsIdParentEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdParentEntityWithoutDTO : {}", id);
        Optional<MapsIdParentEntityWithoutDTO> mapsIdParentEntityWithoutDTO = mapsIdParentEntityWithoutDTORepository.findById(id);
        return ResponseUtil.wrapOrNotFound(mapsIdParentEntityWithoutDTO);
    }

    /**
     * {@code DELETE  /maps-id-parent-entity-without-dtos/:id} : delete the "id" mapsIdParentEntityWithoutDTO.
     *
     * @param id the id of the mapsIdParentEntityWithoutDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdParentEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdParentEntityWithoutDTO : {}", id);
        mapsIdParentEntityWithoutDTORepository.deleteById(id);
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
