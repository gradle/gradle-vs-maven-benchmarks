package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.FieldTestInfiniteScrollEntity;
import com.mycompany.myapp.repository.FieldTestInfiniteScrollEntityRepository;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.FieldTestInfiniteScrollEntity}.
 */
@RestController
@RequestMapping("/api/field-test-infinite-scroll-entities")
@Transactional(rollbackFor = Exception.class)
public class FieldTestInfiniteScrollEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(FieldTestInfiniteScrollEntityResource.class);

    private static final String ENTITY_NAME = "fieldTestInfiniteScrollEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final FieldTestInfiniteScrollEntityRepository fieldTestInfiniteScrollEntityRepository;

    public FieldTestInfiniteScrollEntityResource(FieldTestInfiniteScrollEntityRepository fieldTestInfiniteScrollEntityRepository) {
        this.fieldTestInfiniteScrollEntityRepository = fieldTestInfiniteScrollEntityRepository;
    }

    /**
     * {@code POST  /field-test-infinite-scroll-entities} : Create a new fieldTestInfiniteScrollEntity.
     *
     * @param fieldTestInfiniteScrollEntity the fieldTestInfiniteScrollEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fieldTestInfiniteScrollEntity, or with status {@code 400 (Bad Request)} if the fieldTestInfiniteScrollEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FieldTestInfiniteScrollEntity> createFieldTestInfiniteScrollEntity(
        @Valid @RequestBody FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to save FieldTestInfiniteScrollEntity : {}", fieldTestInfiniteScrollEntity);
        if (fieldTestInfiniteScrollEntity.getId() != null) {
            throw new BadRequestAlertException("A new fieldTestInfiniteScrollEntity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.save(fieldTestInfiniteScrollEntity);
        return ResponseEntity.created(new URI("/api/field-test-infinite-scroll-entities/" + fieldTestInfiniteScrollEntity.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fieldTestInfiniteScrollEntity.getId().toString())
            )
            .body(fieldTestInfiniteScrollEntity);
    }

    /**
     * {@code PUT  /field-test-infinite-scroll-entities/:id} : Updates an existing fieldTestInfiniteScrollEntity.
     *
     * @param id the id of the fieldTestInfiniteScrollEntity to save.
     * @param fieldTestInfiniteScrollEntity the fieldTestInfiniteScrollEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestInfiniteScrollEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestInfiniteScrollEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestInfiniteScrollEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldTestInfiniteScrollEntity> updateFieldTestInfiniteScrollEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to update FieldTestInfiniteScrollEntity : {}, {}", id, fieldTestInfiniteScrollEntity);
        if (fieldTestInfiniteScrollEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestInfiniteScrollEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestInfiniteScrollEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.save(fieldTestInfiniteScrollEntity);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestInfiniteScrollEntity.getId().toString())
            )
            .body(fieldTestInfiniteScrollEntity);
    }

    /**
     * {@code PATCH  /field-test-infinite-scroll-entities/:id} : Partial updates given fields of an existing fieldTestInfiniteScrollEntity, field will ignore if it is null
     *
     * @param id the id of the fieldTestInfiniteScrollEntity to save.
     * @param fieldTestInfiniteScrollEntity the fieldTestInfiniteScrollEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fieldTestInfiniteScrollEntity,
     * or with status {@code 400 (Bad Request)} if the fieldTestInfiniteScrollEntity is not valid,
     * or with status {@code 404 (Not Found)} if the fieldTestInfiniteScrollEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the fieldTestInfiniteScrollEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FieldTestInfiniteScrollEntity> partialUpdateFieldTestInfiniteScrollEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FieldTestInfiniteScrollEntity fieldTestInfiniteScrollEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FieldTestInfiniteScrollEntity : {}, {}", id, fieldTestInfiniteScrollEntity);
        if (fieldTestInfiniteScrollEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fieldTestInfiniteScrollEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fieldTestInfiniteScrollEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FieldTestInfiniteScrollEntity> result = fieldTestInfiniteScrollEntityRepository
            .findById(fieldTestInfiniteScrollEntity.getId())
            .map(existingFieldTestInfiniteScrollEntity -> {
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setStringHugo, fieldTestInfiniteScrollEntity.getStringHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setStringRequiredHugo,
                    fieldTestInfiniteScrollEntity.getStringRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setStringMinlengthHugo,
                    fieldTestInfiniteScrollEntity.getStringMinlengthHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setStringMaxlengthHugo,
                    fieldTestInfiniteScrollEntity.getStringMaxlengthHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setStringPatternHugo,
                    fieldTestInfiniteScrollEntity.getStringPatternHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setIntegerHugo, fieldTestInfiniteScrollEntity.getIntegerHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setIntegerRequiredHugo,
                    fieldTestInfiniteScrollEntity.getIntegerRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setIntegerMinHugo,
                    fieldTestInfiniteScrollEntity.getIntegerMinHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setIntegerMaxHugo,
                    fieldTestInfiniteScrollEntity.getIntegerMaxHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setLongHugo, fieldTestInfiniteScrollEntity.getLongHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setLongRequiredHugo,
                    fieldTestInfiniteScrollEntity.getLongRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setLongMinHugo, fieldTestInfiniteScrollEntity.getLongMinHugo());
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setLongMaxHugo, fieldTestInfiniteScrollEntity.getLongMaxHugo());
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setFloatHugo, fieldTestInfiniteScrollEntity.getFloatHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setFloatRequiredHugo,
                    fieldTestInfiniteScrollEntity.getFloatRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setFloatMinHugo, fieldTestInfiniteScrollEntity.getFloatMinHugo());
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setFloatMaxHugo, fieldTestInfiniteScrollEntity.getFloatMaxHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setDoubleRequiredHugo,
                    fieldTestInfiniteScrollEntity.getDoubleRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setDoubleMinHugo, fieldTestInfiniteScrollEntity.getDoubleMinHugo());
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setDoubleMaxHugo, fieldTestInfiniteScrollEntity.getDoubleMaxHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setBigDecimalRequiredHugo,
                    fieldTestInfiniteScrollEntity.getBigDecimalRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setBigDecimalMinHugo,
                    fieldTestInfiniteScrollEntity.getBigDecimalMinHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setBigDecimalMaxHugo,
                    fieldTestInfiniteScrollEntity.getBigDecimalMaxHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setLocalDateHugo, fieldTestInfiniteScrollEntity.getLocalDateHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setLocalDateRequiredHugo,
                    fieldTestInfiniteScrollEntity.getLocalDateRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setInstantHugo, fieldTestInfiniteScrollEntity.getInstantHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setInstanteRequiredHugo,
                    fieldTestInfiniteScrollEntity.getInstanteRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setZonedDateTimeHugo,
                    fieldTestInfiniteScrollEntity.getZonedDateTimeHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setZonedDateTimeRequiredHugo,
                    fieldTestInfiniteScrollEntity.getZonedDateTimeRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setLocalTimeHugo, fieldTestInfiniteScrollEntity.getLocalTimeHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setLocalTimeRequiredHugo,
                    fieldTestInfiniteScrollEntity.getLocalTimeRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setDurationHugo, fieldTestInfiniteScrollEntity.getDurationHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setDurationRequiredHugo,
                    fieldTestInfiniteScrollEntity.getDurationRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setBooleanHugo, fieldTestInfiniteScrollEntity.getBooleanHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setBooleanRequiredHugo,
                    fieldTestInfiniteScrollEntity.getBooleanRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setEnumHugo, fieldTestInfiniteScrollEntity.getEnumHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setEnumRequiredHugo,
                    fieldTestInfiniteScrollEntity.getEnumRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setUuidHugo, fieldTestInfiniteScrollEntity.getUuidHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setUuidRequiredHugo,
                    fieldTestInfiniteScrollEntity.getUuidRequiredHugo()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setByteImageHugo, fieldTestInfiniteScrollEntity.getByteImageHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteImageHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageRequiredHugo,
                    fieldTestInfiniteScrollEntity.getByteImageRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageRequiredHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteImageRequiredHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageMinbytesHugo,
                    fieldTestInfiniteScrollEntity.getByteImageMinbytesHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageMinbytesHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteImageMinbytesHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageMaxbytesHugo,
                    fieldTestInfiniteScrollEntity.getByteImageMaxbytesHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteImageMaxbytesHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteImageMaxbytesHugoContentType()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setByteAnyHugo, fieldTestInfiniteScrollEntity.getByteAnyHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteAnyHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyRequiredHugo,
                    fieldTestInfiniteScrollEntity.getByteAnyRequiredHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyRequiredHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteAnyRequiredHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyMinbytesHugo,
                    fieldTestInfiniteScrollEntity.getByteAnyMinbytesHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyMinbytesHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteAnyMinbytesHugoContentType()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyMaxbytesHugo,
                    fieldTestInfiniteScrollEntity.getByteAnyMaxbytesHugo()
                );
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteAnyMaxbytesHugoContentType,
                    fieldTestInfiniteScrollEntity.getByteAnyMaxbytesHugoContentType()
                );
                updateIfPresent(existingFieldTestInfiniteScrollEntity::setByteTextHugo, fieldTestInfiniteScrollEntity.getByteTextHugo());
                updateIfPresent(
                    existingFieldTestInfiniteScrollEntity::setByteTextRequiredHugo,
                    fieldTestInfiniteScrollEntity.getByteTextRequiredHugo()
                );

                return existingFieldTestInfiniteScrollEntity;
            })
            .map(fieldTestInfiniteScrollEntityRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fieldTestInfiniteScrollEntity.getId().toString())
        );
    }

    /**
     * {@code GET  /field-test-infinite-scroll-entities} : get all the Field Test Infinite Scroll Entities.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Field Test Infinite Scroll Entities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FieldTestInfiniteScrollEntity>> getAllFieldTestInfiniteScrollEntities(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of FieldTestInfiniteScrollEntities");
        Page<FieldTestInfiniteScrollEntity> page = fieldTestInfiniteScrollEntityRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /field-test-infinite-scroll-entities/:id} : get the "id" fieldTestInfiniteScrollEntity.
     *
     * @param id the id of the fieldTestInfiniteScrollEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fieldTestInfiniteScrollEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldTestInfiniteScrollEntity> getFieldTestInfiniteScrollEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FieldTestInfiniteScrollEntity : {}", id);
        Optional<FieldTestInfiniteScrollEntity> fieldTestInfiniteScrollEntity = fieldTestInfiniteScrollEntityRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(fieldTestInfiniteScrollEntity);
    }

    /**
     * {@code DELETE  /field-test-infinite-scroll-entities/:id} : delete the "id" fieldTestInfiniteScrollEntity.
     *
     * @param id the id of the fieldTestInfiniteScrollEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFieldTestInfiniteScrollEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FieldTestInfiniteScrollEntity : {}", id);
        fieldTestInfiniteScrollEntityRepository.deleteById(id);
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
