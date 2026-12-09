package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.EntityWithServiceImplAndDTORepository;
import com.mycompany.myapp.service.EntityWithServiceImplAndDTOService;
import com.mycompany.myapp.service.dto.EntityWithServiceImplAndDTODTO;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplAndDTO}.
 */
@RestController
@RequestMapping("/api/entity-with-service-impl-and-dtos")
public class EntityWithServiceImplAndDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplAndDTOResource.class);

    private static final String ENTITY_NAME = "entityWithServiceImplAndDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final EntityWithServiceImplAndDTOService entityWithServiceImplAndDTOService;

    private final EntityWithServiceImplAndDTORepository entityWithServiceImplAndDTORepository;

    public EntityWithServiceImplAndDTOResource(
        EntityWithServiceImplAndDTOService entityWithServiceImplAndDTOService,
        EntityWithServiceImplAndDTORepository entityWithServiceImplAndDTORepository
    ) {
        this.entityWithServiceImplAndDTOService = entityWithServiceImplAndDTOService;
        this.entityWithServiceImplAndDTORepository = entityWithServiceImplAndDTORepository;
    }

    /**
     * {@code POST  /entity-with-service-impl-and-dtos} : Create a new entityWithServiceImplAndDTO.
     *
     * @param entityWithServiceImplAndDTODTO the entityWithServiceImplAndDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new entityWithServiceImplAndDTODTO, or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EntityWithServiceImplAndDTODTO> createEntityWithServiceImplAndDTO(
        @RequestBody EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save EntityWithServiceImplAndDTO : {}", entityWithServiceImplAndDTODTO);
        if (entityWithServiceImplAndDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new entityWithServiceImplAndDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOService.save(entityWithServiceImplAndDTODTO);
        return ResponseEntity.created(new URI("/api/entity-with-service-impl-and-dtos/" + entityWithServiceImplAndDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, entityWithServiceImplAndDTODTO.getId().toString())
            )
            .body(entityWithServiceImplAndDTODTO);
    }

    /**
     * {@code PUT  /entity-with-service-impl-and-dtos/:id} : Updates an existing entityWithServiceImplAndDTO.
     *
     * @param id the id of the entityWithServiceImplAndDTODTO to save.
     * @param entityWithServiceImplAndDTODTO the entityWithServiceImplAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplAndDTODTO> updateEntityWithServiceImplAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EntityWithServiceImplAndDTO : {}, {}", id, entityWithServiceImplAndDTODTO);
        if (entityWithServiceImplAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOService.update(entityWithServiceImplAndDTODTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithServiceImplAndDTODTO.getId().toString())
            )
            .body(entityWithServiceImplAndDTODTO);
    }

    /**
     * {@code PATCH  /entity-with-service-impl-and-dtos/:id} : Partial updates given fields of an existing entityWithServiceImplAndDTO, field will ignore if it is null
     *
     * @param id the id of the entityWithServiceImplAndDTODTO to save.
     * @param entityWithServiceImplAndDTODTO the entityWithServiceImplAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplAndDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the entityWithServiceImplAndDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EntityWithServiceImplAndDTODTO> partialUpdateEntityWithServiceImplAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplAndDTODTO entityWithServiceImplAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EntityWithServiceImplAndDTO : {}, {}", id, entityWithServiceImplAndDTODTO);
        if (entityWithServiceImplAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EntityWithServiceImplAndDTODTO> result = entityWithServiceImplAndDTOService.partialUpdate(entityWithServiceImplAndDTODTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithServiceImplAndDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /entity-with-service-impl-and-dtos} : get all the Entity With Service Impl And DTOS.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Entity With Service Impl And DTOS in body.
     */
    @GetMapping("")
    public List<EntityWithServiceImplAndDTODTO> getAllEntityWithServiceImplAndDTOS() {
        LOG.debug("REST request to get all EntityWithServiceImplAndDTOS");
        return entityWithServiceImplAndDTOService.findAll();
    }

    /**
     * {@code GET  /entity-with-service-impl-and-dtos/:id} : get the "id" entityWithServiceImplAndDTO.
     *
     * @param id the id of the entityWithServiceImplAndDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the entityWithServiceImplAndDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplAndDTODTO> getEntityWithServiceImplAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EntityWithServiceImplAndDTO : {}", id);
        Optional<EntityWithServiceImplAndDTODTO> entityWithServiceImplAndDTODTO = entityWithServiceImplAndDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(entityWithServiceImplAndDTODTO);
    }

    /**
     * {@code DELETE  /entity-with-service-impl-and-dtos/:id} : delete the "id" entityWithServiceImplAndDTO.
     *
     * @param id the id of the entityWithServiceImplAndDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntityWithServiceImplAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EntityWithServiceImplAndDTO : {}", id);
        entityWithServiceImplAndDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
