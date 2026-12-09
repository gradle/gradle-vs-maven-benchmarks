package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestInfiniteScroll;
import com.mycompany.myapp.repository.TestInfiniteScrollRepository;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TestInfiniteScroll}.
 */
@RestController
@RequestMapping("/api/test-infinite-scrolls")
@Transactional(rollbackFor = Exception.class)
public class TestInfiniteScrollResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestInfiniteScrollResource.class);

    private static final String ENTITY_NAME = "testInfiniteScroll";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestInfiniteScrollRepository testInfiniteScrollRepository;

    public TestInfiniteScrollResource(TestInfiniteScrollRepository testInfiniteScrollRepository) {
        this.testInfiniteScrollRepository = testInfiniteScrollRepository;
    }

    /**
     * {@code POST  /test-infinite-scrolls} : Create a new testInfiniteScroll.
     *
     * @param testInfiniteScroll the testInfiniteScroll to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testInfiniteScroll, or with status {@code 400 (Bad Request)} if the testInfiniteScroll already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestInfiniteScroll> createTestInfiniteScroll(@RequestBody TestInfiniteScroll testInfiniteScroll)
        throws URISyntaxException {
        LOG.debug("REST request to save TestInfiniteScroll : {}", testInfiniteScroll);
        if (testInfiniteScroll.getId() != null) {
            throw new BadRequestAlertException("A new testInfiniteScroll cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testInfiniteScroll = testInfiniteScrollRepository.save(testInfiniteScroll);
        return ResponseEntity.created(new URI("/api/test-infinite-scrolls/" + testInfiniteScroll.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testInfiniteScroll.getId().toString()))
            .body(testInfiniteScroll);
    }

    /**
     * {@code PUT  /test-infinite-scrolls/:id} : Updates an existing testInfiniteScroll.
     *
     * @param id the id of the testInfiniteScroll to save.
     * @param testInfiniteScroll the testInfiniteScroll to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testInfiniteScroll,
     * or with status {@code 400 (Bad Request)} if the testInfiniteScroll is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testInfiniteScroll couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestInfiniteScroll> updateTestInfiniteScroll(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestInfiniteScroll testInfiniteScroll
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestInfiniteScroll : {}, {}", id, testInfiniteScroll);
        if (testInfiniteScroll.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testInfiniteScroll.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testInfiniteScrollRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testInfiniteScroll = testInfiniteScrollRepository.save(testInfiniteScroll);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testInfiniteScroll.getId().toString()))
            .body(testInfiniteScroll);
    }

    /**
     * {@code PATCH  /test-infinite-scrolls/:id} : Partial updates given fields of an existing testInfiniteScroll, field will ignore if it is null
     *
     * @param id the id of the testInfiniteScroll to save.
     * @param testInfiniteScroll the testInfiniteScroll to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testInfiniteScroll,
     * or with status {@code 400 (Bad Request)} if the testInfiniteScroll is not valid,
     * or with status {@code 404 (Not Found)} if the testInfiniteScroll is not found,
     * or with status {@code 500 (Internal Server Error)} if the testInfiniteScroll couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestInfiniteScroll> partialUpdateTestInfiniteScroll(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestInfiniteScroll testInfiniteScroll
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestInfiniteScroll : {}, {}", id, testInfiniteScroll);
        if (testInfiniteScroll.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testInfiniteScroll.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testInfiniteScrollRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestInfiniteScroll> result = testInfiniteScrollRepository
            .findById(testInfiniteScroll.getId())
            .map(testInfiniteScrollRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testInfiniteScroll.getId().toString())
        );
    }

    /**
     * {@code GET  /test-infinite-scrolls} : get all the Test Infinite Scrolls.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Infinite Scrolls in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TestInfiniteScroll>> getAllTestInfiniteScrolls(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("testonetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all TestInfiniteScrolls where testOneToOne is null");
            return new ResponseEntity<>(
                StreamSupport.stream(testInfiniteScrollRepository.findAll().spliterator(), false)
                    .filter(testInfiniteScroll -> testInfiniteScroll.getTestOneToOne() == null)
                    .toList(),
                HttpStatus.OK
            );
        }
        LOG.debug("REST request to get a page of TestInfiniteScrolls");
        Page<TestInfiniteScroll> page;
        if (eagerload) {
            page = testInfiniteScrollRepository.findAllWithEagerRelationships(pageable);
        } else {
            page = testInfiniteScrollRepository.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /test-infinite-scrolls/:id} : get the "id" testInfiniteScroll.
     *
     * @param id the id of the testInfiniteScroll to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testInfiniteScroll, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestInfiniteScroll> getTestInfiniteScroll(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestInfiniteScroll : {}", id);
        Optional<TestInfiniteScroll> testInfiniteScroll = testInfiniteScrollRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(testInfiniteScroll);
    }

    /**
     * {@code DELETE  /test-infinite-scrolls/:id} : delete the "id" testInfiniteScroll.
     *
     * @param id the id of the testInfiniteScroll to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestInfiniteScroll(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestInfiniteScroll : {}", id);
        testInfiniteScrollRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
