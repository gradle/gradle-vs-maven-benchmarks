package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO;
import com.mycompany.myapp.repository.MapsIdChildEntityWithoutDTORepository;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO}.
 */
@RestController
@RequestMapping("/api/maps-id-child-entity-without-dtos")
@Transactional(rollbackFor = Exception.class)
public class MapsIdChildEntityWithoutDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(MapsIdChildEntityWithoutDTOResource.class);

    private static final String ENTITY_NAME = "mapsIdChildEntityWithoutDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository;

    private final MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository;

    public MapsIdChildEntityWithoutDTOResource(
        MapsIdChildEntityWithoutDTORepository mapsIdChildEntityWithoutDTORepository,
        MapsIdParentEntityWithoutDTORepository mapsIdParentEntityWithoutDTORepository
    ) {
        this.mapsIdChildEntityWithoutDTORepository = mapsIdChildEntityWithoutDTORepository;
        this.mapsIdParentEntityWithoutDTORepository = mapsIdParentEntityWithoutDTORepository;
    }

    /**
     * {@code POST  /maps-id-child-entity-without-dtos} : Create a new mapsIdChildEntityWithoutDTO.
     *
     * @param mapsIdChildEntityWithoutDTO the mapsIdChildEntityWithoutDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapsIdChildEntityWithoutDTO, or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithoutDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapsIdChildEntityWithoutDTO> createMapsIdChildEntityWithoutDTO(
        @RequestBody MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MapsIdChildEntityWithoutDTO : {}", mapsIdChildEntityWithoutDTO);
        if (mapsIdChildEntityWithoutDTO.getId() != null) {
            throw new BadRequestAlertException("A new mapsIdChildEntityWithoutDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (Objects.isNull(mapsIdChildEntityWithoutDTO.getMapsIdParentEntityWithoutDTO())) {
            throw new BadRequestAlertException("Invalid association value provided", ENTITY_NAME, "null");
        }
        Long mapsIdParentEntityWithoutDTOId = mapsIdChildEntityWithoutDTO.getMapsIdParentEntityWithoutDTO().getId();
        mapsIdParentEntityWithoutDTORepository
            .findById(mapsIdParentEntityWithoutDTOId)
            .ifPresent(mapsIdChildEntityWithoutDTO::mapsIdParentEntityWithoutDTO);
        mapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.save(mapsIdChildEntityWithoutDTO);
        return ResponseEntity.created(new URI("/api/maps-id-child-entity-without-dtos/" + mapsIdChildEntityWithoutDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithoutDTO.getId().toString())
            )
            .body(mapsIdChildEntityWithoutDTO);
    }

    /**
     * {@code PUT  /maps-id-child-entity-without-dtos/:id} : Updates an existing mapsIdChildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdChildEntityWithoutDTO to save.
     * @param mapsIdChildEntityWithoutDTO the mapsIdChildEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdChildEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithoutDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdChildEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MapsIdChildEntityWithoutDTO> updateMapsIdChildEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapsIdChildEntityWithoutDTO : {}, {}", id, mapsIdChildEntityWithoutDTO);
        if (mapsIdChildEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdChildEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdChildEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.save(mapsIdChildEntityWithoutDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithoutDTO.getId().toString()))
            .body(mapsIdChildEntityWithoutDTO);
    }

    /**
     * {@code PATCH  /maps-id-child-entity-without-dtos/:id} : Partial updates given fields of an existing mapsIdChildEntityWithoutDTO, field will ignore if it is null
     *
     * @param id the id of the mapsIdChildEntityWithoutDTO to save.
     * @param mapsIdChildEntityWithoutDTO the mapsIdChildEntityWithoutDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapsIdChildEntityWithoutDTO,
     * or with status {@code 400 (Bad Request)} if the mapsIdChildEntityWithoutDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapsIdChildEntityWithoutDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapsIdChildEntityWithoutDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapsIdChildEntityWithoutDTO> partialUpdateMapsIdChildEntityWithoutDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MapsIdChildEntityWithoutDTO mapsIdChildEntityWithoutDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MapsIdChildEntityWithoutDTO : {}, {}", id, mapsIdChildEntityWithoutDTO);
        if (mapsIdChildEntityWithoutDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapsIdChildEntityWithoutDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mapsIdChildEntityWithoutDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MapsIdChildEntityWithoutDTO> result = mapsIdChildEntityWithoutDTORepository
            .findById(mapsIdChildEntityWithoutDTO.getId())
            .map(existingMapsIdChildEntityWithoutDTO -> {
                updateIfPresent(existingMapsIdChildEntityWithoutDTO::setDate, mapsIdChildEntityWithoutDTO.getDate());

                return existingMapsIdChildEntityWithoutDTO;
            })
            .map(mapsIdChildEntityWithoutDTORepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapsIdChildEntityWithoutDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /maps-id-child-entity-without-dtos} : get all the Maps Id Child Entity Without DTOS.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maps Id Child Entity Without DTOS in body.
     */
    @GetMapping("")
    @Transactional(readOnly = true)
    public List<MapsIdChildEntityWithoutDTO> getAllMapsIdChildEntityWithoutDTOS(
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("mapsidgrandchildentitywithoutdto-is-null".equals(filter)) {
            LOG.debug("REST request to get all MapsIdChildEntityWithoutDTOs where mapsIdGrandchildEntityWithoutDTO is null");
            return StreamSupport.stream(mapsIdChildEntityWithoutDTORepository.findAll().spliterator(), false)
                .filter(mapsIdChildEntityWithoutDTO -> mapsIdChildEntityWithoutDTO.getMapsIdGrandchildEntityWithoutDTO() == null)
                .toList();
        }
        LOG.debug("REST request to get all MapsIdChildEntityWithoutDTOS");
        return mapsIdChildEntityWithoutDTORepository.findAll();
    }

    /**
     * {@code GET  /maps-id-child-entity-without-dtos/:id} : get the "id" mapsIdChildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdChildEntityWithoutDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapsIdChildEntityWithoutDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<MapsIdChildEntityWithoutDTO> getMapsIdChildEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapsIdChildEntityWithoutDTO : {}", id);
        Optional<MapsIdChildEntityWithoutDTO> mapsIdChildEntityWithoutDTO = mapsIdChildEntityWithoutDTORepository.findById(id);
        return ResponseUtil.wrapOrNotFound(mapsIdChildEntityWithoutDTO);
    }

    /**
     * {@code DELETE  /maps-id-child-entity-without-dtos/:id} : delete the "id" mapsIdChildEntityWithoutDTO.
     *
     * @param id the id of the mapsIdChildEntityWithoutDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapsIdChildEntityWithoutDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MapsIdChildEntityWithoutDTO : {}", id);
        mapsIdChildEntityWithoutDTORepository.deleteById(id);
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
