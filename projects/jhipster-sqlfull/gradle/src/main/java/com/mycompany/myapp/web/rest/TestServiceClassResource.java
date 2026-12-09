package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestServiceClass;
import com.mycompany.myapp.repository.TestServiceClassRepository;
import com.mycompany.myapp.service.TestServiceClassQueryService;
import com.mycompany.myapp.service.TestServiceClassService;
import com.mycompany.myapp.service.criteria.TestServiceClassCriteria;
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
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestServiceClass}.
 */
@RestController
@RequestMapping("/api/test-service-classes")
public class TestServiceClassResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceClassResource.class);

    private static final String ENTITY_NAME = "testServiceClass";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestServiceClassService testServiceClassService;

    private final TestServiceClassRepository testServiceClassRepository;

    private final TestServiceClassQueryService testServiceClassQueryService;

    public TestServiceClassResource(
        TestServiceClassService testServiceClassService,
        TestServiceClassRepository testServiceClassRepository,
        TestServiceClassQueryService testServiceClassQueryService
    ) {
        this.testServiceClassService = testServiceClassService;
        this.testServiceClassRepository = testServiceClassRepository;
        this.testServiceClassQueryService = testServiceClassQueryService;
    }

    /**
     * {@code POST  /test-service-classes} : Create a new testServiceClass.
     *
     * @param testServiceClass the testServiceClass to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testServiceClass, or with status {@code 400 (Bad Request)} if the testServiceClass already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestServiceClass> createTestServiceClass(@RequestBody TestServiceClass testServiceClass)
        throws URISyntaxException {
        LOG.debug("REST request to save TestServiceClass : {}", testServiceClass);
        if (testServiceClass.getId() != null) {
            throw new BadRequestAlertException("A new testServiceClass cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testServiceClass = testServiceClassService.save(testServiceClass);
        return ResponseEntity.created(new URI("/api/test-service-classes/" + testServiceClass.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testServiceClass.getId().toString()))
            .body(testServiceClass);
    }

    /**
     * {@code PUT  /test-service-classes/:id} : Updates an existing testServiceClass.
     *
     * @param id the id of the testServiceClass to save.
     * @param testServiceClass the testServiceClass to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testServiceClass,
     * or with status {@code 400 (Bad Request)} if the testServiceClass is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testServiceClass couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestServiceClass> updateTestServiceClass(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestServiceClass testServiceClass
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestServiceClass : {}, {}", id, testServiceClass);
        if (testServiceClass.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testServiceClass.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testServiceClassRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testServiceClass = testServiceClassService.update(testServiceClass);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testServiceClass.getId().toString()))
            .body(testServiceClass);
    }

    /**
     * {@code PATCH  /test-service-classes/:id} : Partial updates given fields of an existing testServiceClass, field will ignore if it is null
     *
     * @param id the id of the testServiceClass to save.
     * @param testServiceClass the testServiceClass to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testServiceClass,
     * or with status {@code 400 (Bad Request)} if the testServiceClass is not valid,
     * or with status {@code 404 (Not Found)} if the testServiceClass is not found,
     * or with status {@code 500 (Internal Server Error)} if the testServiceClass couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestServiceClass> partialUpdateTestServiceClass(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestServiceClass testServiceClass
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestServiceClass : {}, {}", id, testServiceClass);
        if (testServiceClass.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testServiceClass.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testServiceClassRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestServiceClass> result = testServiceClassService.partialUpdate(testServiceClass);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testServiceClass.getId().toString())
        );
    }

    /**
     * {@code GET  /test-service-classes} : get all the Test Service Classes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Service Classes in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TestServiceClass>> getAllTestServiceClasses(TestServiceClassCriteria criteria) {
        LOG.debug("REST request to get TestServiceClasses by criteria: {}", criteria);

        List<TestServiceClass> entityList = testServiceClassQueryService.findByCriteria(criteria);
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /test-service-classes/count} : count all the testServiceClasses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTestServiceClasses(TestServiceClassCriteria criteria) {
        LOG.debug("REST request to count TestServiceClasses by criteria: {}", criteria);
        return ResponseEntity.ok().body(testServiceClassQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /test-service-classes/:id} : get the "id" testServiceClass.
     *
     * @param id the id of the testServiceClass to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testServiceClass, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestServiceClass> getTestServiceClass(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestServiceClass : {}", id);
        Optional<TestServiceClass> testServiceClass = testServiceClassService.findOne(id);
        return ResponseUtil.wrapOrNotFound(testServiceClass);
    }

    /**
     * {@code DELETE  /test-service-classes/:id} : delete the "id" testServiceClass.
     *
     * @param id the id of the testServiceClass to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestServiceClass(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestServiceClass : {}", id);
        testServiceClassService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
