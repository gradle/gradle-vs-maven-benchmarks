package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.TestManyRelPaginDTORepository;
import com.mycompany.myapp.service.TestManyRelPaginDTOService;
import com.mycompany.myapp.service.dto.TestManyRelPaginDTODTO;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestManyRelPaginDTO}.
 */
@RestController
@RequestMapping("/api/test-many-rel-pagin-dtos")
public class TestManyRelPaginDTOResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestManyRelPaginDTOResource.class);

    private static final String ENTITY_NAME = "testManyRelPaginDTO";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestManyRelPaginDTOService testManyRelPaginDTOService;

    private final TestManyRelPaginDTORepository testManyRelPaginDTORepository;

    public TestManyRelPaginDTOResource(
        TestManyRelPaginDTOService testManyRelPaginDTOService,
        TestManyRelPaginDTORepository testManyRelPaginDTORepository
    ) {
        this.testManyRelPaginDTOService = testManyRelPaginDTOService;
        this.testManyRelPaginDTORepository = testManyRelPaginDTORepository;
    }

    /**
     * {@code POST  /test-many-rel-pagin-dtos} : Create a new testManyRelPaginDTO.
     *
     * @param testManyRelPaginDTODTO the testManyRelPaginDTODTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testManyRelPaginDTODTO, or with status {@code 400 (Bad Request)} if the testManyRelPaginDTO already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestManyRelPaginDTODTO> createTestManyRelPaginDTO(@RequestBody TestManyRelPaginDTODTO testManyRelPaginDTODTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TestManyRelPaginDTO : {}", testManyRelPaginDTODTO);
        if (testManyRelPaginDTODTO.getId() != null) {
            throw new BadRequestAlertException("A new testManyRelPaginDTO cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testManyRelPaginDTODTO = testManyRelPaginDTOService.save(testManyRelPaginDTODTO);
        return ResponseEntity.created(new URI("/api/test-many-rel-pagin-dtos/" + testManyRelPaginDTODTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testManyRelPaginDTODTO.getId().toString()))
            .body(testManyRelPaginDTODTO);
    }

    /**
     * {@code PUT  /test-many-rel-pagin-dtos/:id} : Updates an existing testManyRelPaginDTO.
     *
     * @param id the id of the testManyRelPaginDTODTO to save.
     * @param testManyRelPaginDTODTO the testManyRelPaginDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyRelPaginDTODTO,
     * or with status {@code 400 (Bad Request)} if the testManyRelPaginDTODTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testManyRelPaginDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestManyRelPaginDTODTO> updateTestManyRelPaginDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyRelPaginDTODTO testManyRelPaginDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestManyRelPaginDTO : {}, {}", id, testManyRelPaginDTODTO);
        if (testManyRelPaginDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyRelPaginDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyRelPaginDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testManyRelPaginDTODTO = testManyRelPaginDTOService.update(testManyRelPaginDTODTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyRelPaginDTODTO.getId().toString()))
            .body(testManyRelPaginDTODTO);
    }

    /**
     * {@code PATCH  /test-many-rel-pagin-dtos/:id} : Partial updates given fields of an existing testManyRelPaginDTO, field will ignore if it is null
     *
     * @param id the id of the testManyRelPaginDTODTO to save.
     * @param testManyRelPaginDTODTO the testManyRelPaginDTODTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyRelPaginDTODTO,
     * or with status {@code 400 (Bad Request)} if the testManyRelPaginDTODTO is not valid,
     * or with status {@code 404 (Not Found)} if the testManyRelPaginDTODTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the testManyRelPaginDTODTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestManyRelPaginDTODTO> partialUpdateTestManyRelPaginDTO(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyRelPaginDTODTO testManyRelPaginDTODTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestManyRelPaginDTO : {}, {}", id, testManyRelPaginDTODTO);
        if (testManyRelPaginDTODTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyRelPaginDTODTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyRelPaginDTORepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestManyRelPaginDTODTO> result = testManyRelPaginDTOService.partialUpdate(testManyRelPaginDTODTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyRelPaginDTODTO.getId().toString())
        );
    }

    /**
     * {@code GET  /test-many-rel-pagin-dtos} : get all the Test Many Rel Pagin DTOS.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Many Rel Pagin DTOS in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TestManyRelPaginDTODTO>> getAllTestManyRelPaginDTOS(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("backtestmapstructowneronetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all TestManyRelPaginDTOs where backTestMapstructOwnerOneToOne is null");
            return new ResponseEntity<>(testManyRelPaginDTOService.findAllWhereBackTestMapstructOwnerOneToOneIsNull(), HttpStatus.OK);
        }
        LOG.debug("REST request to get a page of TestManyRelPaginDTOS");
        Page<TestManyRelPaginDTODTO> page;
        if (eagerload) {
            page = testManyRelPaginDTOService.findAllWithEagerRelationships(pageable);
        } else {
            page = testManyRelPaginDTOService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /test-many-rel-pagin-dtos/:id} : get the "id" testManyRelPaginDTO.
     *
     * @param id the id of the testManyRelPaginDTODTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testManyRelPaginDTODTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestManyRelPaginDTODTO> getTestManyRelPaginDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestManyRelPaginDTO : {}", id);
        Optional<TestManyRelPaginDTODTO> testManyRelPaginDTODTO = testManyRelPaginDTOService.findOne(id);
        return ResponseUtil.wrapOrNotFound(testManyRelPaginDTODTO);
    }

    /**
     * {@code DELETE  /test-many-rel-pagin-dtos/:id} : delete the "id" testManyRelPaginDTO.
     *
     * @param id the id of the testManyRelPaginDTODTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestManyRelPaginDTO(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestManyRelPaginDTO : {}", id);
        testManyRelPaginDTOService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
