package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.DivisionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Division.
 */
@Entity
@Table(name = "division")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Division implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "short_name", unique = true)
    private String shortName;

    @Column(name = "number_of_people")
    private Long numberOfPeople;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "division_type", nullable = false)
    private DivisionType divisionType;

    @Column(name = "color_background")
    private String colorBackground;

    @Column(name = "color_text")
    private String colorText;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "preferredDivisions", "owner" }, allowSetters = true)
    private Set<Place> divisionsPlaces = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "preferredDivisions")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "preferredDivisions", "owner" }, allowSetters = true)
    private Set<Place> preferredPlaces = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "firstUniqueRequiredRelation")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "firstRelationship",
            "secondRelationship",
            "userOne",
            "userTwo",
            "firstUniqueRequiredRelation",
            "secondUniqueRequiredRelation",
        },
        allowSetters = true
    )
    private Set<TestTwoRelationshipsSameEntity> firstTestTwoRelationshipsSameEntities = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "secondUniqueRequiredRelation")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "firstRelationship",
            "secondRelationship",
            "userOne",
            "userTwo",
            "firstUniqueRequiredRelation",
            "secondUniqueRequiredRelation",
        },
        allowSetters = true
    )
    private Set<TestTwoRelationshipsSameEntity> secondTestTwoRelationshipsSameEntities = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Division id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Division name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return this.shortName;
    }

    public Division shortName(String shortName) {
        this.setShortName(shortName);
        return this;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public Long getNumberOfPeople() {
        return this.numberOfPeople;
    }

    public Division numberOfPeople(Long numberOfPeople) {
        this.setNumberOfPeople(numberOfPeople);
        return this;
    }

    public void setNumberOfPeople(Long numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public DivisionType getDivisionType() {
        return this.divisionType;
    }

    public Division divisionType(DivisionType divisionType) {
        this.setDivisionType(divisionType);
        return this;
    }

    public void setDivisionType(DivisionType divisionType) {
        this.divisionType = divisionType;
    }

    public String getColorBackground() {
        return this.colorBackground;
    }

    public Division colorBackground(String colorBackground) {
        this.setColorBackground(colorBackground);
        return this;
    }

    public void setColorBackground(String colorBackground) {
        this.colorBackground = colorBackground;
    }

    public String getColorText() {
        return this.colorText;
    }

    public Division colorText(String colorText) {
        this.setColorText(colorText);
        return this;
    }

    public void setColorText(String colorText) {
        this.colorText = colorText;
    }

    public Set<Place> getDivisionsPlaces() {
        return this.divisionsPlaces;
    }

    public void setDivisionsPlaces(Set<Place> places) {
        if (this.divisionsPlaces != null) {
            this.divisionsPlaces.forEach(i -> i.setOwner(null));
        }
        if (places != null) {
            places.forEach(i -> i.setOwner(this));
        }
        this.divisionsPlaces = places;
    }

    public Division divisionsPlaces(Set<Place> places) {
        this.setDivisionsPlaces(places);
        return this;
    }

    public Division addDivisionsPlace(Place place) {
        this.divisionsPlaces.add(place);
        place.setOwner(this);
        return this;
    }

    public Division removeDivisionsPlace(Place place) {
        this.divisionsPlaces.remove(place);
        place.setOwner(null);
        return this;
    }

    public Set<Place> getPreferredPlaces() {
        return this.preferredPlaces;
    }

    public void setPreferredPlaces(Set<Place> places) {
        if (this.preferredPlaces != null) {
            this.preferredPlaces.forEach(i -> i.removePreferredDivision(this));
        }
        if (places != null) {
            places.forEach(i -> i.addPreferredDivision(this));
        }
        this.preferredPlaces = places;
    }

    public Division preferredPlaces(Set<Place> places) {
        this.setPreferredPlaces(places);
        return this;
    }

    public Division addPreferredPlace(Place place) {
        this.preferredPlaces.add(place);
        place.getPreferredDivisions().add(this);
        return this;
    }

    public Division removePreferredPlace(Place place) {
        this.preferredPlaces.remove(place);
        place.getPreferredDivisions().remove(this);
        return this;
    }

    public Set<TestTwoRelationshipsSameEntity> getFirstTestTwoRelationshipsSameEntities() {
        return this.firstTestTwoRelationshipsSameEntities;
    }

    public void setFirstTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        if (this.firstTestTwoRelationshipsSameEntities != null) {
            this.firstTestTwoRelationshipsSameEntities.forEach(i -> i.setFirstUniqueRequiredRelation(null));
        }
        if (testTwoRelationshipsSameEntities != null) {
            testTwoRelationshipsSameEntities.forEach(i -> i.setFirstUniqueRequiredRelation(this));
        }
        this.firstTestTwoRelationshipsSameEntities = testTwoRelationshipsSameEntities;
    }

    public Division firstTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        this.setFirstTestTwoRelationshipsSameEntities(testTwoRelationshipsSameEntities);
        return this;
    }

    public Division addFirstTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.firstTestTwoRelationshipsSameEntities.add(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setFirstUniqueRequiredRelation(this);
        return this;
    }

    public Division removeFirstTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.firstTestTwoRelationshipsSameEntities.remove(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setFirstUniqueRequiredRelation(null);
        return this;
    }

    public Set<TestTwoRelationshipsSameEntity> getSecondTestTwoRelationshipsSameEntities() {
        return this.secondTestTwoRelationshipsSameEntities;
    }

    public void setSecondTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        if (this.secondTestTwoRelationshipsSameEntities != null) {
            this.secondTestTwoRelationshipsSameEntities.forEach(i -> i.setSecondUniqueRequiredRelation(null));
        }
        if (testTwoRelationshipsSameEntities != null) {
            testTwoRelationshipsSameEntities.forEach(i -> i.setSecondUniqueRequiredRelation(this));
        }
        this.secondTestTwoRelationshipsSameEntities = testTwoRelationshipsSameEntities;
    }

    public Division secondTestTwoRelationshipsSameEntities(Set<TestTwoRelationshipsSameEntity> testTwoRelationshipsSameEntities) {
        this.setSecondTestTwoRelationshipsSameEntities(testTwoRelationshipsSameEntities);
        return this;
    }

    public Division addSecondTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.secondTestTwoRelationshipsSameEntities.add(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setSecondUniqueRequiredRelation(this);
        return this;
    }

    public Division removeSecondTestTwoRelationshipsSameEntity(TestTwoRelationshipsSameEntity testTwoRelationshipsSameEntity) {
        this.secondTestTwoRelationshipsSameEntities.remove(testTwoRelationshipsSameEntity);
        testTwoRelationshipsSameEntity.setSecondUniqueRequiredRelation(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Division)) {
            return false;
        }
        return getId() != null && getId().equals(((Division) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Division{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", shortName='" + getShortName() + "'" +
            ", numberOfPeople=" + getNumberOfPeople() +
            ", divisionType='" + getDivisionType() + "'" +
            ", colorBackground='" + getColorBackground() + "'" +
            ", colorText='" + getColorText() + "'" +
            "}";
    }
}
