package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TestCustomTableName;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TestCustomTableNameRepositoryWithBagRelationships {
    Optional<TestCustomTableName> fetchBagRelationships(Optional<TestCustomTableName> testCustomTableName);

    List<TestCustomTableName> fetchBagRelationships(List<TestCustomTableName> testCustomTableNames);

    Page<TestCustomTableName> fetchBagRelationships(Page<TestCustomTableName> testCustomTableNames);
}
