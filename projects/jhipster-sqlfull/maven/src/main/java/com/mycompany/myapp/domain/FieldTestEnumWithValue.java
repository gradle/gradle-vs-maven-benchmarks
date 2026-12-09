package com.mycompany.myapp.domain;

import com.mycompany.myapp.domain.enumeration.MyEnumA;
import com.mycompany.myapp.domain.enumeration.MyEnumB;
import com.mycompany.myapp.domain.enumeration.MyEnumC;
import com.mycompany.myapp.domain.enumeration.MyEnumD;
import com.mycompany.myapp.domain.enumeration.MyEnumE;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A FieldTestEnumWithValue.
 */
@Entity
@Table(name = "entity_with_enums")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FieldTestEnumWithValue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "my_field_a")
    private MyEnumA myFieldA;

    @Enumerated(EnumType.STRING)
    @Column(name = "my_field_b")
    private MyEnumB myFieldB;

    @Enumerated(EnumType.STRING)
    @Column(name = "my_field_c")
    private MyEnumC myFieldC;

    @Enumerated(EnumType.STRING)
    @Column(name = "my_field_d")
    private MyEnumD myFieldD;

    @Enumerated(EnumType.STRING)
    @Column(name = "my_field_e")
    private MyEnumE myFieldE;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FieldTestEnumWithValue id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MyEnumA getMyFieldA() {
        return this.myFieldA;
    }

    public FieldTestEnumWithValue myFieldA(MyEnumA myFieldA) {
        this.setMyFieldA(myFieldA);
        return this;
    }

    public void setMyFieldA(MyEnumA myFieldA) {
        this.myFieldA = myFieldA;
    }

    public MyEnumB getMyFieldB() {
        return this.myFieldB;
    }

    public FieldTestEnumWithValue myFieldB(MyEnumB myFieldB) {
        this.setMyFieldB(myFieldB);
        return this;
    }

    public void setMyFieldB(MyEnumB myFieldB) {
        this.myFieldB = myFieldB;
    }

    public MyEnumC getMyFieldC() {
        return this.myFieldC;
    }

    public FieldTestEnumWithValue myFieldC(MyEnumC myFieldC) {
        this.setMyFieldC(myFieldC);
        return this;
    }

    public void setMyFieldC(MyEnumC myFieldC) {
        this.myFieldC = myFieldC;
    }

    public MyEnumD getMyFieldD() {
        return this.myFieldD;
    }

    public FieldTestEnumWithValue myFieldD(MyEnumD myFieldD) {
        this.setMyFieldD(myFieldD);
        return this;
    }

    public void setMyFieldD(MyEnumD myFieldD) {
        this.myFieldD = myFieldD;
    }

    public MyEnumE getMyFieldE() {
        return this.myFieldE;
    }

    public FieldTestEnumWithValue myFieldE(MyEnumE myFieldE) {
        this.setMyFieldE(myFieldE);
        return this;
    }

    public void setMyFieldE(MyEnumE myFieldE) {
        this.myFieldE = myFieldE;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FieldTestEnumWithValue)) {
            return false;
        }
        return getId() != null && getId().equals(((FieldTestEnumWithValue) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FieldTestEnumWithValue{" +
            "id=" + getId() +
            ", myFieldA='" + getMyFieldA() + "'" +
            ", myFieldB='" + getMyFieldB() + "'" +
            ", myFieldC='" + getMyFieldC() + "'" +
            ", myFieldD='" + getMyFieldD() + "'" +
            ", myFieldE='" + getMyFieldE() + "'" +
            "}";
    }
}
