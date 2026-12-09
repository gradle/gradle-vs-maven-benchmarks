package com.mycompany.myapp.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.boot.cache.autoconfigure.JCacheManagerCustomizer;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        var ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, com.mycompany.myapp.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, com.mycompany.myapp.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, com.mycompany.myapp.domain.User.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Authority.class.getName());
            createCache(cm, com.mycompany.myapp.domain.User.class.getName() + ".authorities");
            createCache(cm, com.mycompany.myapp.domain.Operation.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Operation.class.getName() + ".labels");
            createCache(cm, com.mycompany.myapp.domain.FieldTestEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestInfiniteScrollEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestMapstructAndServiceClassEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestPaginationEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestServiceClassAndJpaFilteringEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestServiceImplEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestCustomTableName.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestCustomTableName.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestCustomTableName.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestCustomTableName.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".testCustomTableNames");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".firstTestTwoRelationshipsSameEntities");
            createCache(cm, com.mycompany.myapp.domain.TestEntity.class.getName() + ".secondTestTwoRelationshipsSameEntities");
            createCache(cm, com.mycompany.myapp.domain.TestInfiniteScroll.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestInfiniteScroll.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestInfiniteScroll.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestInfiniteScroll.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestMapstruct.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestMapstruct.class.getName() + ".testMapstructOwnerManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestMapstruct.class.getName() + ".testMapstructBackManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestMapstruct.class.getName() + ".testMapstructBackManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestMapstruct.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestPagination.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestPagination.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestPagination.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestPagination.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestServiceClass.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestServiceClass.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestServiceClass.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestServiceClass.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestServiceImpl.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestServiceImpl.class.getName() + ".testManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestServiceImpl.class.getName() + ".testManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestServiceImpl.class.getName() + ".userManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestTwoRelationshipsSameEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestManyRelPaginDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestManyRelPaginDTO.class.getName() + ".backTestMapstructOwnerManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestManyRelPaginDTO.class.getName() + ".backTestMapstructOwnerManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.TestManyRelPaginDTO.class.getName() + ".backTestMapstructBackManyToManies");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testEntities");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testServiceClasses");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testServiceImpls");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testInfiniteScrolls");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testPaginations");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".testCustomTableNames");
            createCache(cm, com.mycompany.myapp.domain.TestManyToMany.class.getName() + ".superMegaLargeTestEntities");
            createCache(cm, com.mycompany.myapp.domain.TestManyToOne.class.getName());
            createCache(cm, com.mycompany.myapp.domain.TestOneToOne.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithServiceClassAndPagination.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithServiceImplAndPagination.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithServiceImplAndDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithPaginationAndDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithServiceClassPaginationAndDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.EntityWithServiceImplPaginationAndDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Division.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Division.class.getName() + ".divisionsPlaces");
            createCache(cm, com.mycompany.myapp.domain.Division.class.getName() + ".preferredPlaces");
            createCache(cm, com.mycompany.myapp.domain.Division.class.getName() + ".firstTestTwoRelationshipsSameEntities");
            createCache(cm, com.mycompany.myapp.domain.Division.class.getName() + ".secondTestTwoRelationshipsSameEntities");
            createCache(cm, com.mycompany.myapp.domain.Place.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Place.class.getName() + ".preferredDivisions");
            createCache(cm, com.mycompany.myapp.domain.SuperMegaLargeTestEntity.class.getName());
            createCache(cm, com.mycompany.myapp.domain.SuperMegaLargeTestEntity.class.getName() + ".superMegaLargeTestManyToOnes");
            createCache(cm, com.mycompany.myapp.domain.SuperMegaLargeTestEntity.class.getName() + ".superMegaLargeTestManyToManies");
            createCache(cm, com.mycompany.myapp.domain.SuperMegaLargeTestEntity.class.getName() + ".superMegaLargeUserManyToManies");
            createCache(cm, com.mycompany.myapp.domain.SuperMegaLargeTestEntity.class.getName() + ".superMegaLargeTestCustomTableNames");
            createCache(cm, com.mycompany.myapp.domain.MapsIdParentEntityWithoutDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.MapsIdChildEntityWithoutDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.MapsIdParentEntityWithDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.MapsIdChildEntityWithDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.MapsIdUserProfileWithDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.FieldTestEnumWithValue.class.getName());
            createCache(cm, com.mycompany.myapp.domain.BankAccount.class.getName());
            createCache(cm, com.mycompany.myapp.domain.BankAccount.class.getName() + ".operations");
            createCache(cm, com.mycompany.myapp.domain.Label.class.getName());
            createCache(cm, com.mycompany.myapp.domain.Label.class.getName() + ".operations");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringRelationship.class.getName());
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringRelationship.class.getName() + ".oneToManies");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringRelationship.class.getName() + ".requiredManyToManies");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringRelationship.class.getName() + ".manyToManies");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringOtherSide.class.getName());
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringOtherSide.class.getName() + ".requiredManyToManyOtherSides");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringOtherSide.class.getName() + ".manyToManyOtherSides");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringOtherSide.class.getName() + ".requiredManyToOneOtherSides");
            createCache(cm, com.mycompany.myapp.domain.JpaFilteringOtherSide.class.getName() + ".manyToOneOtherSides");
            createCache(cm, com.mycompany.myapp.domain.MapsIdGrandchildEntityWithDTO.class.getName());
            createCache(cm, com.mycompany.myapp.domain.MapsIdGrandchildEntityWithoutDTO.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }
}
