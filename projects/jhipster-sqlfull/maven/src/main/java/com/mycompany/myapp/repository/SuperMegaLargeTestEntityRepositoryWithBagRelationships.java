package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.SuperMegaLargeTestEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface SuperMegaLargeTestEntityRepositoryWithBagRelationships {
    Optional<SuperMegaLargeTestEntity> fetchBagRelationships(Optional<SuperMegaLargeTestEntity> superMegaLargeTestEntity);

    List<SuperMegaLargeTestEntity> fetchBagRelationships(List<SuperMegaLargeTestEntity> superMegaLargeTestEntities);

    Page<SuperMegaLargeTestEntity> fetchBagRelationships(Page<SuperMegaLargeTestEntity> superMegaLargeTestEntities);
}
