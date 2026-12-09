package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.JpaFilteringOtherSideRepository;
import com.mycompany.myapp.service.JpaFilteringOtherSideQueryService;
import com.mycompany.myapp.service.JpaFilteringOtherSideService;
import com.mycompany.myapp.service.criteria.JpaFilteringOtherSideCriteria;
import com.mycompany.myapp.service.dto.JpaFilteringOtherSideDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.JpaFilteringOtherSide}.
 */
@RestController
@RequestMapping("/api/jpa-filtering-other-sides")
public class JpaFilteringOtherSideResource {

    private static final Logger LOG = LoggerFactory.getLogger(JpaFilteringOtherSideResource.class);

    private static final String ENTITY_NAME = "jpaFilteringOtherSide";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final JpaFilteringOtherSideService jpaFilteringOtherSideService;

    private final JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository;

    private final JpaFilteringOtherSideQueryService jpaFilteringOtherSideQueryService;

    public JpaFilteringOtherSideResource(
        JpaFilteringOtherSideService jpaFilteringOtherSideService,
        JpaFilteringOtherSideRepository jpaFilteringOtherSideRepository,
        JpaFilteringOtherSideQueryService jpaFilteringOtherSideQueryService
    ) {
        this.jpaFilteringOtherSideService = jpaFilteringOtherSideService;
        this.jpaFilteringOtherSideRepository = jpaFilteringOtherSideRepository;
        this.jpaFilteringOtherSideQueryService = jpaFilteringOtherSideQueryService;
    }

    /**
     * {@code POST  /jpa-filtering-other-sides} : Create a new jpaFilteringOtherSide.
     *
     * @param jpaFilteringOtherSideDTO the jpaFilteringOtherSideDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jpaFilteringOtherSideDTO, or with status {@code 400 (Bad Request)} if the jpaFilteringOtherSide already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JpaFilteringOtherSideDTO> createJpaFilteringOtherSide(
        @RequestBody JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save JpaFilteringOtherSide : {}", jpaFilteringOtherSideDTO);
        if (jpaFilteringOtherSideDTO.getId() != null) {
            throw new BadRequestAlertException("A new jpaFilteringOtherSide cannot already have an ID", ENTITY_NAME, "idexists");
        }
        jpaFilteringOtherSideDTO = jpaFilteringOtherSideService.save(jpaFilteringOtherSideDTO);
        return ResponseEntity.created(new URI("/api/jpa-filtering-other-sides/" + jpaFilteringOtherSideDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jpaFilteringOtherSideDTO.getId().toString()))
            .body(jpaFilteringOtherSideDTO);
    }

    /**
     * {@code PUT  /jpa-filtering-other-sides/:id} : Updates an existing jpaFilteringOtherSide.
     *
     * @param id the id of the jpaFilteringOtherSideDTO to save.
     * @param jpaFilteringOtherSideDTO the jpaFilteringOtherSideDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jpaFilteringOtherSideDTO,
     * or with status {@code 400 (Bad Request)} if the jpaFilteringOtherSideDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jpaFilteringOtherSideDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JpaFilteringOtherSideDTO> updateJpaFilteringOtherSide(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JpaFilteringOtherSide : {}, {}", id, jpaFilteringOtherSideDTO);
        if (jpaFilteringOtherSideDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jpaFilteringOtherSideDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jpaFilteringOtherSideRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jpaFilteringOtherSideDTO = jpaFilteringOtherSideService.update(jpaFilteringOtherSideDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jpaFilteringOtherSideDTO.getId().toString()))
            .body(jpaFilteringOtherSideDTO);
    }

    /**
     * {@code PATCH  /jpa-filtering-other-sides/:id} : Partial updates given fields of an existing jpaFilteringOtherSide, field will ignore if it is null
     *
     * @param id the id of the jpaFilteringOtherSideDTO to save.
     * @param jpaFilteringOtherSideDTO the jpaFilteringOtherSideDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jpaFilteringOtherSideDTO,
     * or with status {@code 400 (Bad Request)} if the jpaFilteringOtherSideDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jpaFilteringOtherSideDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jpaFilteringOtherSideDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JpaFilteringOtherSideDTO> partialUpdateJpaFilteringOtherSide(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JpaFilteringOtherSideDTO jpaFilteringOtherSideDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update JpaFilteringOtherSide : {}, {}", id, jpaFilteringOtherSideDTO);
        if (jpaFilteringOtherSideDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jpaFilteringOtherSideDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jpaFilteringOtherSideRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JpaFilteringOtherSideDTO> result = jpaFilteringOtherSideService.partialUpdate(jpaFilteringOtherSideDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jpaFilteringOtherSideDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jpa-filtering-other-sides} : get all the Jpa Filtering Other Sides.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Jpa Filtering Other Sides in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JpaFilteringOtherSideDTO>> getAllJpaFilteringOtherSides(
        JpaFilteringOtherSideCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JpaFilteringOtherSides by criteria: {}", criteria);

        Page<JpaFilteringOtherSideDTO> page = jpaFilteringOtherSideQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jpa-filtering-other-sides/count} : count all the jpaFilteringOtherSides.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJpaFilteringOtherSides(JpaFilteringOtherSideCriteria criteria) {
        LOG.debug("REST request to count JpaFilteringOtherSides by criteria: {}", criteria);
        return ResponseEntity.ok().body(jpaFilteringOtherSideQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jpa-filtering-other-sides/:id} : get the "id" jpaFilteringOtherSide.
     *
     * @param id the id of the jpaFilteringOtherSideDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jpaFilteringOtherSideDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JpaFilteringOtherSideDTO> getJpaFilteringOtherSide(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JpaFilteringOtherSide : {}", id);
        Optional<JpaFilteringOtherSideDTO> jpaFilteringOtherSideDTO = jpaFilteringOtherSideService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jpaFilteringOtherSideDTO);
    }

    /**
     * {@code DELETE  /jpa-filtering-other-sides/:id} : delete the "id" jpaFilteringOtherSide.
     *
     * @param id the id of the jpaFilteringOtherSideDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJpaFilteringOtherSide(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JpaFilteringOtherSide : {}", id);
        jpaFilteringOtherSideService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
