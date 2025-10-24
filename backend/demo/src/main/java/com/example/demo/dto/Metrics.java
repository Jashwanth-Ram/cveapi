package com.example.demo.dto;

import java.util.List;

public class Metrics {
    private List<CvssMetricV2> cvssMetricV2;

    public List<CvssMetricV2> getCvssMetricV2() {
        return cvssMetricV2;
    }

    public void setCvssMetricV2(List<CvssMetricV2> cvssMetricV2) {
        this.cvssMetricV2 = cvssMetricV2;
    }
}