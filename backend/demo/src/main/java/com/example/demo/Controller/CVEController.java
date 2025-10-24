package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.CVE;
import com.example.demo.Service.CVEService;

@RestController
public class CVEController {

    @Autowired
    CVEService cveService;

    @GetMapping("api/cve/loadData")
    public void loadData()
    {
        cveService.loadData();
    }

    @GetMapping("api/cve/id")
    public CVE getById(@RequestParam String id)
    {
        return cveService.getById(id);
    }

    @GetMapping("api/cve/getAll")
    public List<CVE> getAll()
    {
        return cveService.getAllCves();
    }

    @GetMapping("api/cve/lm")
    public List<CVE> getLastModified(@RequestParam long days)
    {
        return cveService.getByLastMod(days);
    }

    @GetMapping("api/cve/getByYearInCveId")
    public List<CVE> getCvesByYear(@RequestParam int year) {
        return cveService.getCvesByYear(year);
    }

    @GetMapping("api/cve/getByBaseScore")
    public List<CVE> getCvesByBaseScore(@RequestParam Double baseScore) {
        return cveService.getCvesByBaseScore(baseScore);
    }
}
