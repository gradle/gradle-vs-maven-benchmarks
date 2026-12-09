package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestOneToOne;
import com.mycompany.myapp.repository.TestOneToOneRepository;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestOneToOne}.
 */
@RestController
@RequestMapping("/api/test-one-to-ones")
@Transactional(rollbackFor = Exception.class)
public class TestOneToOneResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestOneToOneResource.class);

    private static final String ENTITY_NAME = "testOneToOne";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestOneToOneRepository testOneToOneRepository;

    public TestOneToOneResource(TestOneToOneRepository testOneToOneRepository) {
        this.testOneToOneRepository = testOneToOneRepository;
    }

    /**
     * {@code POST  /test-one-to-ones} : Create a new testOneToOne.
     *
     * @param testOneToOne the testOneToOne to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testOneToOne, or with status {@code 400 (Bad Request)} if the testOneToOne already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestOneToOne> createTestOneToOne(@RequestBody TestOneToOne testOneToOne) throws URISyntaxException {
        LOG.debug("REST request to save TestOneToOne : {}", testOneToOne);
        if (testOneToOne.getId() != null) {
            throw new BadRequestAlertException("A new testOneToOne cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testOneToOne = testOneToOneRepository.save(testOneToOne);
        return ResponseEntity.created(new URI("/api/test-one-to-ones/" + testOneToOne.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testOneToOne.getId().toString()))
            .body(testOneToOne);
    }

    /**
     * {@code PUT  /test-one-to-ones/:id} : Updates an existing testOneToOne.
     *
     * @param id the id of the testOneToOne to save.
     * @param testOneToOne the testOneToOne to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testOneToOne,
     * or with status {@code 400 (Bad Request)} if the testOneToOne is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testOneToOne couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestOneToOne> updateTestOneToOne(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestOneToOne testOneToOne
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestOneToOne : {}, {}", id, testOneToOne);
        if (testOneToOne.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testOneToOne.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testOneToOneRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testOneToOne = testOneToOneRepository.save(testOneToOne);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testOneToOne.getId().toString()))
            .body(testOneToOne);
    }

    /**
     * {@code PATCH  /test-one-to-ones/:id} : Partial updates given fields of an existing testOneToOne, field will ignore if it is null
     *
     * @param id the id of the testOneToOne to save.
     * @param testOneToOne the testOneToOne to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testOneToOne,
     * or with status {@code 400 (Bad Request)} if the testOneToOne is not valid,
     * or with status {@code 404 (Not Found)} if the testOneToOne is not found,
     * or with status {@code 500 (Internal Server Error)} if the testOneToOne couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestOneToOne> partialUpdateTestOneToOne(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestOneToOne testOneToOne
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestOneToOne : {}, {}", id, testOneToOne);
        if (testOneToOne.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testOneToOne.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testOneToOneRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestOneToOne> result = testOneToOneRepository.findById(testOneToOne.getId()).map(testOneToOneRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testOneToOne.getId().toString())
        );
    }

    /**
     * {@code GET  /test-one-to-ones} : get all the Test One To Ones.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test One To Ones in body.
     */
    @GetMapping("")
    public List<TestOneToOne> getAllTestOneToOnes() {
        LOG.debug("REST request to get all TestOneToOnes");
        return testOneToOneRepository.findAll();
    }

    /**
     * {@code GET  /test-one-to-ones/:id} : get the "id" testOneToOne.
     *
     * @param id the id of the testOneToOne to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testOneToOne, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestOneToOne> getTestOneToOne(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestOneToOne : {}", id);
        Optional<TestOneToOne> testOneToOne = testOneToOneRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(testOneToOne);
    }

    /**
     * {@code DELETE  /test-one-to-ones/:id} : delete the "id" testOneToOne.
     *
     * @param id the id of the testOneToOne to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestOneToOne(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestOneToOne : {}", id);
        testOneToOneRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
