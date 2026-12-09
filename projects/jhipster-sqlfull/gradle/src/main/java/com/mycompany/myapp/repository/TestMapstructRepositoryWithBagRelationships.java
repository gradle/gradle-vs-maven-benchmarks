package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestMapstruct;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestMapstructRepositoryWithBagRelationships {
    Optional<TestMapstruct> fetchBagRelationships(Optional<TestMapstruct> testMapstruct);

    List<TestMapstruct> fetchBagRelationships(List<TestMapstruct> testMapstructs);

    Page<TestMapstruct> fetchBagRelationships(Page<TestMapstruct> testMapstructs);
}
