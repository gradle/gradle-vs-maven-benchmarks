package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.SuperMegaLargeTestEntityTestSamples.*;
import static com.mycompany.myapp.domain.TestCustomTableNameTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToManyTestSamples.*;
import static com.mycompany.myapp.domain.TestManyToOneTestSamples.*;
import static com.mycompany.myapp.domain.TestOneToOneTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SuperMegaLargeTestEntityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SuperMegaLargeTestEntity.class);
        SuperMegaLargeTestEntity superMegaLargeTestEntity1 = getSuperMegaLargeTestEntitySample1();
        SuperMegaLargeTestEntity superMegaLargeTestEntity2 = new SuperMegaLargeTestEntity();
        assertThat(superMegaLargeTestEntity1).isNotEqualTo(superMegaLargeTestEntity2);

        superMegaLargeTestEntity2.setId(superMegaLargeTestEntity1.getId());
        assertThat(superMegaLargeTestEntity1).isEqualTo(superMegaLargeTestEntity2);

        superMegaLargeTestEntity2 = getSuperMegaLargeTestEntitySample2();
        assertThat(superMegaLargeTestEntity1).isNotEqualTo(superMegaLargeTestEntity2);
    }

    @Test
    void superMegaLargeTestManyToOneTest() {
        SuperMegaLargeTestEntity superMegaLargeTestEntity = getSuperMegaLargeTestEntityRandomSampleGenerator();
        TestManyToOne testManyToOneBack = getTestManyToOneRandomSampleGenerator();

        superMegaLargeTestEntity.addSuperMegaLargeTestManyToOne(testManyToOneBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntity);

        superMegaLargeTestEntity.removeSuperMegaLargeTestManyToOne(testManyToOneBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getSuperMegaLargeTestEntity()).isNull();

        superMegaLargeTestEntity.superMegaLargeTestManyToOnes(new HashSet<>(Set.of(testManyToOneBack)));
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToOnes()).containsOnly(testManyToOneBack);
        assertThat(testManyToOneBack.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntity);

        superMegaLargeTestEntity.setSuperMegaLargeTestManyToOnes(new HashSet<>());
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToOnes()).doesNotContain(testManyToOneBack);
        assertThat(testManyToOneBack.getSuperMegaLargeTestEntity()).isNull();
    }

    @Test
    void superMegaLargeTestManyToManyTest() {
        SuperMegaLargeTestEntity superMegaLargeTestEntity = getSuperMegaLargeTestEntityRandomSampleGenerator();
        TestManyToMany testManyToManyBack = getTestManyToManyRandomSampleGenerator();

        superMegaLargeTestEntity.addSuperMegaLargeTestManyToMany(testManyToManyBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getSuperMegaLargeTestEntities()).containsOnly(superMegaLargeTestEntity);

        superMegaLargeTestEntity.removeSuperMegaLargeTestManyToMany(testManyToManyBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getSuperMegaLargeTestEntities()).doesNotContain(superMegaLargeTestEntity);

        superMegaLargeTestEntity.superMegaLargeTestManyToManies(new HashSet<>(Set.of(testManyToManyBack)));
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToManies()).containsOnly(testManyToManyBack);
        assertThat(testManyToManyBack.getSuperMegaLargeTestEntities()).containsOnly(superMegaLargeTestEntity);

        superMegaLargeTestEntity.setSuperMegaLargeTestManyToManies(new HashSet<>());
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestManyToManies()).doesNotContain(testManyToManyBack);
        assertThat(testManyToManyBack.getSuperMegaLargeTestEntities()).doesNotContain(superMegaLargeTestEntity);
    }

    @Test
    void superMegaLargeTestOneToOneTest() {
        SuperMegaLargeTestEntity superMegaLargeTestEntity = getSuperMegaLargeTestEntityRandomSampleGenerator();
        TestOneToOne testOneToOneBack = getTestOneToOneRandomSampleGenerator();

        superMegaLargeTestEntity.setSuperMegaLargeTestOneToOne(testOneToOneBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestOneToOne()).isEqualTo(testOneToOneBack);
        assertThat(testOneToOneBack.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntity);

        superMegaLargeTestEntity.superMegaLargeTestOneToOne(null);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestOneToOne()).isNull();
        assertThat(testOneToOneBack.getSuperMegaLargeTestEntity()).isNull();
    }

    @Test
    void superMegaLargeTestCustomTableNameTest() {
        SuperMegaLargeTestEntity superMegaLargeTestEntity = getSuperMegaLargeTestEntityRandomSampleGenerator();
        TestCustomTableName testCustomTableNameBack = getTestCustomTableNameRandomSampleGenerator();

        superMegaLargeTestEntity.addSuperMegaLargeTestCustomTableName(testCustomTableNameBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestCustomTableNames()).containsOnly(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntity);

        superMegaLargeTestEntity.removeSuperMegaLargeTestCustomTableName(testCustomTableNameBack);
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestCustomTableNames()).doesNotContain(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getSuperMegaLargeTestEntity()).isNull();

        superMegaLargeTestEntity.superMegaLargeTestCustomTableNames(new HashSet<>(Set.of(testCustomTableNameBack)));
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestCustomTableNames()).containsOnly(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getSuperMegaLargeTestEntity()).isEqualTo(superMegaLargeTestEntity);

        superMegaLargeTestEntity.setSuperMegaLargeTestCustomTableNames(new HashSet<>());
        assertThat(superMegaLargeTestEntity.getSuperMegaLargeTestCustomTableNames()).doesNotContain(testCustomTableNameBack);
        assertThat(testCustomTableNameBack.getSuperMegaLargeTestEntity()).isNull();
    }
}
