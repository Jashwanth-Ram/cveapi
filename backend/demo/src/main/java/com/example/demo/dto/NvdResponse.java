package com.example.demo.dto;

import java.util.List;


public class NvdResponse {
    private int resultsPerPage;
    private int startIndex;
    private int totalResults;
    private List<VulnerabilityWrapper> vulnerabilities;
    public NvdResponse(){}
    public int getResultsPerPage() {
        return resultsPerPage;
    }
    public void setResultsPerPage(int resultsPerPage) {
        this.resultsPerPage = resultsPerPage;
    }
    public int getStartIndex() {
        return startIndex;
    }
    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }
    public int getTotalResults() {
        return totalResults;
    }
    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }
    public List<VulnerabilityWrapper> getVulnerabilities() {
        return vulnerabilities;
    }
    public void setVulnerabilities(List<VulnerabilityWrapper> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
    }
    public NvdResponse(int resultsPerPage, int startIndex, int totalResults,
            List<VulnerabilityWrapper> vulnerabilities) {
        this.resultsPerPage = resultsPerPage;
        this.startIndex = startIndex;
        this.totalResults = totalResults;
        this.vulnerabilities = vulnerabilities;
    }
    


    
}
