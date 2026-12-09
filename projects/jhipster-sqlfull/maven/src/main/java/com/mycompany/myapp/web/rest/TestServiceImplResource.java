package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestServiceImpl;
import com.mycompany.myapp.repository.TestServiceImplRepository;
import com.mycompany.myapp.service.TestServiceImplQueryService;
import com.mycompany.myapp.service.TestServiceImplService;
import com.mycompany.myapp.service.criteria.TestServiceImplCriteria;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TestServiceImpl}.
 */
@RestController
@RequestMapping("/api/test-service-impls")
public class TestServiceImplResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestServiceImplResource.class);

    private static final String ENTITY_NAME = "testServiceImpl";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestServiceImplService testServiceImplService;

    private final TestServiceImplRepository testServiceImplRepository;

    private final TestServiceImplQueryService testServiceImplQueryService;

    public TestServiceImplResource(
        TestServiceImplService testServiceImplService,
        TestServiceImplRepository testServiceImplRepository,
        TestServiceImplQueryService testServiceImplQueryService
    ) {
        this.testServiceImplService = testServiceImplService;
        this.testServiceImplRepository = testServiceImplRepository;
        this.testServiceImplQueryService = testServiceImplQueryService;
    }

    /**
     * {@code POST  /test-service-impls} : Create a new testServiceImpl.
     *
     * @param testServiceImpl the testServiceImpl to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testServiceImpl, or with status {@code 400 (Bad Request)} if the testServiceImpl already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestServiceImpl> createTestServiceImpl(@RequestBody TestServiceImpl testServiceImpl) throws URISyntaxException {
        LOG.debug("REST request to save TestServiceImpl : {}", testServiceImpl);
        if (testServiceImpl.getId() != null) {
            throw new BadRequestAlertException("A new testServiceImpl cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testServiceImpl = testServiceImplService.save(testServiceImpl);
        return ResponseEntity.created(new URI("/api/test-service-impls/" + testServiceImpl.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testServiceImpl.getId().toString()))
            .body(testServiceImpl);
    }

    /**
     * {@code PUT  /test-service-impls/:id} : Updates an existing testServiceImpl.
     *
     * @param id the id of the testServiceImpl to save.
     * @param testServiceImpl the testServiceImpl to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testServiceImpl,
     * or with status {@code 400 (Bad Request)} if the testServiceImpl is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testServiceImpl couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestServiceImpl> updateTestServiceImpl(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestServiceImpl testServiceImpl
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestServiceImpl : {}, {}", id, testServiceImpl);
        if (testServiceImpl.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testServiceImpl.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testServiceImplRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testServiceImpl = testServiceImplService.update(testServiceImpl);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testServiceImpl.getId().toString()))
            .body(testServiceImpl);
    }

    /**
     * {@code PATCH  /test-service-impls/:id} : Partial updates given fields of an existing testServiceImpl, field will ignore if it is null
     *
     * @param id the id of the testServiceImpl to save.
     * @param testServiceImpl the testServiceImpl to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testServiceImpl,
     * or with status {@code 400 (Bad Request)} if the testServiceImpl is not valid,
     * or with status {@code 404 (Not Found)} if the testServiceImpl is not found,
     * or with status {@code 500 (Internal Server Error)} if the testServiceImpl couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestServiceImpl> partialUpdateTestServiceImpl(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestServiceImpl testServiceImpl
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestServiceImpl : {}, {}", id, testServiceImpl);
        if (testServiceImpl.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testServiceImpl.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testServiceImplRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestServiceImpl> result = testServiceImplService.partialUpdate(testServiceImpl);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testServiceImpl.getId().toString())
        );
    }

    /**
     * {@code GET  /test-service-impls} : get all the Test Service Impls.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Service Impls in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TestServiceImpl>> getAllTestServiceImpls(TestServiceImplCriteria criteria) {
        LOG.debug("REST request to get TestServiceImpls by criteria: {}", criteria);

        List<TestServiceImpl> entityList = testServiceImplQueryService.findByCriteria(criteria);
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /test-service-impls/count} : count all the testServiceImpls.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTestServiceImpls(TestServiceImplCriteria criteria) {
        LOG.debug("REST request to count TestServiceImpls by criteria: {}", criteria);
        return ResponseEntity.ok().body(testServiceImplQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /test-service-impls/:id} : get the "id" testServiceImpl.
     *
     * @param id the id of the testServiceImpl to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testServiceImpl, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestServiceImpl> getTestServiceImpl(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestServiceImpl : {}", id);
        Optional<TestServiceImpl> testServiceImpl = testServiceImplService.findOne(id);
        return ResponseUtil.wrapOrNotFound(testServiceImpl);
    }

    /**
     * {@code DELETE  /test-service-impls/:id} : delete the "id" testServiceImpl.
     *
     * @param id the id of the testServiceImpl to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestServiceImpl(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestServiceImpl : {}", id);
        testServiceImplService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
