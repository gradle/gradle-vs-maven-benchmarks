package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.FieldTestServiceImplEntity;
import com.mycompany.myapp.repository.FieldTestServiceImplEntityRepository;
import com.mycompany.myapp.service.FieldTestServiceImplEntityService;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.FieldTestServiceImplEntity}.
 */
@RestController
@RequestMapping("/api/field-test-service-impl-entities")
public class FieldTestServiceImplEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestServiceImplEntityResource.class);

    private static final String ENTITY_NAME = "fieldTestServiceImplEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final FieldTestServiceImplEntityService fieldTestServiceImplEntityService;

    private final FieldTestServiceImplEntityRepository fieldTestServiceImplEntityRepository;

    public FieldTestServiceImplEntityResource(
        FieldTestServiceImplEntityService fieldTestServiceImplEntityService,
        FieldTestServiceImplEntityRepository fieldTestServiceImplEntityRepository
    ) {
        this.fieldTestServiceImplEntityService = fieldTestServiceImplEntityService;
        this.fieldTestServiceImplEntityRepository = fieldTestServiceImplEntityRepository;
    }

    /**
     * {@code POST  /field-test-service-impl-entities} : Create a new fieldTestServiceImplEntity.
     *
     * @param fieldTestServiceImplEntity the fieldTestServiceImplEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTestServiceImplEntity, or with status {@code 400 (Bad Request)} if the fieldTestServiceImplEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTestServiceImplEntity> createFieldTestServiceImplEntity(
        @Valid @RequestBody FieldTestServiceImplEntity fieldTestServiceImplEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to save FieldTestServiceImplEntity : {}", fieldTestServiceImplEntity);
        if (fieldTestServiceImplEntity.getId() != null) {
            throw new BadRequestAlertException("A new fieldTestServiceImplEntity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fieldTestServiceImplEntity = fieldTestServiceImplEntityService.save(fieldTestServiceImplEntity);
        return ResponseEntity.created(new URI("/api/field-test-service-impl-entities/" + fieldTestServiceImplEntity.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fieldTestServiceImplEntity.getId().toString())
            )
            .body(fieldTestServiceImplEntity);
    }

    /**
     * {@code PUT  /field-test-service-impl-entities/:id} : Updates an existing fieldTestServiceImplEntity.
     *
     * @param id the id of the fieldTestServiceImplEntity to save.
     * @param fieldTestServiceImplEntity the fieldTestServiceImplEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestServiceImplEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestServiceImplEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestServiceImplEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTestServiceImplEntity> updateFieldTestServiceImplEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTestServiceImplEntity fieldTestServiceImplEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to update FieldTestServiceImplEntity : {}, {}", id, fieldTestServiceImplEntity);
        if (fieldTestServiceImplEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestServiceImplEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestServiceImplEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTestServiceImplEntity = fieldTestServiceImplEntityService.update(fieldTestServiceImplEntity);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestServiceImplEntity.getId().toString()))
            .body(fieldTestServiceImplEntity);
    }

    /**
     * {@code PATCH  /field-test-service-impl-entities/:id} : Partial updates given fields of an existing fieldTestServiceImplEntity, field will ignore if it is null
     *
     * @param id the id of the fieldTestServiceImplEntity to save.
     * @param fieldTestServiceImplEntity the fieldTestServiceImplEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestServiceImplEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestServiceImplEntity is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTestServiceImplEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestServiceImplEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTestServiceImplEntity> partialUpdateFieldTestServiceImplEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTestServiceImplEntity fieldTestServiceImplEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FieldTestServiceImplEntity : {}, {}", id, fieldTestServiceImplEntity);
        if (fieldTestServiceImplEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestServiceImplEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestServiceImplEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTestServiceImplEntity> result = fieldTestServiceImplEntityService.partialUpdate(fieldTestServiceImplEntity);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestServiceImplEntity.getId().toString())
        );
    }

    /**
     * {@code GET  /field-test-service-impl-entities} : get all the Field Test Service Impl Entities.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Field Test Service Impl Entities in body.
     */
    @GetMapping("")
    public List<FieldTestServiceImplEntity> getAllFieldTestServiceImplEntities() {
        LOG.debug("REST request to get all FieldTestServiceImplEntities");
        return fieldTestServiceImplEntityService.findAll();
    }

    /**
     * {@code GET  /field-test-service-impl-entities/:id} : get the "id" fieldTestServiceImplEntity.
     *
     * @param id the id of the fieldTestServiceImplEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTestServiceImplEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTestServiceImplEntity> getFieldTestServiceImplEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FieldTestServiceImplEntity : {}", id);
        Optional<FieldTestServiceImplEntity> fieldTestServiceImplEntity = fieldTestServiceImplEntityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fieldTestServiceImplEntity);
    }

    /**
     * {@code DELETE  /field-test-service-impl-entities/:id} : delete the "id" fieldTestServiceImplEntity.
     *
     * @param id the id of the fieldTestServiceImplEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTestServiceImplEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTestServiceImplEntity : {}", id);
        fieldTestServiceImplEntityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
