package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestCustomTableName;
import com.mycompany.myapp.repository.TestCustomTableNameRepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.TestCustomTableName}.
 */
@RestController
@RequestMapping("/api/test-custom-table-names")
@Transactional(rollbackFor = Exception.class)
public class TestCustomTableNameResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestCustomTableNameResource.class);

    private static final String ENTITY_NAME = "testCustomTableName";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestCustomTableNameRepository testCustomTableNameRepository;

    public TestCustomTableNameResource(TestCustomTableNameRepository testCustomTableNameRepository) {
        this.testCustomTableNameRepository = testCustomTableNameRepository;
    }

    /**
     * {@code POST  /test-custom-table-names} : Create a new testCustomTableName.
     *
     * @param testCustomTableName the testCustomTableName to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testCustomTableName, or with status {@code 400 (Bad Request)} if the testCustomTableName already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestCustomTableName> createTestCustomTableName(@Valid @RequestBody TestCustomTableName testCustomTableName)
        throws URISyntaxException {
        LOG.debug("REST request to save TestCustomTableName : {}", testCustomTableName);
        if (testCustomTableName.getId() != null) {
            throw new BadRequestAlertException("A new testCustomTableName cannot already have an ID", ENTITY_NAME, "idexists");
        }
        testCustomTableName = testCustomTableNameRepository.save(testCustomTableName);
        return ResponseEntity.created(new URI("/api/test-custom-table-names/" + testCustomTableName.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testCustomTableName.getId().toString()))
            .body(testCustomTableName);
    }

    /**
     * {@code PUT  /test-custom-table-names/:id} : Updates an existing testCustomTableName.
     *
     * @param id the id of the testCustomTableName to save.
     * @param testCustomTableName the testCustomTableName to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testCustomTableName,
     * or with status {@code 400 (Bad Request)} if the testCustomTableName is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testCustomTableName couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestCustomTableName> updateTestCustomTableName(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TestCustomTableName testCustomTableName
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestCustomTableName : {}, {}", id, testCustomTableName);
        if (testCustomTableName.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testCustomTableName.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testCustomTableNameRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        testCustomTableName = testCustomTableNameRepository.save(testCustomTableName);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testCustomTableName.getId().toString()))
            .body(testCustomTableName);
    }

    /**
     * {@code PATCH  /test-custom-table-names/:id} : Partial updates given fields of an existing testCustomTableName, field will ignore if it is null
     *
     * @param id the id of the testCustomTableName to save.
     * @param testCustomTableName the testCustomTableName to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testCustomTableName,
     * or with status {@code 400 (Bad Request)} if the testCustomTableName is not valid,
     * or with status {@code 404 (Not Found)} if the testCustomTableName is not found,
     * or with status {@code 500 (Internal Server Error)} if the testCustomTableName couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestCustomTableName> partialUpdateTestCustomTableName(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TestCustomTableName testCustomTableName
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestCustomTableName : {}, {}", id, testCustomTableName);
        if (testCustomTableName.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testCustomTableName.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testCustomTableNameRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestCustomTableName> result = testCustomTableNameRepository
            .findById(testCustomTableName.getId())
            .map(testCustomTableNameRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testCustomTableName.getId().toString())
        );
    }

    /**
     * {@code GET  /test-custom-table-names} : get all the Test Custom Table Names.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Custom Table Names in body.
     */
    @GetMapping("")
    public List<TestCustomTableName> getAllTestCustomTableNames(
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("testonetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all TestCustomTableNames where testOneToOne is null");
            return StreamSupport.stream(testCustomTableNameRepository.findAll().spliterator(), false)
                .filter(testCustomTableName -> testCustomTableName.getTestOneToOne() == null)
                .toList();
        }
        LOG.debug("REST request to get all TestCustomTableNames");
        if (eagerload) {
            return testCustomTableNameRepository.findAllWithEagerRelationships();
        } else {
            return testCustomTableNameRepository.findAll();
        }
    }

    /**
     * {@code GET  /test-custom-table-names/:id} : get the "id" testCustomTableName.
     *
     * @param id the id of the testCustomTableName to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testCustomTableName, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestCustomTableName> getTestCustomTableName(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestCustomTableName : {}", id);
        Optional<TestCustomTableName> testCustomTableName = testCustomTableNameRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(testCustomTableName);
    }

    /**
     * {@code DELETE  /test-custom-table-names/:id} : delete the "id" testCustomTableName.
     *
     * @param id the id of the testCustomTableName to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestCustomTableName(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestCustomTableName : {}", id);
        testCustomTableNameRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
