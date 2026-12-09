package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.FieldTestEntity;
import com.mycompany.myapp.repository.FieldTestEntityRepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.FieldTestEntity}.
 */
@RestController
@RequestMapping("/api/field-test-entities")
@Transactional(rollbackFor = Exception.class)
public class FieldTestEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestEntityResource.class);

    private static final String ENTITY_NAME = "fieldTestEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final FieldTestEntityRepository fieldTestEntityRepository;

    public FieldTestEntityResource(FieldTestEntityRepository fieldTestEntityRepository) {
        this.fieldTestEntityRepository = fieldTestEntityRepository;
    }

    /**
     * {@code POST  /field-test-entities} : Create a new fieldTestEntity.
     *
     * @param fieldTestEntity the fieldTestEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTestEntity, or with status {@code 400 (Bad Request)} if the fieldTestEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTestEntity> createFieldTestEntity(@Valid @RequestBody FieldTestEntity fieldTestEntity)
        throws URISyntaxException {
        LOG.debug("REST request to save FieldTestEntity : {}", fieldTestEntity);
        if (fieldTestEntity.getId() != null) {
            throw new BadRequestAlertException("A new fieldTestEntity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fieldTestEntity = fieldTestEntityRepository.save(fieldTestEntity);
        return ResponseEntity.created(new URI("/api/field-test-entities/" + fieldTestEntity.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fieldTestEntity.getId().toString()))
            .body(fieldTestEntity);
    }

    /**
     * {@code PUT  /field-test-entities/:id} : Updates an existing fieldTestEntity.
     *
     * @param id the id of the fieldTestEntity to save.
     * @param fieldTestEntity the fieldTestEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTestEntity> updateFieldTestEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTestEntity fieldTestEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to update FieldTestEntity : {}, {}", id, fieldTestEntity);
        if (fieldTestEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTestEntity = fieldTestEntityRepository.save(fieldTestEntity);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestEntity.getId().toString()))
            .body(fieldTestEntity);
    }

    /**
     * {@code PATCH  /field-test-entities/:id} : Partial updates given fields of an existing fieldTestEntity, field will ignore if it is null
     *
     * @param id the id of the fieldTestEntity to save.
     * @param fieldTestEntity the fieldTestEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestEntity is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTestEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTestEntity> partialUpdateFieldTestEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTestEntity fieldTestEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FieldTestEntity : {}, {}", id, fieldTestEntity);
        if (fieldTestEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTestEntity> result = fieldTestEntityRepository
            .findById(fieldTestEntity.getId())
            .map(existingFieldTestEntity -> {
                updateIfPresent(existingFieldTestEntity::setStringTom, fieldTestEntity.getStringTom());
                updateIfPresent(existingFieldTestEntity::setStringRequiredTom, fieldTestEntity.getStringRequiredTom());
                updateIfPresent(existingFieldTestEntity::setStringMinlengthTom, fieldTestEntity.getStringMinlengthTom());
                updateIfPresent(existingFieldTestEntity::setStringMaxlengthTom, fieldTestEntity.getStringMaxlengthTom());
                updateIfPresent(existingFieldTestEntity::setStringPatternTom, fieldTestEntity.getStringPatternTom());
                updateIfPresent(existingFieldTestEntity::setNumberPatternTom, fieldTestEntity.getNumberPatternTom());
                updateIfPresent(existingFieldTestEntity::setNumberPatternRequiredTom, fieldTestEntity.getNumberPatternRequiredTom());
                updateIfPresent(existingFieldTestEntity::setIntegerTom, fieldTestEntity.getIntegerTom());
                updateIfPresent(existingFieldTestEntity::setIntegerRequiredTom, fieldTestEntity.getIntegerRequiredTom());
                updateIfPresent(existingFieldTestEntity::setIntegerMinTom, fieldTestEntity.getIntegerMinTom());
                updateIfPresent(existingFieldTestEntity::setIntegerMaxTom, fieldTestEntity.getIntegerMaxTom());
                updateIfPresent(existingFieldTestEntity::setLongTom, fieldTestEntity.getLongTom());
                updateIfPresent(existingFieldTestEntity::setLongRequiredTom, fieldTestEntity.getLongRequiredTom());
                updateIfPresent(existingFieldTestEntity::setLongMinTom, fieldTestEntity.getLongMinTom());
                updateIfPresent(existingFieldTestEntity::setLongMaxTom, fieldTestEntity.getLongMaxTom());
                updateIfPresent(existingFieldTestEntity::setFloatTom, fieldTestEntity.getFloatTom());
                updateIfPresent(existingFieldTestEntity::setFloatRequiredTom, fieldTestEntity.getFloatRequiredTom());
                updateIfPresent(existingFieldTestEntity::setFloatMinTom, fieldTestEntity.getFloatMinTom());
                updateIfPresent(existingFieldTestEntity::setFloatMaxTom, fieldTestEntity.getFloatMaxTom());
                updateIfPresent(existingFieldTestEntity::setDoubleRequiredTom, fieldTestEntity.getDoubleRequiredTom());
                updateIfPresent(existingFieldTestEntity::setDoubleMinTom, fieldTestEntity.getDoubleMinTom());
                updateIfPresent(existingFieldTestEntity::setDoubleMaxTom, fieldTestEntity.getDoubleMaxTom());
                updateIfPresent(existingFieldTestEntity::setBigDecimalRequiredTom, fieldTestEntity.getBigDecimalRequiredTom());
                updateIfPresent(existingFieldTestEntity::setBigDecimalMinTom, fieldTestEntity.getBigDecimalMinTom());
                updateIfPresent(existingFieldTestEntity::setBigDecimalMaxTom, fieldTestEntity.getBigDecimalMaxTom());
                updateIfPresent(existingFieldTestEntity::setLocalDateTom, fieldTestEntity.getLocalDateTom());
                updateIfPresent(existingFieldTestEntity::setLocalDateRequiredTom, fieldTestEntity.getLocalDateRequiredTom());
                updateIfPresent(existingFieldTestEntity::setInstantTom, fieldTestEntity.getInstantTom());
                updateIfPresent(existingFieldTestEntity::setInstantRequiredTom, fieldTestEntity.getInstantRequiredTom());
                updateIfPresent(existingFieldTestEntity::setZonedDateTimeTom, fieldTestEntity.getZonedDateTimeTom());
                updateIfPresent(existingFieldTestEntity::setZonedDateTimeRequiredTom, fieldTestEntity.getZonedDateTimeRequiredTom());
                updateIfPresent(existingFieldTestEntity::setLocalTimeTom, fieldTestEntity.getLocalTimeTom());
                updateIfPresent(existingFieldTestEntity::setLocalTimeRequiredTom, fieldTestEntity.getLocalTimeRequiredTom());
                updateIfPresent(existingFieldTestEntity::setDurationTom, fieldTestEntity.getDurationTom());
                updateIfPresent(existingFieldTestEntity::setDurationRequiredTom, fieldTestEntity.getDurationRequiredTom());
                updateIfPresent(existingFieldTestEntity::setBooleanTom, fieldTestEntity.getBooleanTom());
                updateIfPresent(existingFieldTestEntity::setBooleanRequiredTom, fieldTestEntity.getBooleanRequiredTom());
                updateIfPresent(existingFieldTestEntity::setEnumTom, fieldTestEntity.getEnumTom());
                updateIfPresent(existingFieldTestEntity::setEnumRequiredTom, fieldTestEntity.getEnumRequiredTom());
                updateIfPresent(existingFieldTestEntity::setUuidTom, fieldTestEntity.getUuidTom());
                updateIfPresent(existingFieldTestEntity::setUuidRequiredTom, fieldTestEntity.getUuidRequiredTom());
                updateIfPresent(existingFieldTestEntity::setByteImageTom, fieldTestEntity.getByteImageTom());
                updateIfPresent(existingFieldTestEntity::setByteImageTomContentType, fieldTestEntity.getByteImageTomContentType());
                updateIfPresent(existingFieldTestEntity::setByteImageRequiredTom, fieldTestEntity.getByteImageRequiredTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteImageRequiredTomContentType,
                    fieldTestEntity.getByteImageRequiredTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteImageMinbytesTom, fieldTestEntity.getByteImageMinbytesTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteImageMinbytesTomContentType,
                    fieldTestEntity.getByteImageMinbytesTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteImageMaxbytesTom, fieldTestEntity.getByteImageMaxbytesTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteImageMaxbytesTomContentType,
                    fieldTestEntity.getByteImageMaxbytesTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteAnyTom, fieldTestEntity.getByteAnyTom());
                updateIfPresent(existingFieldTestEntity::setByteAnyTomContentType, fieldTestEntity.getByteAnyTomContentType());
                updateIfPresent(existingFieldTestEntity::setByteAnyRequiredTom, fieldTestEntity.getByteAnyRequiredTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteAnyRequiredTomContentType,
                    fieldTestEntity.getByteAnyRequiredTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteAnyMinbytesTom, fieldTestEntity.getByteAnyMinbytesTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteAnyMinbytesTomContentType,
                    fieldTestEntity.getByteAnyMinbytesTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteAnyMaxbytesTom, fieldTestEntity.getByteAnyMaxbytesTom());
                updateIfPresent(
                    existingFieldTestEntity::setByteAnyMaxbytesTomContentType,
                    fieldTestEntity.getByteAnyMaxbytesTomContentType()
                );
                updateIfPresent(existingFieldTestEntity::setByteTextTom, fieldTestEntity.getByteTextTom());
                updateIfPresent(existingFieldTestEntity::setByteTextRequiredTom, fieldTestEntity.getByteTextRequiredTom());

                return existingFieldTestEntity;
            })
            .map(fieldTestEntityRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestEntity.getId().toString())
        );
    }

    /**
     * {@code GET  /field-test-entities} : get all the Field Test Entities.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Field Test Entities in body.
     */
    @GetMapping("")
    public List<FieldTestEntity> getAllFieldTestEntities() {
        LOG.debug("REST request to get all FieldTestEntities");
        return fieldTestEntityRepository.findAll();
    }

    /**
     * {@code GET  /field-test-entities/:id} : get the "id" fieldTestEntity.
     *
     * @param id the id of the fieldTestEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTestEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTestEntity> getFieldTestEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FieldTestEntity : {}", id);
        Optional<FieldTestEntity> fieldTestEntity = fieldTestEntityRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(fieldTestEntity);
    }

    /**
     * {@code DELETE  /field-test-entities/:id} : delete the "id" fieldTestEntity.
     *
     * @param id the id of the fieldTestEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTestEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTestEntity : {}", id);
        fieldTestEntityRepository.deleteById(id);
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
