package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.EntityWithServiceImplPaginationAndDTORepository;
import com.mycompany.myapp.service.EntityWithServiceImplPaginationAndDTOService;
import com.mycompany.myapp.service.dto.EntityWithServiceImplPaginationAndDTODTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO}.
 */
@RestController
@RequestMapping("/api/entity-with-service-impl-pagination-and-dtos")
public class EntityWithServiceImplPaginationAndDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithServiceImplPaginationAndDTOResource.class);

    private static final String ENTITY_NAME = "entityWithServiceImplPaginationAndDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final EntityWithServiceImplPaginationAndDTOService entityWithServiceImplPaginationAndDTOService;

    private final EntityWithServiceImplPaginationAndDTORepository entityWithServiceImplPaginationAndDTORepository;

    public EntityWithServiceImplPaginationAndDTOResource(
        EntityWithServiceImplPaginationAndDTOService entityWithServiceImplPaginationAndDTOService,
        EntityWithServiceImplPaginationAndDTORepository entityWithServiceImplPaginationAndDTORepository
    ) {
        this.entityWithServiceImplPaginationAndDTOService = entityWithServiceImplPaginationAndDTOService;
        this.entityWithServiceImplPaginationAndDTORepository = entityWithServiceImplPaginationAndDTORepository;
    }

    /**
     * {@code POST  /entity-with-service-impl-pagination-and-dtos} : Create a new entityWithServiceImplPaginationAndDTO.
     *
     * @param entityWithServiceImplPaginationAndDTODTO the entityWithServiceImplPaginationAndDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new entityWithServiceImplPaginationAndDTODTO, or with status {@code 400 (Bad Request)} if the entityWithServiceImplPaginationAndDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EntityWithServiceImplPaginationAndDTODTO> createEntityWithServiceImplPaginationAndDTO(
        @RequestBody EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save EntityWithServiceImplPaginationAndDTO : {}", entityWithServiceImplPaginationAndDTODTO);
        if (entityWithServiceImplPaginationAndDTODTO.getId() != null) {
            throw new BadRequestAlertException(
                "A new entityWithServiceImplPaginationAndDTO cannot already have an ID",
                ENTITY_NAME,
                "idexists"
            );
        }
        entityWithServiceImplPaginationAndDTODTO = entityWithServiceImplPaginationAndDTOService.save(
            entityWithServiceImplPaginationAndDTODTO
        );
        return ResponseEntity.created(
            new URI("/api/entity-with-service-impl-pagination-and-dtos/" + entityWithServiceImplPaginationAndDTODTO.getId())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceImplPaginationAndDTODTO.getId().toString()
                )
            )
            .body(entityWithServiceImplPaginationAndDTODTO);
    }

    /**
     * {@code PUT  /entity-with-service-impl-pagination-and-dtos/:id} : Updates an existing entityWithServiceImplPaginationAndDTO.
     *
     * @param id the id of the entityWithServiceImplPaginationAndDTODTO to save.
     * @param entityWithServiceImplPaginationAndDTODTO the entityWithServiceImplPaginationAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplPaginationAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplPaginationAndDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplPaginationAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplPaginationAndDTODTO> updateEntityWithServiceImplPaginationAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EntityWithServiceImplPaginationAndDTO : {}, {}", id, entityWithServiceImplPaginationAndDTODTO);
        if (entityWithServiceImplPaginationAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplPaginationAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplPaginationAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        entityWithServiceImplPaginationAndDTODTO = entityWithServiceImplPaginationAndDTOService.update(
            entityWithServiceImplPaginationAndDTODTO
        );
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    entityWithServiceImplPaginationAndDTODTO.getId().toString()
                )
            )
            .body(entityWithServiceImplPaginationAndDTODTO);
    }

    /**
     * {@code PATCH  /entity-with-service-impl-pagination-and-dtos/:id} : Partial updates given fields of an existing entityWithServiceImplPaginationAndDTO, field will ignore if it is null
     *
     * @param id the id of the entityWithServiceImplPaginationAndDTODTO to save.
     * @param entityWithServiceImplPaginationAndDTODTO the entityWithServiceImplPaginationAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithServiceImplPaginationAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithServiceImplPaginationAndDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the entityWithServiceImplPaginationAndDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the entityWithServiceImplPaginationAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EntityWithServiceImplPaginationAndDTODTO> partialUpdateEntityWithServiceImplPaginationAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithServiceImplPaginationAndDTODTO entityWithServiceImplPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug(
            "REST request to partially update EntityWithServiceImplPaginationAndDTO : {}, {}",
            id,
            entityWithServiceImplPaginationAndDTODTO
        );
        if (entityWithServiceImplPaginationAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithServiceImplPaginationAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithServiceImplPaginationAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EntityWithServiceImplPaginationAndDTODTO> result = entityWithServiceImplPaginationAndDTOService.partialUpdate(
            entityWithServiceImplPaginationAndDTODTO
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                entityWithServiceImplPaginationAndDTODTO.getId().toString()
            )
        );
    }

    /**
     * {@code GET  /entity-with-service-impl-pagination-and-dtos} : get all the Entity With Service Impl Pagination And DTOS.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Entity With Service Impl Pagination And DTOS in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EntityWithServiceImplPaginationAndDTODTO>> getAllEntityWithServiceImplPaginationAndDTOS(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of EntityWithServiceImplPaginationAndDTOS");
        Page<EntityWithServiceImplPaginationAndDTODTO> page = entityWithServiceImplPaginationAndDTOService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /entity-with-service-impl-pagination-and-dtos/:id} : get the "id" entityWithServiceImplPaginationAndDTO.
     *
     * @param id the id of the entityWithServiceImplPaginationAndDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the entityWithServiceImplPaginationAndDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntityWithServiceImplPaginationAndDTODTO> getEntityWithServiceImplPaginationAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EntityWithServiceImplPaginationAndDTO : {}", id);
        Optional<EntityWithServiceImplPaginationAndDTODTO> entityWithServiceImplPaginationAndDTODTO =
            entityWithServiceImplPaginationAndDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(entityWithServiceImplPaginationAndDTODTO);
    }

    /**
     * {@code DELETE  /entity-with-service-impl-pagination-and-dtos/:id} : delete the "id" entityWithServiceImplPaginationAndDTO.
     *
     * @param id the id of the entityWithServiceImplPaginationAndDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntityWithServiceImplPaginationAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EntityWithServiceImplPaginationAndDTO : {}", id);
        entityWithServiceImplPaginationAndDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
