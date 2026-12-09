package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestManyToOne;
import com.mycompany.myapp.repository.TestManyToOneRepository;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TestManyToOne}.
 */
@RestController
@RequestMapping("/api/test-many-to-ones")
@Transactional(rollbackFor = Exception.class)
public class TestManyToOneResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestManyToOneResource.class);

    private static final String ENTITY_NAME = "testManyToOne";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestManyToOneRepository testManyToOneRepository;

    public TestManyToOneResource(TestManyToOneRepository testManyToOneRepository) {
        this.testManyToOneRepository = testManyToOneRepository;
    }

    /**
     * {@code POST  /test-many-to-ones} : Create a new testManyToOne.
     *
     * @param testManyToOne the testManyToOne to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testManyToOne, or with status {@code 400 (Bad Request)} if the testManyToOne already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestManyToOne> createTestManyToOne(@RequestBody TestManyToOne testManyToOne) throws URISyntaxException {
        LOG.debug("REST request to save TestManyToOne : {}", testManyToOne);
        if (testManyToOne.getId() != null) {
            throw new BadRequestAlertException("A new testManyToOne cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testManyToOne = testManyToOneRepository.save(testManyToOne);
        return ResponseEntity.created(new URI("/api/test-many-to-ones/" + testManyToOne.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testManyToOne.getId().toString()))
            .body(testManyToOne);
    }

    /**
     * {@code PUT  /test-many-to-ones/:id} : Updates an existing testManyToOne.
     *
     * @param id the id of the testManyToOne to save.
     * @param testManyToOne the testManyToOne to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyToOne,
     * or with status {@code 400 (Bad Request)} if the testManyToOne is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testManyToOne couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestManyToOne> updateTestManyToOne(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyToOne testManyToOne
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestManyToOne : {}, {}", id, testManyToOne);
        if (testManyToOne.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyToOne.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyToOneRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testManyToOne = testManyToOneRepository.save(testManyToOne);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyToOne.getId().toString()))
            .body(testManyToOne);
    }

    /**
     * {@code PATCH  /test-many-to-ones/:id} : Partial updates given fields of an existing testManyToOne, field will ignore if it is null
     *
     * @param id the id of the testManyToOne to save.
     * @param testManyToOne the testManyToOne to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyToOne,
     * or with status {@code 400 (Bad Request)} if the testManyToOne is not valid,
     * or with status {@code 404 (Not Found)} if the testManyToOne is not found,
     * or with status {@code 500 (Internal Server Error)} if the testManyToOne couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestManyToOne> partialUpdateTestManyToOne(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyToOne testManyToOne
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestManyToOne : {}, {}", id, testManyToOne);
        if (testManyToOne.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyToOne.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyToOneRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestManyToOne> result = testManyToOneRepository.findById(testManyToOne.getId()).map(testManyToOneRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyToOne.getId().toString())
        );
    }

    /**
     * {@code GET  /test-many-to-ones} : get all the Test Many To Ones.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Many To Ones in body.
     */
    @GetMapping("")
    public List<TestManyToOne> getAllTestManyToOnes() {
        LOG.debug("REST request to get all TestManyToOnes");
        return testManyToOneRepository.findAll();
    }

    /**
     * {@code GET  /test-many-to-ones/:id} : get the "id" testManyToOne.
     *
     * @param id the id of the testManyToOne to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testManyToOne, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestManyToOne> getTestManyToOne(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestManyToOne : {}", id);
        Optional<TestManyToOne> testManyToOne = testManyToOneRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(testManyToOne);
    }

    /**
     * {@code DELETE  /test-many-to-ones/:id} : delete the "id" testManyToOne.
     *
     * @param id the id of the testManyToOne to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestManyToOne(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestManyToOne : {}", id);
        testManyToOneRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
