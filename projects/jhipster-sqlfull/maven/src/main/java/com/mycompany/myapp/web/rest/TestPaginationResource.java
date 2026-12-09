package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestPagination;
import com.mycompany.myapp.repository.TestPaginationRepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestPagination}.
 */
@RestController
@RequestMapping("/api/test-paginations")
@Transactional(rollbackFor = Exception.class)
public class TestPaginationResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestPaginationResource.class);

    private static final String ENTITY_NAME = "testPagination";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestPaginationRepository testPaginationRepository;

    public TestPaginationResource(TestPaginationRepository testPaginationRepository) {
        this.testPaginationRepository = testPaginationRepository;
    }

    /**
     * {@code POST  /test-paginations} : Create a new testPagination.
     *
     * @param testPagination the testPagination to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testPagination, or with status {@code 400 (Bad Request)} if the testPagination already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestPagination> createTestPagination(@RequestBody TestPagination testPagination) throws URISyntaxException {
        LOG.debug("REST request to save TestPagination : {}", testPagination);
        if (testPagination.getId() != null) {
            throw new BadRequestAlertException("A new testPagination cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testPagination = testPaginationRepository.save(testPagination);
        return ResponseEntity.created(new URI("/api/test-paginations/" + testPagination.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testPagination.getId().toString()))
            .body(testPagination);
    }

    /**
     * {@code PUT  /test-paginations/:id} : Updates an existing testPagination.
     *
     * @param id the id of the testPagination to save.
     * @param testPagination the testPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testPagination,
     * or with status {@code 400 (Bad Request)} if the testPagination is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestPagination> updateTestPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestPagination testPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestPagination : {}, {}", id, testPagination);
        if (testPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testPagination = testPaginationRepository.save(testPagination);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testPagination.getId().toString()))
            .body(testPagination);
    }

    /**
     * {@code PATCH  /test-paginations/:id} : Partial updates given fields of an existing testPagination, field will ignore if it is null
     *
     * @param id the id of the testPagination to save.
     * @param testPagination the testPagination to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testPagination,
     * or with status {@code 400 (Bad Request)} if the testPagination is not valid,
     * or with status {@code 404 (Not Found)} if the testPagination is not found,
     * or with status {@code 500 (Internal Server Error)} if the testPagination couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestPagination> partialUpdateTestPagination(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestPagination testPagination
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestPagination : {}, {}", id, testPagination);
        if (testPagination.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testPagination.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testPaginationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestPagination> result = testPaginationRepository.findById(testPagination.getId()).map(testPaginationRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testPagination.getId().toString())
        );
    }

    /**
     * {@code GET  /test-paginations} : get all the Test Paginations.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Paginations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TestPagination>> getAllTestPaginations(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("testonetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all TestPaginations where testOneToOne is null");
            return new ResponseEntity<>(
                StreamSupport.stream(testPaginationRepository.findAll().spliterator(), false)
                    .filter(testPagination -> testPagination.getTestOneToOne() == null)
                    .toList(),
                HttpStatus.OK
            );
        }
        LOG.debug("REST request to get a page of TestPaginations");
        Page<TestPagination> page;
        if (eagerload) {
            page = testPaginationRepository.findAllWithEagerRelationships(pageable);
        } else {
            page = testPaginationRepository.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /test-paginations/:id} : get the "id" testPagination.
     *
     * @param id the id of the testPagination to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testPagination, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestPagination> getTestPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestPagination : {}", id);
        Optional<TestPagination> testPagination = testPaginationRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(testPagination);
    }

    /**
     * {@code DELETE  /test-paginations/:id} : delete the "id" testPagination.
     *
     * @param id the id of the testPagination to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestPagination(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestPagination : {}", id);
        testPaginationRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
