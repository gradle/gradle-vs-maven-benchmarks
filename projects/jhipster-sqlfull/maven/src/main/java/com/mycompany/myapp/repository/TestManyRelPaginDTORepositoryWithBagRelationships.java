package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestManyRelPaginDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestManyRelPaginDTORepositoryWithBagRelationships {
    Optional<TestManyRelPaginDTO> fetchBagRelationships(Optional<TestManyRelPaginDTO> testManyRelPaginDTO);

    List<TestManyRelPaginDTO> fetchBagRelationships(List<TestManyRelPaginDTO> testManyRelPaginDTOS);

    Page<TestManyRelPaginDTO> fetchBagRelationships(Page<TestManyRelPaginDTO> testManyRelPaginDTOS);
}
