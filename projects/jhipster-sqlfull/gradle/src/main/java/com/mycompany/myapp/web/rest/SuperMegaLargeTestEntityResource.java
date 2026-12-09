package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
import com.mycompany.myapp.repository.SuperMegaLargeTestEntityRepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.SuperMegaLargeTestEntity}.
 */
@RestController
@RequestMapping("/api/super-mega-large-test-entities")
@Transactional(rollbackFor = Exception.class)
public class SuperMegaLargeTestEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(SuperMegaLargeTestEntityResource.class);

    private static final String ENTITY_NAME = "superMegaLargeTestEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final SuperMegaLargeTestEntityRepository superMegaLargeTestEntityRepository;

    public SuperMegaLargeTestEntityResource(SuperMegaLargeTestEntityRepository superMegaLargeTestEntityRepository) {
        this.superMegaLargeTestEntityRepository = superMegaLargeTestEntityRepository;
    }

    /**
     * {@code POST  /super-mega-large-test-entities} : Create a new superMegaLargeTestEntity.
     *
     * @param superMegaLargeTestEntity the superMegaLargeTestEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new superMegaLargeTestEntity, or with status {@code 400 (Bad Request)} if the superMegaLargeTestEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SuperMegaLargeTestEntity> createSuperMegaLargeTestEntity(
        @Valid @RequestBody SuperMegaLargeTestEntity superMegaLargeTestEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to save SuperMegaLargeTestEntity : {}", superMegaLargeTestEntity);
        if (superMegaLargeTestEntity.getId() != null) {
            throw new BadRequestAlertException("A new superMegaLargeTestEntity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        superMegaLargeTestEntity = superMegaLargeTestEntityRepository.save(superMegaLargeTestEntity);
        return ResponseEntity.created(new URI("/api/super-mega-large-test-entities/" + superMegaLargeTestEntity.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, superMegaLargeTestEntity.getId().toString()))
            .body(superMegaLargeTestEntity);
    }

    /**
     * {@code PUT  /super-mega-large-test-entities/:id} : Updates an existing superMegaLargeTestEntity.
     *
     * @param id the id of the superMegaLargeTestEntity to save.
     * @param superMegaLargeTestEntity the superMegaLargeTestEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated superMegaLargeTestEntity,
     * or with status {@code 400 (Bad Request)} if the superMegaLargeTestEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the superMegaLargeTestEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SuperMegaLargeTestEntity> updateSuperMegaLargeTestEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SuperMegaLargeTestEntity superMegaLargeTestEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to update SuperMegaLargeTestEntity : {}, {}", id, superMegaLargeTestEntity);
        if (superMegaLargeTestEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, superMegaLargeTestEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!superMegaLargeTestEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        superMegaLargeTestEntity = superMegaLargeTestEntityRepository.save(superMegaLargeTestEntity);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, superMegaLargeTestEntity.getId().toString()))
            .body(superMegaLargeTestEntity);
    }

    /**
     * {@code PATCH  /super-mega-large-test-entities/:id} : Partial updates given fields of an existing superMegaLargeTestEntity, field will ignore if it is null
     *
     * @param id the id of the superMegaLargeTestEntity to save.
     * @param superMegaLargeTestEntity the superMegaLargeTestEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated superMegaLargeTestEntity,
     * or with status {@code 400 (Bad Request)} if the superMegaLargeTestEntity is not valid,
     * or with status {@code 404 (Not Found)} if the superMegaLargeTestEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the superMegaLargeTestEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SuperMegaLargeTestEntity> partialUpdateSuperMegaLargeTestEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SuperMegaLargeTestEntity superMegaLargeTestEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SuperMegaLargeTestEntity : {}, {}", id, superMegaLargeTestEntity);
        if (superMegaLargeTestEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, superMegaLargeTestEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!superMegaLargeTestEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SuperMegaLargeTestEntity> result = superMegaLargeTestEntityRepository
            .findById(superMegaLargeTestEntity.getId())
            .map(superMegaLargeTestEntityRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, superMegaLargeTestEntity.getId().toString())
        );
    }

    /**
     * {@code GET  /super-mega-large-test-entities} : get all the Super Mega Large Test Entities.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Super Mega Large Test Entities in body.
     */
    @GetMapping("")
    public List<SuperMegaLargeTestEntity> getAllSuperMegaLargeTestEntities(
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("supermegalargetestonetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all SuperMegaLargeTestEntitys where superMegaLargeTestOneToOne is null");
            return StreamSupport.stream(superMegaLargeTestEntityRepository.findAll().spliterator(), false)
                .filter(superMegaLargeTestEntity -> superMegaLargeTestEntity.getSuperMegaLargeTestOneToOne() == null)
                .toList();
        }
        LOG.debug("REST request to get all SuperMegaLargeTestEntities");
        if (eagerload) {
            return superMegaLargeTestEntityRepository.findAllWithEagerRelationships();
        } else {
            return superMegaLargeTestEntityRepository.findAll();
        }
    }

    /**
     * {@code GET  /super-mega-large-test-entities/:id} : get the "id" superMegaLargeTestEntity.
     *
     * @param id the id of the superMegaLargeTestEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the superMegaLargeTestEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SuperMegaLargeTestEntity> getSuperMegaLargeTestEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SuperMegaLargeTestEntity : {}", id);
        Optional<SuperMegaLargeTestEntity> superMegaLargeTestEntity = superMegaLargeTestEntityRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(superMegaLargeTestEntity);
    }

    /**
     * {@code DELETE  /super-mega-large-test-entities/:id} : delete the "id" superMegaLargeTestEntity.
     *
     * @param id the id of the superMegaLargeTestEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSuperMegaLargeTestEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SuperMegaLargeTestEntity : {}", id);
        superMegaLargeTestEntityRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
