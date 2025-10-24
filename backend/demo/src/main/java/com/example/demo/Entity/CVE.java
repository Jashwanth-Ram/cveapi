package com.example.demo.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.Collate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CVE {

    @Id
    private String id;
    private String sourceIdentifier;
    private LocalDateTime published;
    private LocalDateTime lastModified;
    private String vulnStatus;
    private String cveTags;
    @Column(columnDefinition = "LONGTEXT")
    private String descriptions;
    private Double baseScore;

    public CVE()
    {

    }
    
    public CVE(String id, String sourceIdentifier, LocalDateTime published, LocalDateTime lastModified,
            String vulnStatus, String cveTags, String descriptions) {
        this.id = id;
        this.sourceIdentifier = sourceIdentifier;
        this.published = published;
        this.lastModified = lastModified;
        this.vulnStatus = vulnStatus;
        this.cveTags = cveTags;
        this.descriptions = descriptions;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getSourceIdentifier() {
        return sourceIdentifier;
    }
    public void setSourceIdentifier(String sourceIdentifier) {
        this.sourceIdentifier = sourceIdentifier;
    }
    public LocalDateTime getPublished() {
        return published;
    }
    public void setPublished(LocalDateTime published) {
        this.published = published;
    }
    public LocalDateTime getLastModified() {
        return lastModified;
    }
    public void setLastModified(LocalDateTime lastModified) {
        this.lastModified = lastModified;
    }
    public String getVulnStatus() {
        return vulnStatus;
    }
    public void setVulnStatus(String vulnStatus) {
        this.vulnStatus = vulnStatus;
    }
    public String getCveTags() {
        return cveTags;
    }
    public void setCveTags(String cveTags) {
        this.cveTags = cveTags;
    }
    public String getDescriptions() {
        return descriptions;
    }
    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public Double getBaseScore() {
        return baseScore;
    }

    public void setBaseScore(Double baseScore) {
        this.baseScore = baseScore;
    }
}
