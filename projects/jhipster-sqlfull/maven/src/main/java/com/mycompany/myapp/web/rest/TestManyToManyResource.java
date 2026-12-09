package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestManyToMany;
import com.mycompany.myapp.repository.TestManyToManyRepository;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TestManyToMany}.
 */
@RestController
@RequestMapping("/api/test-many-to-manies")
@Transactional(rollbackFor = Exception.class)
public class TestManyToManyResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestManyToManyResource.class);

    private static final String ENTITY_NAME = "testManyToMany";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestManyToManyRepository testManyToManyRepository;

    public TestManyToManyResource(TestManyToManyRepository testManyToManyRepository) {
        this.testManyToManyRepository = testManyToManyRepository;
    }

    /**
     * {@code POST  /test-many-to-manies} : Create a new testManyToMany.
     *
     * @param testManyToMany the testManyToMany to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testManyToMany, or with status {@code 400 (Bad Request)} if the testManyToMany already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestManyToMany> createTestManyToMany(@RequestBody TestManyToMany testManyToMany) throws URISyntaxException {
        LOG.debug("REST request to save TestManyToMany : {}", testManyToMany);
        if (testManyToMany.getId() != null) {
            throw new BadRequestAlertException("A new testManyToMany cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testManyToMany = testManyToManyRepository.save(testManyToMany);
        return ResponseEntity.created(new URI("/api/test-many-to-manies/" + testManyToMany.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testManyToMany.getId().toString()))
            .body(testManyToMany);
    }

    /**
     * {@code PUT  /test-many-to-manies/:id} : Updates an existing testManyToMany.
     *
     * @param id the id of the testManyToMany to save.
     * @param testManyToMany the testManyToMany to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyToMany,
     * or with status {@code 400 (Bad Request)} if the testManyToMany is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testManyToMany couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestManyToMany> updateTestManyToMany(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyToMany testManyToMany
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestManyToMany : {}, {}", id, testManyToMany);
        if (testManyToMany.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyToMany.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyToManyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testManyToMany = testManyToManyRepository.save(testManyToMany);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyToMany.getId().toString()))
            .body(testManyToMany);
    }

    /**
     * {@code PATCH  /test-many-to-manies/:id} : Partial updates given fields of an existing testManyToMany, field will ignore if it is null
     *
     * @param id the id of the testManyToMany to save.
     * @param testManyToMany the testManyToMany to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testManyToMany,
     * or with status {@code 400 (Bad Request)} if the testManyToMany is not valid,
     * or with status {@code 404 (Not Found)} if the testManyToMany is not found,
     * or with status {@code 500 (Internal Server Error)} if the testManyToMany couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestManyToMany> partialUpdateTestManyToMany(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestManyToMany testManyToMany
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestManyToMany : {}, {}", id, testManyToMany);
        if (testManyToMany.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testManyToMany.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testManyToManyRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestManyToMany> result = testManyToManyRepository.findById(testManyToMany.getId()).map(testManyToManyRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testManyToMany.getId().toString())
        );
    }

    /**
     * {@code GET  /test-many-to-manies} : get all the Test Many To Manies.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Many To Manies in body.
     */
    @GetMapping("")
    public List<TestManyToMany> getAllTestManyToManies(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all TestManyToManies");
        if (eagerload) {
            return testManyToManyRepository.findAllWithEagerRelationships();
        } else {
            return testManyToManyRepository.findAll();
        }
    }

    /**
     * {@code GET  /test-many-to-manies/:id} : get the "id" testManyToMany.
     *
     * @param id the id of the testManyToMany to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testManyToMany, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestManyToMany> getTestManyToMany(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestManyToMany : {}", id);
        Optional<TestManyToMany> testManyToMany = testManyToManyRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(testManyToMany);
    }

    /**
     * {@code DELETE  /test-many-to-manies/:id} : delete the "id" testManyToMany.
     *
     * @param id the id of the testManyToMany to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestManyToMany(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestManyToMany : {}", id);
        testManyToManyRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
