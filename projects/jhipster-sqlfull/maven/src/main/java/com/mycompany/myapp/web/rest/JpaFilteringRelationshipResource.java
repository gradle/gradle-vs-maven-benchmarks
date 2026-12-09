package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.JpaFilteringRelationshipRepository;
import com.mycompany.myapp.service.JpaFilteringRelationshipQueryService;
import com.mycompany.myapp.service.JpaFilteringRelationshipService;
import com.mycompany.myapp.service.criteria.JpaFilteringRelationshipCriteria;
import com.mycompany.myapp.service.dto.JpaFilteringRelationshipDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.JpaFilteringRelationship}.
 */
@RestController
@RequestMapping("/api/jpa-filtering-relationships")
public class JpaFilteringRelationshipResource {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringRelationshipResource.class);

    private static final String ENTITY_NAME = "jpaFilteringRelationship";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final JpaFilteringRelationshipService jpaFilteringRelationshipService;

    private final JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository;

    private final JpaFilteringRelationshipQueryService jpaFilteringRelationshipQueryService;

    public JpaFilteringRelationshipResource(
        JpaFilteringRelationshipService jpaFilteringRelationshipService,
        JpaFilteringRelationshipRepository jpaFilteringRelationshipRepository,
        JpaFilteringRelationshipQueryService jpaFilteringRelationshipQueryService
    ) {
        this.jpaFilteringRelationshipService = jpaFilteringRelationshipService;
        this.jpaFilteringRelationshipRepository = jpaFilteringRelationshipRepository;
        this.jpaFilteringRelationshipQueryService = jpaFilteringRelationshipQueryService;
    }

    /**
     * {@code POST  /jpa-filtering-relationships} : Create a new jpaFilteringRelationship.
     *
     * @param jpaFilteringRelationshipDTO the jpaFilteringRelationshipDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jpaFilteringRelationshipDTO, or with status {@code 400 (Bad Request)} if the jpaFilteringRelationship already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JpaFilteringRelationshipDTO> createJpaFilteringRelationship(
        @Valid @RequestBody JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save JpaFilteringRelationship : {}", jpaFilteringRelationshipDTO);
        if (jpaFilteringRelationshipDTO.getId() != null) {
            throw new BadRequestAlertException("A new jpaFilteringRelationship cannot already have an ID", ENTITY_NAME, "idexists");
        }
        jpaFilteringRelationshipDTO = jpaFilteringRelationshipService.save(jpaFilteringRelationshipDTO);
        return ResponseEntity.created(new URI("/api/jpa-filtering-relationships/" + jpaFilteringRelationshipDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jpaFilteringRelationshipDTO.getId().toString())
            )
            .body(jpaFilteringRelationshipDTO);
    }

    /**
     * {@code PUT  /jpa-filtering-relationships/:id} : Updates an existing jpaFilteringRelationship.
     *
     * @param id the id of the jpaFilteringRelationshipDTO to save.
     * @param jpaFilteringRelationshipDTO the jpaFilteringRelationshipDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jpaFilteringRelationshipDTO,
     * or with status {@code 400 (Bad Request)} if the jpaFilteringRelationshipDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jpaFilteringRelationshipDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JpaFilteringRelationshipDTO> updateJpaFilteringRelationship(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JpaFilteringRelationship : {}, {}", id, jpaFilteringRelationshipDTO);
        if (jpaFilteringRelationshipDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jpaFilteringRelationshipDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jpaFilteringRelationshipRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jpaFilteringRelationshipDTO = jpaFilteringRelationshipService.update(jpaFilteringRelationshipDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jpaFilteringRelationshipDTO.getId().toString()))
            .body(jpaFilteringRelationshipDTO);
    }

    /**
     * {@code PATCH  /jpa-filtering-relationships/:id} : Partial updates given fields of an existing jpaFilteringRelationship, field will ignore if it is null
     *
     * @param id the id of the jpaFilteringRelationshipDTO to save.
     * @param jpaFilteringRelationshipDTO the jpaFilteringRelationshipDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jpaFilteringRelationshipDTO,
     * or with status {@code 400 (Bad Request)} if the jpaFilteringRelationshipDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jpaFilteringRelationshipDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jpaFilteringRelationshipDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JpaFilteringRelationshipDTO> partialUpdateJpaFilteringRelationship(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody JpaFilteringRelationshipDTO jpaFilteringRelationshipDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update JpaFilteringRelationship : {}, {}", id, jpaFilteringRelationshipDTO);
        if (jpaFilteringRelationshipDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jpaFilteringRelationshipDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jpaFilteringRelationshipRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JpaFilteringRelationshipDTO> result = jpaFilteringRelationshipService.partialUpdate(jpaFilteringRelationshipDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jpaFilteringRelationshipDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jpa-filtering-relationships} : get all the Jpa Filtering Relationships.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Jpa Filtering Relationships in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JpaFilteringRelationshipDTO>> getAllJpaFilteringRelationships(
        JpaFilteringRelationshipCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JpaFilteringRelationships by criteria: {}", criteria);

        Page<JpaFilteringRelationshipDTO> page = jpaFilteringRelationshipQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jpa-filtering-relationships/count} : count all the jpaFilteringRelationships.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJpaFilteringRelationships(JpaFilteringRelationshipCriteria criteria) {
        LOG.debug("REST request to count JpaFilteringRelationships by criteria: {}", criteria);
        return ResponseEntity.ok().body(jpaFilteringRelationshipQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jpa-filtering-relationships/:id} : get the "id" jpaFilteringRelationship.
     *
     * @param id the id of the jpaFilteringRelationshipDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jpaFilteringRelationshipDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JpaFilteringRelationshipDTO> getJpaFilteringRelationship(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JpaFilteringRelationship : {}", id);
        Optional<JpaFilteringRelationshipDTO> jpaFilteringRelationshipDTO = jpaFilteringRelationshipService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jpaFilteringRelationshipDTO);
    }

    /**
     * {@code DELETE  /jpa-filtering-relationships/:id} : delete the "id" jpaFilteringRelationship.
     *
     * @param id the id of the jpaFilteringRelationshipDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJpaFilteringRelationship(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JpaFilteringRelationship : {}", id);
        jpaFilteringRelationshipService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
