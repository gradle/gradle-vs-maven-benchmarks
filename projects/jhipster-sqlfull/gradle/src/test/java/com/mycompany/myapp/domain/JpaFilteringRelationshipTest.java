package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.JpaFilteringOtherSideTestSamples.*;
import static com.mycompany.myapp.domain.JpaFilteringRelationshipTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class JpaFilteringRelationshipTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(JpaFilteringRelationship.class);
        JpaFilteringRelationship jpaFilteringRelationship1 = getJpaFilteringRelationshipSample1();
        JpaFilteringRelationship jpaFilteringRelationship2 = new JpaFilteringRelationship();
        assertThat(jpaFilteringRelationship1).isNotEqualTo(jpaFilteringRelationship2);

        jpaFilteringRelationship2.setId(jpaFilteringRelationship1.getId());
        assertThat(jpaFilteringRelationship1).isEqualTo(jpaFilteringRelationship2);

        jpaFilteringRelationship2 = getJpaFilteringRelationshipSample2();
        assertThat(jpaFilteringRelationship1).isNotEqualTo(jpaFilteringRelationship2);
    }

    @Test
    void requiredOneToOneTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.setRequiredOneToOne(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getRequiredOneToOne()).isEqualTo(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.requiredOneToOne(null);
        assertThat(jpaFilteringRelationship.getRequiredOneToOne()).isNull();
    }

    @Test
    void oneToOneTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.setOneToOne(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getOneToOne()).isEqualTo(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.oneToOne(null);
        assertThat(jpaFilteringRelationship.getOneToOne()).isNull();
    }

    @Test
    void oneToManyTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.addOneToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getOneToManies()).containsOnly(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringOtherSideBack.getOneToManyOtherSide()).isEqualTo(jpaFilteringRelationship);

        jpaFilteringRelationship.removeOneToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getOneToManies()).doesNotContain(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringOtherSideBack.getOneToManyOtherSide()).isNull();

        jpaFilteringRelationship.oneToManies(new HashSet<>(Set.of(jpaFilteringOtherSideBack)));
        assertThat(jpaFilteringRelationship.getOneToManies()).containsOnly(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringOtherSideBack.getOneToManyOtherSide()).isEqualTo(jpaFilteringRelationship);

        jpaFilteringRelationship.setOneToManies(new HashSet<>());
        assertThat(jpaFilteringRelationship.getOneToManies()).doesNotContain(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringOtherSideBack.getOneToManyOtherSide()).isNull();
    }

    @Test
    void requiredManyToOneTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.setRequiredManyToOne(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getRequiredManyToOne()).isEqualTo(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.requiredManyToOne(null);
        assertThat(jpaFilteringRelationship.getRequiredManyToOne()).isNull();
    }

    @Test
    void manyToOneTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.setManyToOne(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getManyToOne()).isEqualTo(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.manyToOne(null);
        assertThat(jpaFilteringRelationship.getManyToOne()).isNull();
    }

    @Test
    void requiredManyToManyTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.addRequiredManyToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getRequiredManyToManies()).containsOnly(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.removeRequiredManyToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getRequiredManyToManies()).doesNotContain(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.requiredManyToManies(new HashSet<>(Set.of(jpaFilteringOtherSideBack)));
        assertThat(jpaFilteringRelationship.getRequiredManyToManies()).containsOnly(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.setRequiredManyToManies(new HashSet<>());
        assertThat(jpaFilteringRelationship.getRequiredManyToManies()).doesNotContain(jpaFilteringOtherSideBack);
    }

    @Test
    void manyToManyTest() {
        JpaFilteringRelationship jpaFilteringRelationship = getJpaFilteringRelationshipRandomSampleGenerator();
        JpaFilteringOtherSide jpaFilteringOtherSideBack = getJpaFilteringOtherSideRandomSampleGenerator();

        jpaFilteringRelationship.addManyToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getManyToManies()).containsOnly(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.removeManyToMany(jpaFilteringOtherSideBack);
        assertThat(jpaFilteringRelationship.getManyToManies()).doesNotContain(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.manyToManies(new HashSet<>(Set.of(jpaFilteringOtherSideBack)));
        assertThat(jpaFilteringRelationship.getManyToManies()).containsOnly(jpaFilteringOtherSideBack);

        jpaFilteringRelationship.setManyToManies(new HashSet<>());
        assertThat(jpaFilteringRelationship.getManyToManies()).doesNotContain(jpaFilteringOtherSideBack);
    }
}
