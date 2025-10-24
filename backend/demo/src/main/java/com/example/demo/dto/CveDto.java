package com.example.demo.dto;

import java.util.List;


public class CveDto {
    private String id;
    private String sourceIdentifier;
    private String published;
    private String lastModified;
    private String vulnStatus;
    private List<CveTag> cveTags;
    private List<Description> descriptions;
    private Metrics metrics;

    public CveDto(){}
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
    public String getPublished() {
        return published;
    }
    public void setPublished(String published) {
        this.published = published;
    }
    public String getLastModified() {
        return lastModified;
    }
    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }
    public String getVulnStatus() {
        return vulnStatus;
    }
    public void setVulnStatus(String vulnStatus) {
        this.vulnStatus = vulnStatus;
    }
    public List<CveTag> getCveTags() {
        return cveTags;
    }
    public void setCveTags(List<CveTag> cveTags) {
        this.cveTags = cveTags;
    }
    public List<Description> getDescriptions() {
        return descriptions;
    }
    public void setDescriptions(List<Description> descriptions) {
        this.descriptions = descriptions;
    }

    public Metrics getMetrics() {
        return metrics;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }

    public CveDto(String id, String sourceIdentifier, String published, String lastModified, String vulnStatus,
            List<CveTag> cveTags, List<Description> descriptions) {
        this.id = id;
        this.sourceIdentifier = sourceIdentifier;
        this.published = published;
        this.lastModified = lastModified;
        this.vulnStatus = vulnStatus;
        this.cveTags = cveTags;
        this.descriptions = descriptions;
        this.metrics = null;
    }
    

    
}
