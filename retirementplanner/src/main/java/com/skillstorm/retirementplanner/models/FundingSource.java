package com.skillstorm.retirementplanner.models;

import com.skillstorm.retirementplanner.models.enums.SourceType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * FundingSource Class
 *      - Defined database columns: id, name, institution, notes, and user_id
 *      - all variabiables include Validation as needed
 * 
 *      - Defined no param Constructor and full param constructor
 *      = Defined all proper Getter/Setter methods
 */
@Entity
@Table(name = "funding_source")
public class FundingSource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @NotBlank(message="Field cannot be empty")
    @Column(length=150)
    private String name;

    @Column(length=150)
    private String institution;

    @Column
    private String notes;

    @Column(name = "user_id", nullable=false)
    private Long userId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", length=50)
    @NotNull(message="Field cannot be empty")
    private SourceType sourceType;

    public FundingSource() {
    }

    public FundingSource(Long id, String name, String institution, String notes, Long userId, SourceType sourceType) {
        this.id = id;
        this.name = name;
        this.institution = institution;
        this.notes = notes;
        this.userId = userId;
        this.sourceType = sourceType;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getInstitution() {
        return institution;
    }
    public void setInstitution(String institution) {
        this.institution = institution;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public SourceType getSourceType() {
        return sourceType;
    }
    public void setSourceType(SourceType sourceType) {
        this.sourceType = sourceType;
    }

}
