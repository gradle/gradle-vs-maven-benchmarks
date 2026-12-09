package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.JpaFilteringOtherSideTestSamples.*;
import static com.mycompany.myapp.domain.JpaFilteringRelationshipTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class JpaFilteringOtherSideTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(JpaFilteringOtherSide.class);
        JpaFilteringOtherSide jpaFilteringOtherSide1 = getJpaFilteringOtherSideSample1();
        JpaFilteringOtherSide jpaFilteringOtherSide2 = new JpaFilteringOtherSide();
        assertThat(jpaFilteringOtherSide1).isNotEqualTo(jpaFilteringOtherSide2);

        jpaFilteringOtherSide2.setId(jpaFilteringOtherSide1.getId());
        assertThat(jpaFilteringOtherSide1).isEqualTo(jpaFilteringOtherSide2);

        jpaFilteringOtherSide2 = getJpaFilteringOtherSideSample2();
        assertThat(jpaFilteringOtherSide1).isNotEqualTo(jpaFilteringOtherSide2);
    }

    @Test
    void requiredOneToOneOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.setRequiredOneToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getRequiredOneToOneOtherSide()).isEqualTo(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredOneToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.requiredOneToOneOtherSide(null);
        assertThat(jpaFilteringOtherSide.getRequiredOneToOneOtherSide()).isNull();
        assertThat(jpaFilteringRelationshipBack.getRequiredOneToOne()).isNull();
    }

    @Test
    void oneToOneOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.setOneToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getOneToOneOtherSide()).isEqualTo(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getOneToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.oneToOneOtherSide(null);
        assertThat(jpaFilteringOtherSide.getOneToOneOtherSide()).isNull();
        assertThat(jpaFilteringRelationshipBack.getOneToOne()).isNull();
    }

    @Test
    void oneToManyOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.setOneToManyOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getOneToManyOtherSide()).isEqualTo(jpaFilteringRelationshipBack);

        jpaFilteringOtherSide.oneToManyOtherSide(null);
        assertThat(jpaFilteringOtherSide.getOneToManyOtherSide()).isNull();
    }

    @Test
    void requiredManyToManyOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.addRequiredManyToManyOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getRequiredManyToManyOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToManies()).containsOnly(jpaFilteringOtherSide);

        jpaFilteringOtherSide.removeRequiredManyToManyOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getRequiredManyToManyOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToManies()).doesNotContain(jpaFilteringOtherSide);

        jpaFilteringOtherSide.requiredManyToManyOtherSides(new HashSet<>(Set.of(jpaFilteringRelationshipBack)));
        assertThat(jpaFilteringOtherSide.getRequiredManyToManyOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToManies()).containsOnly(jpaFilteringOtherSide);

        jpaFilteringOtherSide.setRequiredManyToManyOtherSides(new HashSet<>());
        assertThat(jpaFilteringOtherSide.getRequiredManyToManyOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToManies()).doesNotContain(jpaFilteringOtherSide);
    }

    @Test
    void manyToManyOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.addManyToManyOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getManyToManyOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToManies()).containsOnly(jpaFilteringOtherSide);

        jpaFilteringOtherSide.removeManyToManyOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getManyToManyOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToManies()).doesNotContain(jpaFilteringOtherSide);

        jpaFilteringOtherSide.manyToManyOtherSides(new HashSet<>(Set.of(jpaFilteringRelationshipBack)));
        assertThat(jpaFilteringOtherSide.getManyToManyOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToManies()).containsOnly(jpaFilteringOtherSide);

        jpaFilteringOtherSide.setManyToManyOtherSides(new HashSet<>());
        assertThat(jpaFilteringOtherSide.getManyToManyOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToManies()).doesNotContain(jpaFilteringOtherSide);
    }

    @Test
    void requiredManyToOneOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.addRequiredManyToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getRequiredManyToOneOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.removeRequiredManyToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getRequiredManyToOneOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToOne()).isNull();

        jpaFilteringOtherSide.requiredManyToOneOtherSides(new HashSet<>(Set.of(jpaFilteringRelationshipBack)));
        assertThat(jpaFilteringOtherSide.getRequiredManyToOneOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.setRequiredManyToOneOtherSides(new HashSet<>());
        assertThat(jpaFilteringOtherSide.getRequiredManyToOneOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getRequiredManyToOne()).isNull();
    }

    @Test
    void manyToOneOtherSideTest() {
        JpaFilteringOtherSide jpaFilteringOtherSide = getJpaFilteringOtherSideRandomSampleGenerator();
        JpaFilteringRelationship jpaFilteringRelationshipBack = getJpaFilteringRelationshipRandomSampleGenerator();

        jpaFilteringOtherSide.addManyToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getManyToOneOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.removeManyToOneOtherSide(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringOtherSide.getManyToOneOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToOne()).isNull();

        jpaFilteringOtherSide.manyToOneOtherSides(new HashSet<>(Set.of(jpaFilteringRelationshipBack)));
        assertThat(jpaFilteringOtherSide.getManyToOneOtherSides()).containsOnly(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToOne()).isEqualTo(jpaFilteringOtherSide);

        jpaFilteringOtherSide.setManyToOneOtherSides(new HashSet<>());
        assertThat(jpaFilteringOtherSide.getManyToOneOtherSides()).doesNotContain(jpaFilteringRelationshipBack);
        assertThat(jpaFilteringRelationshipBack.getManyToOne()).isNull();
    }
}
