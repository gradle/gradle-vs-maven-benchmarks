package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity;
import com.mycompany.myapp.repository.FieldTestServiceClassAndJpaFilteringEntityRepository;
import com.mycompany.myapp.service.FieldTestServiceClassAndJpaFilteringEntityQueryService;
import com.mycompany.myapp.service.FieldTestServiceClassAndJpaFilteringEntityService;
import com.mycompany.myapp.service.criteria.FieldTestServiceClassAndJpaFilteringEntityCriteria;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity}.
 */
@RestController
@RequestMapping("/api/field-test-service-class-and-jpa-filtering-entities")
public class FieldTestServiceClassAndJpaFilteringEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestServiceClassAndJpaFilteringEntityResource.class);

    private static final String ENTITY_NAME = "fieldTestServiceClassAndJpaFilteringEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final FieldTestServiceClassAndJpaFilteringEntityService fieldTestServiceClassAndJpaFilteringEntityService;

    private final FieldTestServiceClassAndJpaFilteringEntityRepository fieldTestServiceClassAndJpaFilteringEntityRepository;

    private final FieldTestServiceClassAndJpaFilteringEntityQueryService fieldTestServiceClassAndJpaFilteringEntityQueryService;

    public FieldTestServiceClassAndJpaFilteringEntityResource(
        FieldTestServiceClassAndJpaFilteringEntityService fieldTestServiceClassAndJpaFilteringEntityService,
        FieldTestServiceClassAndJpaFilteringEntityRepository fieldTestServiceClassAndJpaFilteringEntityRepository,
        FieldTestServiceClassAndJpaFilteringEntityQueryService fieldTestServiceClassAndJpaFilteringEntityQueryService
    ) {
        this.fieldTestServiceClassAndJpaFilteringEntityService = fieldTestServiceClassAndJpaFilteringEntityService;
        this.fieldTestServiceClassAndJpaFilteringEntityRepository = fieldTestServiceClassAndJpaFilteringEntityRepository;
        this.fieldTestServiceClassAndJpaFilteringEntityQueryService = fieldTestServiceClassAndJpaFilteringEntityQueryService;
    }

    /**
     * {@code POST  /field-test-service-class-and-jpa-filtering-entities} : Create a new fieldTestServiceClassAndJpaFilteringEntity.
     *
     * @param fieldTestServiceClassAndJpaFilteringEntity the fieldTestServiceClassAndJpaFilteringEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTestServiceClassAndJpaFilteringEntity, or with status {@code 400 (Bad Request)} if the fieldTestServiceClassAndJpaFilteringEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTestServiceClassAndJpaFilteringEntity> createFieldTestServiceClassAndJpaFilteringEntity(
        @Valid @RequestBody FieldTestServiceClassAndJpaFilteringEntity fieldTestServiceClassAndJpaFilteringEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to save FieldTestServiceClassAndJpaFilteringEntity : {}", fieldTestServiceClassAndJpaFilteringEntity);
        if (fieldTestServiceClassAndJpaFilteringEntity.getId() != null) {
            throw new BadRequestAlertException(
                "A new fieldTestServiceClassAndJpaFilteringEntity cannot already have an ID",
                ENTITY_NAME,
                "idexists"
            );
        }
        fieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityService.save(
            fieldTestServiceClassAndJpaFilteringEntity
        );
        return ResponseEntity.created(
            new URI("/api/field-test-service-class-and-jpa-filtering-entities/" + fieldTestServiceClassAndJpaFilteringEntity.getId())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    fieldTestServiceClassAndJpaFilteringEntity.getId().toString()
                )
            )
            .body(fieldTestServiceClassAndJpaFilteringEntity);
    }

    /**
     * {@code PUT  /field-test-service-class-and-jpa-filtering-entities/:id} : Updates an existing fieldTestServiceClassAndJpaFilteringEntity.
     *
     * @param id the id of the fieldTestServiceClassAndJpaFilteringEntity to save.
     * @param fieldTestServiceClassAndJpaFilteringEntity the fieldTestServiceClassAndJpaFilteringEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestServiceClassAndJpaFilteringEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestServiceClassAndJpaFilteringEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestServiceClassAndJpaFilteringEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTestServiceClassAndJpaFilteringEntity> updateFieldTestServiceClassAndJpaFilteringEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTestServiceClassAndJpaFilteringEntity fieldTestServiceClassAndJpaFilteringEntity
    ) throws URISyntaxException {
        LOG.debug(
            "REST request to update FieldTestServiceClassAndJpaFilteringEntity : {}, {}",
            id,
            fieldTestServiceClassAndJpaFilteringEntity
        );
        if (fieldTestServiceClassAndJpaFilteringEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestServiceClassAndJpaFilteringEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestServiceClassAndJpaFilteringEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTestServiceClassAndJpaFilteringEntity = fieldTestServiceClassAndJpaFilteringEntityService.update(
            fieldTestServiceClassAndJpaFilteringEntity
        );
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    fieldTestServiceClassAndJpaFilteringEntity.getId().toString()
                )
            )
            .body(fieldTestServiceClassAndJpaFilteringEntity);
    }

    /**
     * {@code PATCH  /field-test-service-class-and-jpa-filtering-entities/:id} : Partial updates given fields of an existing fieldTestServiceClassAndJpaFilteringEntity, field will ignore if it is null
     *
     * @param id the id of the fieldTestServiceClassAndJpaFilteringEntity to save.
     * @param fieldTestServiceClassAndJpaFilteringEntity the fieldTestServiceClassAndJpaFilteringEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestServiceClassAndJpaFilteringEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestServiceClassAndJpaFilteringEntity is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTestServiceClassAndJpaFilteringEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestServiceClassAndJpaFilteringEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTestServiceClassAndJpaFilteringEntity> partialUpdateFieldTestServiceClassAndJpaFilteringEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTestServiceClassAndJpaFilteringEntity fieldTestServiceClassAndJpaFilteringEntity
    ) throws URISyntaxException {
        LOG.debug(
            "REST request to partially update FieldTestServiceClassAndJpaFilteringEntity : {}, {}",
            id,
            fieldTestServiceClassAndJpaFilteringEntity
        );
        if (fieldTestServiceClassAndJpaFilteringEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestServiceClassAndJpaFilteringEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestServiceClassAndJpaFilteringEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTestServiceClassAndJpaFilteringEntity> result = fieldTestServiceClassAndJpaFilteringEntityService.partialUpdate(
            fieldTestServiceClassAndJpaFilteringEntity
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                fieldTestServiceClassAndJpaFilteringEntity.getId().toString()
            )
        );
    }

    /**
     * {@code GET  /field-test-service-class-and-jpa-filtering-entities} : get all the Field Test Service Class And Jpa Filtering Entities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Field Test Service Class And Jpa Filtering Entities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FieldTestServiceClassAndJpaFilteringEntity>> getAllFieldTestServiceClassAndJpaFilteringEntities(
        FieldTestServiceClassAndJpaFilteringEntityCriteria criteria
    ) {
        LOG.debug("REST request to get FieldTestServiceClassAndJpaFilteringEntities by criteria: {}", criteria);

        List<FieldTestServiceClassAndJpaFilteringEntity> entityList = fieldTestServiceClassAndJpaFilteringEntityQueryService.findByCriteria(
            criteria
        );
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /field-test-service-class-and-jpa-filtering-entities/count} : count all the fieldTestServiceClassAndJpaFilteringEntities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFieldTestServiceClassAndJpaFilteringEntities(
        FieldTestServiceClassAndJpaFilteringEntityCriteria criteria
    ) {
        LOG.debug("REST request to count FieldTestServiceClassAndJpaFilteringEntities by criteria: {}", criteria);
        return ResponseEntity.ok().body(fieldTestServiceClassAndJpaFilteringEntityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /field-test-service-class-and-jpa-filtering-entities/:id} : get the "id" fieldTestServiceClassAndJpaFilteringEntity.
     *
     * @param id the id of the fieldTestServiceClassAndJpaFilteringEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTestServiceClassAndJpaFilteringEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTestServiceClassAndJpaFilteringEntity> getFieldTestServiceClassAndJpaFilteringEntity(
        @PathVariable("id") Long id
    ) {
        LOG.debug("REST request to get FieldTestServiceClassAndJpaFilteringEntity : {}", id);
        Optional<FieldTestServiceClassAndJpaFilteringEntity> fieldTestServiceClassAndJpaFilteringEntity =
            fieldTestServiceClassAndJpaFilteringEntityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fieldTestServiceClassAndJpaFilteringEntity);
    }

    /**
     * {@code DELETE  /field-test-service-class-and-jpa-filtering-entities/:id} : delete the "id" fieldTestServiceClassAndJpaFilteringEntity.
     *
     * @param id the id of the fieldTestServiceClassAndJpaFilteringEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTestServiceClassAndJpaFilteringEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTestServiceClassAndJpaFilteringEntity : {}", id);
        fieldTestServiceClassAndJpaFilteringEntityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
