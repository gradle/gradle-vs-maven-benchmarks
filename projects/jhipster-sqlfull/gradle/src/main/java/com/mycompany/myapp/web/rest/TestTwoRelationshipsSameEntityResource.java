package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestTwoRelationshipsSameEntity;
import com.mycompany.myapp.repository.TestTwoRelationshipsSameEntityRepository;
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
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestTwoRelationshipsSameEntity}.
 */
@RestController
@RequestMapping("/api/test-two-relationships-same-entities")
@Transactional(rollbackFor = Exception.class)
public class TestTwoRelationshipsSameEntityResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestTwoRelationshipsSameEntityResource.class);

    private static final String ENTITY_NAME = "testTwoRelationshipsSameEntity";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestTwoRelationshipsSameEntityRepository testTwoRelationshipsSameEntityRepository;

    public TestTwoRelationshipsSameEntityResource(TestTwoRelationshipsSameEntityRepository testTwoRelationshipsSameEntityRepository) {
        this.testTwoRelationshipsSameEntityRepository = testTwoRelationshipsSameEntityRepository;
    }

    /**
     * {@code POST  /test-two-relationships-same-entities} : Create a new testTwoRelationshipsSameEntity.
     *
     * @param testTwoRelationshipsSameEntity the testTwoRelationshipsSameEntity to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testTwoRelationshipsSameEntity, or with status {@code 400 (Bad Request)} if the testTwoRelationshipsSameEntity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestTwoRelationshipsSameEntity> createTestTwoRelationshipsSameEntity(
        @Valid @RequestBody TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to save TestTwoRelationshipsSameEntity : {}", testTwoRelationshipsSameEntity);
        if (testTwoRelationshipsSameEntity.getId() != null) {
            throw new BadRequestAlertException("A new testTwoRelationshipsSameEntity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.save(testTwoRelationshipsSameEntity);
        return ResponseEntity.created(new URI("/api/test-two-relationships-same-entities/" + testTwoRelationshipsSameEntity.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testTwoRelationshipsSameEntity.getId().toString())
            )
            .body(testTwoRelationshipsSameEntity);
    }

    /**
     * {@code PUT  /test-two-relationships-same-entities/:id} : Updates an existing testTwoRelationshipsSameEntity.
     *
     * @param id the id of the testTwoRelationshipsSameEntity to save.
     * @param testTwoRelationshipsSameEntity the testTwoRelationshipsSameEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testTwoRelationshipsSameEntity,
     * or with status {@code 400 (Bad Request)} if the testTwoRelationshipsSameEntity is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testTwoRelationshipsSameEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestTwoRelationshipsSameEntity> updateTestTwoRelationshipsSameEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestTwoRelationshipsSameEntity : {}, {}", id, testTwoRelationshipsSameEntity);
        if (testTwoRelationshipsSameEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testTwoRelationshipsSameEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testTwoRelationshipsSameEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.save(testTwoRelationshipsSameEntity);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testTwoRelationshipsSameEntity.getId().toString())
            )
            .body(testTwoRelationshipsSameEntity);
    }

    /**
     * {@code PATCH  /test-two-relationships-same-entities/:id} : Partial updates given fields of an existing testTwoRelationshipsSameEntity, field will ignore if it is null
     *
     * @param id the id of the testTwoRelationshipsSameEntity to save.
     * @param testTwoRelationshipsSameEntity the testTwoRelationshipsSameEntity to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testTwoRelationshipsSameEntity,
     * or with status {@code 400 (Bad Request)} if the testTwoRelationshipsSameEntity is not valid,
     * or with status {@code 404 (Not Found)} if the testTwoRelationshipsSameEntity is not found,
     * or with status {@code 500 (Internal Server Error)} if the testTwoRelationshipsSameEntity couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestTwoRelationshipsSameEntity> partialUpdateTestTwoRelationshipsSameEntity(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestTwoRelationshipsSameEntity : {}, {}", id, testTwoRelationshipsSameEntity);
        if (testTwoRelationshipsSameEntity.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testTwoRelationshipsSameEntity.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testTwoRelationshipsSameEntityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestTwoRelationshipsSameEntity> result = testTwoRelationshipsSameEntityRepository
            .findById(testTwoRelationshipsSameEntity.getId())
            .map(testTwoRelationshipsSameEntityRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testTwoRelationshipsSameEntity.getId().toString())
        );
    }

    /**
     * {@code GET  /test-two-relationships-same-entities} : get all the Test Two Relationships Same Entities.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Two Relationships Same Entities in body.
     */
    @GetMapping("")
    public List<TestTwoRelationshipsSameEntity> getAllTestTwoRelationshipsSameEntities() {
        LOG.debug("REST request to get all TestTwoRelationshipsSameEntities");
        return testTwoRelationshipsSameEntityRepository.findAll();
    }

    /**
     * {@code GET  /test-two-relationships-same-entities/:id} : get the "id" testTwoRelationshipsSameEntity.
     *
     * @param id the id of the testTwoRelationshipsSameEntity to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testTwoRelationshipsSameEntity, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestTwoRelationshipsSameEntity> getTestTwoRelationshipsSameEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestTwoRelationshipsSameEntity : {}", id);
        Optional<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntity = testTwoRelationshipsSameEntityRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(testTwoRelationshipsSameEntity);
    }

    /**
     * {@code DELETE  /test-two-relationships-same-entities/:id} : delete the "id" testTwoRelationshipsSameEntity.
     *
     * @param id the id of the testTwoRelationshipsSameEntity to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestTwoRelationshipsSameEntity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestTwoRelationshipsSameEntity : {}", id);
        testTwoRelationshipsSameEntityRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
