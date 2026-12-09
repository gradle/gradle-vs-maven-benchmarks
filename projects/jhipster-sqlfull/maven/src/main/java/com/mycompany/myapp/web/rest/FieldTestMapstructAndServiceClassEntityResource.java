package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.FieldTestMapstructAndServiceClassEntityRepository;
import com.mycompany.myapp.service.FieldTestMapstructAndServiceClassEntityService;
import com.mycompany.myapp.service.dto.FieldTestMapstructAndServiceClassEntityDTO;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.FieldTestMapstructAndServiceClassEntity}.
 */
@RestController
@RequestMapping("/api/field-test-mapstruct-and-service-class-entities")
public class FieldTestMapstructAndServiceClassEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestMapstructAndServiceClassEntityResource.class);

    private static final String ENTITY_NAME = "fieldTestMapstructAndServiceClassEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final FieldTestMapstructAndServiceClassEntityService fieldTestMapstructAndServiceClassEntityService;

    private final FieldTestMapstructAndServiceClassEntityRepository fieldTestMapstructAndServiceClassEntityRepository;

    public FieldTestMapstructAndServiceClassEntityResource(
        FieldTestMapstructAndServiceClassEntityService fieldTestMapstructAndServiceClassEntityService,
        FieldTestMapstructAndServiceClassEntityRepository fieldTestMapstructAndServiceClassEntityRepository
    ) {
        this.fieldTestMapstructAndServiceClassEntityService = fieldTestMapstructAndServiceClassEntityService;
        this.fieldTestMapstructAndServiceClassEntityRepository = fieldTestMapstructAndServiceClassEntityRepository;
    }

    /**
     * {@code POST  /field-test-mapstruct-and-service-class-entities} : Create a new fieldTestMapstructAndServiceClassEntity.
     *
     * @param fieldTestMapstructAndServiceClassEntityDTO the fieldTestMapstructAndServiceClassEntityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTestMapstructAndServiceClassEntityDTO, or with status {@code 400 (Bad Request)} if the fieldTestMapstructAndServiceClassEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTestMapstructAndServiceClassEntityDTO> createFieldTestMapstructAndServiceClassEntity(
        @Valid @RequestBody FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save FieldTestMapstructAndServiceClassEntity : {}", fieldTestMapstructAndServiceClassEntityDTO);
        if (fieldTestMapstructAndServiceClassEntityDTO.getId() != null) {
            throw new BadRequestAlertException(
                "A new fieldTestMapstructAndServiceClassEntity cannot already have an ID",
                ENTITY_NAME,
                "idexists"
            );
        }
        fieldTestMapstructAndServiceClassEntityDTO = fieldTestMapstructAndServiceClassEntityService.save(
            fieldTestMapstructAndServiceClassEntityDTO
        );
        return ResponseEntity.created(
            new URI("/api/field-test-mapstruct-and-service-class-entities/" + fieldTestMapstructAndServiceClassEntityDTO.getId())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    fieldTestMapstructAndServiceClassEntityDTO.getId().toString()
                )
            )
            .body(fieldTestMapstructAndServiceClassEntityDTO);
    }

    /**
     * {@code PUT  /field-test-mapstruct-and-service-class-entities/:id} : Updates an existing fieldTestMapstructAndServiceClassEntity.
     *
     * @param id the id of the fieldTestMapstructAndServiceClassEntityDTO to save.
     * @param fieldTestMapstructAndServiceClassEntityDTO the fieldTestMapstructAndServiceClassEntityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestMapstructAndServiceClassEntityDTO,
     * or with status {@code 400 (Bad Request)} if the fieldTestMapstructAndServiceClassEntityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestMapstructAndServiceClassEntityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTestMapstructAndServiceClassEntityDTO> updateFieldTestMapstructAndServiceClassEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) throws URISyntaxException {
        LOG.debug(
            "REST request to update FieldTestMapstructAndServiceClassEntity : {}, {}",
            id,
            fieldTestMapstructAndServiceClassEntityDTO
        );
        if (fieldTestMapstructAndServiceClassEntityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestMapstructAndServiceClassEntityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestMapstructAndServiceClassEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTestMapstructAndServiceClassEntityDTO = fieldTestMapstructAndServiceClassEntityService.update(
            fieldTestMapstructAndServiceClassEntityDTO
        );
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    fieldTestMapstructAndServiceClassEntityDTO.getId().toString()
                )
            )
            .body(fieldTestMapstructAndServiceClassEntityDTO);
    }

    /**
     * {@code PATCH  /field-test-mapstruct-and-service-class-entities/:id} : Partial updates given fields of an existing fieldTestMapstructAndServiceClassEntity, field will ignore if it is null
     *
     * @param id the id of the fieldTestMapstructAndServiceClassEntityDTO to save.
     * @param fieldTestMapstructAndServiceClassEntityDTO the fieldTestMapstructAndServiceClassEntityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestMapstructAndServiceClassEntityDTO,
     * or with status {@code 400 (Bad Request)} if the fieldTestMapstructAndServiceClassEntityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTestMapstructAndServiceClassEntityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestMapstructAndServiceClassEntityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTestMapstructAndServiceClassEntityDTO> partialUpdateFieldTestMapstructAndServiceClassEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTestMapstructAndServiceClassEntityDTO fieldTestMapstructAndServiceClassEntityDTO
    ) throws URISyntaxException {
        LOG.debug(
            "REST request to partially update FieldTestMapstructAndServiceClassEntity : {}, {}",
            id,
            fieldTestMapstructAndServiceClassEntityDTO
        );
        if (fieldTestMapstructAndServiceClassEntityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestMapstructAndServiceClassEntityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestMapstructAndServiceClassEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTestMapstructAndServiceClassEntityDTO> result = fieldTestMapstructAndServiceClassEntityService.partialUpdate(
            fieldTestMapstructAndServiceClassEntityDTO
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                fieldTestMapstructAndServiceClassEntityDTO.getId().toString()
            )
        );
    }

    /**
     * {@code GET  /field-test-mapstruct-and-service-class-entities} : get all the Field Test Mapstruct And Service Class Entities.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Field Test Mapstruct And Service Class Entities in body.
     */
    @GetMapping("")
    public List<FieldTestMapstructAndServiceClassEntityDTO> getAllFieldTestMapstructAndServiceClassEntities() {
        LOG.debug("REST request to get all FieldTestMapstructAndServiceClassEntities");
        return fieldTestMapstructAndServiceClassEntityService.findAll();
    }

    /**
     * {@code GET  /field-test-mapstruct-and-service-class-entities/:id} : get the "id" fieldTestMapstructAndServiceClassEntity.
     *
     * @param id the id of the fieldTestMapstructAndServiceClassEntityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTestMapstructAndServiceClassEntityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTestMapstructAndServiceClassEntityDTO> getFieldTestMapstructAndServiceClassEntity(
        @PathVariable("id") Long id
    ) {
        LOG.debug("REST request to get FieldTestMapstructAndServiceClassEntity : {}", id);
        Optional<FieldTestMapstructAndServiceClassEntityDTO> fieldTestMapstructAndServiceClassEntityDTO =
            fieldTestMapstructAndServiceClassEntityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fieldTestMapstructAndServiceClassEntityDTO);
    }

    /**
     * {@code DELETE  /field-test-mapstruct-and-service-class-entities/:id} : delete the "id" fieldTestMapstructAndServiceClassEntity.
     *
     * @param id the id of the fieldTestMapstructAndServiceClassEntityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTestMapstructAndServiceClassEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTestMapstructAndServiceClassEntity : {}", id);
        fieldTestMapstructAndServiceClassEntityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
