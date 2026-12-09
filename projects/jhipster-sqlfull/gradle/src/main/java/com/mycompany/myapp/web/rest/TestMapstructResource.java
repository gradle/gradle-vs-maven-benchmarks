package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.TestMapstruct;
import com.mycompany.myapp.repository.TestMapstructRepository;
import com.mycompany.myapp.service.dto.TestMapstructDTO;
import com.mycompany.myapp.service.mapper.TestMapstructMapper;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TestMapstruct}.
 */
@RestController
@RequestMapping("/api/test-mapstructs")
@Transactional(rollbackFor = Exception.class)
public class TestMapstructResource {

    private static final Logger LOG = LoggerFactory.getLogger(TestMapstructResource.class);

    private static final String ENTITY_NAME = "testMapstruct";

    @Value("${jhipster.clientApp.name:jhipster}")
    private String applicationName;

    private final TestMapstructRepository testMapstructRepository;

    private final TestMapstructMapper testMapstructMapper;

    public TestMapstructResource(TestMapstructRepository testMapstructRepository, TestMapstructMapper testMapstructMapper) {
        this.testMapstructRepository = testMapstructRepository;
        this.testMapstructMapper = testMapstructMapper;
    }

    /**
     * {@code POST  /test-mapstructs} : Create a new testMapstruct.
     *
     * @param testMapstructDTO the testMapstructDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testMapstructDTO, or with status {@code 400 (Bad Request)} if the testMapstruct already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TestMapstructDTO> createTestMapstruct(@RequestBody TestMapstructDTO testMapstructDTO) throws URISyntaxException {
        LOG.debug("REST request to save TestMapstruct : {}", testMapstructDTO);
        if (testMapstructDTO.getId() != null) {
            throw new BadRequestAlertException("A new testMapstruct cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TestMapstruct testMapstruct = testMapstructMapper.toEntity(testMapstructDTO);
        testMapstruct = testMapstructRepository.save(testMapstruct);
        testMapstructDTO = testMapstructMapper.toDto(testMapstruct);
        return ResponseEntity.created(new URI("/api/test-mapstructs/" + testMapstructDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, testMapstructDTO.getId().toString()))
            .body(testMapstructDTO);
    }

    /**
     * {@code PUT  /test-mapstructs/:id} : Updates an existing testMapstruct.
     *
     * @param id the id of the testMapstructDTO to save.
     * @param testMapstructDTO the testMapstructDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testMapstructDTO,
     * or with status {@code 400 (Bad Request)} if the testMapstructDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testMapstructDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TestMapstructDTO> updateTestMapstruct(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestMapstructDTO testMapstructDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TestMapstruct : {}, {}", id, testMapstructDTO);
        if (testMapstructDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testMapstructDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testMapstructRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TestMapstruct testMapstruct = testMapstructMapper.toEntity(testMapstructDTO);
        testMapstruct = testMapstructRepository.save(testMapstruct);
        testMapstructDTO = testMapstructMapper.toDto(testMapstruct);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testMapstructDTO.getId().toString()))
            .body(testMapstructDTO);
    }

    /**
     * {@code PATCH  /test-mapstructs/:id} : Partial updates given fields of an existing testMapstruct, field will ignore if it is null
     *
     * @param id the id of the testMapstructDTO to save.
     * @param testMapstructDTO the testMapstructDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testMapstructDTO,
     * or with status {@code 400 (Bad Request)} if the testMapstructDTO is not valid,
     * or with status {@code 404 (Not Found)} if the testMapstructDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the testMapstructDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TestMapstructDTO> partialUpdateTestMapstruct(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TestMapstructDTO testMapstructDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TestMapstruct : {}, {}", id, testMapstructDTO);
        if (testMapstructDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testMapstructDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testMapstructRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestMapstructDTO> result = testMapstructRepository
            .findById(testMapstructDTO.getId())
            .map(existingTestMapstruct -> {
                testMapstructMapper.partialUpdate(existingTestMapstruct, testMapstructDTO);

                return existingTestMapstruct;
            })
            .map(testMapstructRepository::save)
            .map(testMapstructMapper::toDto);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testMapstructDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /test-mapstructs} : get all the Test Mapstructs.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Test Mapstructs in body.
     */
    @GetMapping("")
    public List<TestMapstructDTO> getAllTestMapstructs(
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("testmapstructbackonetoone-is-null".equals(filter)) {
            LOG.debug("REST request to get all TestMapstructs where testMapstructBackOneToOne is null");
            return StreamSupport.stream(testMapstructRepository.findAll().spliterator(), false)
                .filter(testMapstruct -> testMapstruct.getTestMapstructBackOneToOne() == null)
                .map(testMapstructMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
        }
        LOG.debug("REST request to get all TestMapstructs");
        List<TestMapstruct> testMapstructs = testMapstructRepository.findAll();
        return testMapstructMapper.toDto(testMapstructs);
    }

    /**
     * {@code GET  /test-mapstructs/:id} : get the "id" testMapstruct.
     *
     * @param id the id of the testMapstructDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testMapstructDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TestMapstructDTO> getTestMapstruct(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TestMapstruct : {}", id);
        Optional<TestMapstructDTO> testMapstructDTO = testMapstructRepository
            .findOneWithEagerRelationships(id)
            .map(testMapstructMapper::toDto);
        return ResponseUtil.wrapOrNotFound(testMapstructDTO);
    }

    /**
     * {@code DELETE  /test-mapstructs/:id} : delete the "id" testMapstruct.
     *
     * @param id the id of the testMapstructDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestMapstruct(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TestMapstruct : {}", id);
        testMapstructRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
