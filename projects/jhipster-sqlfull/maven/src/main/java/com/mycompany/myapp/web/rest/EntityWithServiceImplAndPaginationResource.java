package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.EntityWithServiceImplAndPagination;
import com.mycompany.myapp.repository.EntityWithServiceImplAndPaginationRepository;
import com.mycompany.myapp.service.EntityWithServiceImplAndPaginationService;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplAndPagination}.
 */
@RestController
@RequestMapping("/api/entity-with-service-impl-and-paginations")
public class EntityWithServiceImplAndPaginationResource {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplAndPaginationResource.class);

    private static final String ENTITY_NAME = "entityWithServiceImplAndPagination";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final EntityWithServiceImplAndPaginationService entityWithServiceImplAndPaginationService;

    private final EntityWithServiceImplAndPaginationRepository entityWithServiceImplAndPaginationRepository;

    public EntityWithServiceImplAndPaginationResource(
        EntityWithServiceImplAndPaginationService entityWithServiceImplAndPaginationService,
        EntityWithServiceImplAndPaginationRepository entityWithServiceImplAndPaginationRepository
    ) {
        this.entityWithServiceImplAndPaginationService = entityWithServiceImplAndPaginationService;
        this.entityWithServiceImplAndPaginationRepository = entityWithServiceImplAndPaginationRepository;
    }

    /**
     * {@code POST  /entity-with-service-impl-and-paginations} : Create a new entityWithServiceImplAndPagination.
     *
     * @param entityWithServiceImplAndPagination the entityWithServiceImplAndPagination to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new entityWithServiceImplAndPagination, or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndPagination already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EntityWithServiceImplAndPagination> createEntityWithServiceImplAndPagination(
        @RequestBody EntityWithServiceImplAndPagination entityWithServiceImplAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to save EntityWithServiceImplAndPagination : {}", entityWithServiceImplAndPagination);
        if (entityWithServiceImplAndPagination.getId() != null) {
            throw new BadRequestAlertException(
                "A new entityWithServiceImplAndPagination cannot already have an ID",
                ENTITY_NAME,
                "idexists"
            );
        }
        entityWithServiceImplAndPagination = entityWithServiceImplAndPaginationService.save(entityWithServiceImplAndPagination);
        return ResponseEntity.created(
            new URI("/api/entity-with-service-impl-and-paginations/" + entityWithServiceImplAndPagination.getId())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceImplAndPagination.getId().toString()
                )
            )
            .body(entityWithServiceImplAndPagination);
    }

    /**
     * {@code PUT  /entity-with-service-impl-and-paginations/:id} : Updates an existing entityWithServiceImplAndPagination.
     *
     * @param id the id of the entityWithServiceImplAndPagination to save.
     * @param entityWithServiceImplAndPagination the entityWithServiceImplAndPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplAndPagination,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndPagination is not valid,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplAndPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplAndPagination> updateEntityWithServiceImplAndPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplAndPagination entityWithServiceImplAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to update EntityWithServiceImplAndPagination : {}, {}", id, entityWithServiceImplAndPagination);
        if (entityWithServiceImplAndPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplAndPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplAndPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        entityWithServiceImplAndPagination = entityWithServiceImplAndPaginationService.update(entityWithServiceImplAndPagination);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceImplAndPagination.getId().toString()
                )
            )
            .body(entityWithServiceImplAndPagination);
    }

    /**
     * {@code PATCH  /entity-with-service-impl-and-paginations/:id} : Partial updates given fields of an existing entityWithServiceImplAndPagination, field will ignore if it is null
     *
     * @param id the id of the entityWithServiceImplAndPagination to save.
     * @param entityWithServiceImplAndPagination the entityWithServiceImplAndPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplAndPagination,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndPagination is not valid,
     * or with status {@code 404 (Not Found)} if the entityWithServiceImplAndPagination is not found,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplAndPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EntityWithServiceImplAndPagination> partialUpdateEntityWithServiceImplAndPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplAndPagination entityWithServiceImplAndPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EntityWithServiceImplAndPagination : {}, {}", id, entityWithServiceImplAndPagination);
        if (entityWithServiceImplAndPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplAndPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplAndPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EntityWithServiceImplAndPagination> result = entityWithServiceImplAndPaginationService.partialUpdate(
            entityWithServiceImplAndPagination
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithServiceImplAndPagination.getId().toString())
        );
    }

    /**
     * {@code GET  /entity-with-service-impl-and-paginations} : get all the Entity With Service Impl And Paginations.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Entity With Service Impl And Paginations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EntityWithServiceImplAndPagination>> getAllEntityWithServiceImplAndPaginations(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of EntityWithServiceImplAndPaginations");
        Page<EntityWithServiceImplAndPagination> page = entityWithServiceImplAndPaginationService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /entity-with-service-impl-and-paginations/:id} : get the "id" entityWithServiceImplAndPagination.
     *
     * @param id the id of the entityWithServiceImplAndPagination to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the entityWithServiceImplAndPagination, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplAndPagination> getEntityWithServiceImplAndPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EntityWithServiceImplAndPagination : {}", id);
        Optional<EntityWithServiceImplAndPagination> entityWithServiceImplAndPagination = entityWithServiceImplAndPaginationService.findOne(
            id
        );
        return ResponseUtil.wrapOrNotFound(entityWithServiceImplAndPagination);
    }

    /**
     * {@code DELETE  /entity-with-service-impl-and-paginations/:id} : delete the "id" entityWithServiceImplAndPagination.
     *
     * @param id the id of the entityWithServiceImplAndPagination to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntityWithServiceImplAndPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EntityWithServiceImplAndPagination : {}", id);
        entityWithServiceImplAndPaginationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
