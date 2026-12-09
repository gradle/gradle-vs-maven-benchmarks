package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.EntityWithPaginationAndDTO;
import com.mycompany.myapp.repository.EntityWithPaginationAndDTORepository;
import com.mycompany.myapp.service.dto.EntityWithPaginationAndDTODTO;
import com.mycompany.myapp.service.mapper.EntityWithPaginationAndDTOMapper;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.EntityWithPaginationAndDTO}.
 */
@RestController
@RequestMapping("/api/entity-with-pagination-and-dtos")
@Transactional(rollbackFor = Exception.class)
public class EntityWithPaginationAndDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(EntityWithPaginationAndDTOResource.class);

    private static final String ENTITY_NAME = "entityWithPaginationAndDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final EntityWithPaginationAndDTORepository entityWithPaginationAndDTORepository;

    private final EntityWithPaginationAndDTOMapper entityWithPaginationAndDTOMapper;

    public EntityWithPaginationAndDTOResource(
        EntityWithPaginationAndDTORepository entityWithPaginationAndDTORepository,
        EntityWithPaginationAndDTOMapper entityWithPaginationAndDTOMapper
    ) {
        this.entityWithPaginationAndDTORepository = entityWithPaginationAndDTORepository;
        this.entityWithPaginationAndDTOMapper = entityWithPaginationAndDTOMapper;
    }

    /**
     * {@code POST  /entity-with-pagination-and-dtos} : Create a new entityWithPaginationAndDTO.
     *
     * @param entityWithPaginationAndDTODTO the entityWithPaginationAndDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new entityWithPaginationAndDTODTO, or with status {@code 400 (Bad Request)} if the entityWithPaginationAndDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EntityWithPaginationAndDTODTO> createEntityWithPaginationAndDTO(
        @RequestBody EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save EntityWithPaginationAndDTO : {}", entityWithPaginationAndDTODTO);
        if (entityWithPaginationAndDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new entityWithPaginationAndDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        EntityWithPaginationAndDTO entityWithPaginationAndDTO = entityWithPaginationAndDTOMapper.toEntity(entityWithPaginationAndDTODTO);
        entityWithPaginationAndDTO = entityWithPaginationAndDTORepository.save(entityWithPaginationAndDTO);
        entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);
        return ResponseEntity.created(new URI("/api/entity-with-pagination-and-dtos/" + entityWithPaginationAndDTODTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, entityWithPaginationAndDTODTO.getId().toString())
            )
            .body(entityWithPaginationAndDTODTO);
    }

    /**
     * {@code PUT  /entity-with-pagination-and-dtos/:id} : Updates an existing entityWithPaginationAndDTO.
     *
     * @param id the id of the entityWithPaginationAndDTODTO to save.
     * @param entityWithPaginationAndDTODTO the entityWithPaginationAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithPaginationAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithPaginationAndDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the entityWithPaginationAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EntityWithPaginationAndDTODTO> updateEntityWithPaginationAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EntityWithPaginationAndDTO : {}, {}", id, entityWithPaginationAndDTODTO);
        if (entityWithPaginationAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithPaginationAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithPaginationAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        EntityWithPaginationAndDTO entityWithPaginationAndDTO = entityWithPaginationAndDTOMapper.toEntity(entityWithPaginationAndDTODTO);
        entityWithPaginationAndDTO = entityWithPaginationAndDTORepository.save(entityWithPaginationAndDTO);
        entityWithPaginationAndDTODTO = entityWithPaginationAndDTOMapper.toDto(entityWithPaginationAndDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithPaginationAndDTODTO.getId().toString())
            )
            .body(entityWithPaginationAndDTODTO);
    }

    /**
     * {@code PATCH  /entity-with-pagination-and-dtos/:id} : Partial updates given fields of an existing entityWithPaginationAndDTO, field will ignore if it is null
     *
     * @param id the id of the entityWithPaginationAndDTODTO to save.
     * @param entityWithPaginationAndDTODTO the entityWithPaginationAndDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated entityWithPaginationAndDTODTO,
     * or with status {@code 400 (Bad Request)} if the entityWithPaginationAndDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the entityWithPaginationAndDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the entityWithPaginationAndDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EntityWithPaginationAndDTODTO> partialUpdateEntityWithPaginationAndDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EntityWithPaginationAndDTODTO entityWithPaginationAndDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EntityWithPaginationAndDTO : {}, {}", id, entityWithPaginationAndDTODTO);
        if (entityWithPaginationAndDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, entityWithPaginationAndDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!entityWithPaginationAndDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EntityWithPaginationAndDTODTO> result = entityWithPaginationAndDTORepository
            .findById(entityWithPaginationAndDTODTO.getId())
            .map(existingEntityWithPaginationAndDTO -> {
                entityWithPaginationAndDTOMapper.partialUpdate(existingEntityWithPaginationAndDTO, entityWithPaginationAndDTODTO);

                return existingEntityWithPaginationAndDTO;
            })
            .map(entityWithPaginationAndDTORepository::save)
            .map(entityWithPaginationAndDTOMapper::toDto);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, entityWithPaginationAndDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /entity-with-pagination-and-dtos} : get all the Entity With Pagination And DTOS.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Entity With Pagination And DTOS in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EntityWithPaginationAndDTODTO>> getAllEntityWithPaginationAndDTOS(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of EntityWithPaginationAndDTOS");
        Page<EntityWithPaginationAndDTODTO> page = entityWithPaginationAndDTORepository
            .findAll(pageable)
            .map(entityWithPaginationAndDTOMapper::toDto);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /entity-with-pagination-and-dtos/:id} : get the "id" entityWithPaginationAndDTO.
     *
     * @param id the id of the entityWithPaginationAndDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the entityWithPaginationAndDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntityWithPaginationAndDTODTO> getEntityWithPaginationAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EntityWithPaginationAndDTO : {}", id);
        Optional<EntityWithPaginationAndDTODTO> entityWithPaginationAndDTODTO = entityWithPaginationAndDTORepository
            .findById(id)
            .map(entityWithPaginationAndDTOMapper::toDto);
        return ResponseUtil.wrapOrNotFound(entityWithPaginationAndDTODTO);
    }

    /**
     * {@code DELETE  /entity-with-pagination-and-dtos/:id} : delete the "id" entityWithPaginationAndDTO.
     *
     * @param id the id of the entityWithPaginationAndDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntityWithPaginationAndDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EntityWithPaginationAndDTO : {}", id);
        entityWithPaginationAndDTORepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
