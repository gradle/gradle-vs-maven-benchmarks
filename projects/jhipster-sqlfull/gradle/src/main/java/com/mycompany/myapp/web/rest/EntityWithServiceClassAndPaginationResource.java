package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.EntityWithServiceClassAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceClassAndPaginationRepository;
import com.mycompany.myapp.service.EntityWithServiceClassAndPaginationService;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.EntityWithServiceClassAndPagination}.
 */
@RestController
@RequestMapping("/api/entity-with-service-class-and-paginations")
public class EntityWithServiceClassAndPaginationResource {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceClassAndPaginationResource.class);

    private static final String ENTITY_NAME = "entityWithServiceClassAndPagination";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final EntityWithServiceClassAndPaginationService entityWithServiceClassAndPaginationService;

    private final EntityWithServiceClassAndPaginationRepository entityWithServiceClassAndPaginationRepository;

    public EntityWithServiceClassAndPaginationResource(
        EntityWithServiceClassAndPaginationService entityWithServiceClassAndPaginationService,
        EntityWithServiceClassAndPaginationRepository entityWithServiceClassAndPaginationRepository
    ) {
        this.entityWithServiceClassAndPaginationService = entityWithServiceClassAndPaginationService;
        this.entityWithServiceClassAndPaginationRepository = entityWithServiceClassAndPaginationRepository;
    }

    /**
     * {@code POST  /entity-with-service-class-and-paginations} : Create a new entityWithServiceClassAndPagination.
     *
     * @param entityWithServiceClassAndPagination the entityWithServiceClassAndPagination to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new entityWithServiceClassAndPagination, or with status {@code 400 (Bad Request)} if the entityWithServiceClassAndPagination already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EntityWithServiceClassAndPagination> createEntityWithServiceClassAndPagination(
        @RequestBody EntityWithServiceClassAndPagination entityWithServiceClassAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to save EntityWithServiceClassAndPagination : {}", entityWithServiceClassAndPagination);
        if (entityWithServiceClassAndPagination.getId() != null) {
            throw new BadRequestAlertException(
                "A new entityWithServiceClassAndPagination cannot already have an ID",
                ENTITY_NAME,
                "idexists"
            );
        }
        entityWithServiceClassAndPagination = entityWithServiceClassAndPaginationService.save(entityWithServiceClassAndPagination);
        return ResponseEntity.created(
            new URI("/api/entity-with-service-class-and-paginations/" + entityWithServiceClassAndPagination.getId())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceClassAndPagination.getId().toString()
                )
            )
            .body(entityWithServiceClassAndPagination);
    }

    /**
     * {@code PUT  /entity-with-service-class-and-paginations/:id} : Updates an existing entityWithServiceClassAndPagination.
     *
     * @param id the id of the entityWithServiceClassAndPagination to save.
     * @param entityWithServiceClassAndPagination the entityWithServiceClassAndPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceClassAndPagination,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceClassAndPagination is not valid,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceClassAndPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EntityWithServiceClassAndPagination> updateEntityWithServiceClassAndPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceClassAndPagination entityWithServiceClassAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to update EntityWithServiceClassAndPagination : {}, {}", id, entityWithServiceClassAndPagination);
        if (entityWithServiceClassAndPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceClassAndPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceClassAndPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        entityWithServiceClassAndPagination = entityWithServiceClassAndPaginationService.update(entityWithServiceClassAndPagination);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceClassAndPagination.getId().toString()
                )
            )
            .body(entityWithServiceClassAndPagination);
    }

    /**
     * {@code PATCH  /entity-with-service-class-and-paginations/:id} : Partial updates given fields of an existing entityWithServiceClassAndPagination, field will ignore if it is null
     *
     * @param id the id of the entityWithServiceClassAndPagination to save.
     * @param entityWithServiceClassAndPagination the entityWithServiceClassAndPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceClassAndPagination,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceClassAndPagination is not valid,
     * or with status {@code 404 (Not Found)} if the entityWithServiceClassAndPagination is not found,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceClassAndPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EntityWithServiceClassAndPagination> partialUpdateEntityWithServiceClassAndPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceClassAndPagination entityWithServiceClassAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EntityWithServiceClassAndPagination : {}, {}", id, entityWithServiceClassAndPagination);
        if (entityWithServiceClassAndPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceClassAndPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceClassAndPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EntityWithServiceClassAndPagination> result = entityWithServiceClassAndPaginationService.partialUpdate(
            entityWithServiceClassAndPagination
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithServiceClassAndPagination.getId().toString())
        );
    }

    /**
     * {@code GET  /entity-with-service-class-and-paginations} : get all the Entity With Service Class And Paginations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Entity With Service Class And Paginations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EntityWithServiceClassAndPagination>> getAllEntityWithServiceClassAndPaginations(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of EntityWithServiceClassAndPaginations");
        Page<EntityWithServiceClassAndPagination> page = entityWithServiceClassAndPaginationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /entity-with-service-class-and-paginations/:id} : get the "id" entityWithServiceClassAndPagination.
     *
     * @param id the id of the entityWithServiceClassAndPagination to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the entityWithServiceClassAndPagination, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntityWithServiceClassAndPagination> getEntityWithServiceClassAndPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EntityWithServiceClassAndPagination : {}", id);
        Optional<EntityWithServiceClassAndPagination> entityWithServiceClassAndPagination =
            entityWithServiceClassAndPaginationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(entityWithServiceClassAndPagination);
    }

    /**
     * {@code DELETE  /entity-with-service-class-and-paginations/:id} : delete the "id" entityWithServiceClassAndPagination.
     *
     * @param id the id of the entityWithServiceClassAndPagination to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntityWithServiceClassAndPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EntityWithServiceClassAndPagination : {}", id);
        entityWithServiceClassAndPaginationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
