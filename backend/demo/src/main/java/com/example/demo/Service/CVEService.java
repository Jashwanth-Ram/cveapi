package com.example.demo.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Entity.CVE;
import com.example.demo.Repository.CveRepo;
import com.example.demo.dto.CveDto;
import com.example.demo.dto.CveTag;
import com.example.demo.dto.NvdResponse;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CVEService {

    @Autowired
    CveRepo cveRepo;

    String baseURL = "https://services.nvd.nist.gov/rest/json/cves/2.0";
    int startIndex= 0;
    int totalResults = Integer.MAX_VALUE;

    public void loadData()
    {

        while(startIndex<totalResults)
        {
            RestTemplate restTemplate =new RestTemplate();
            String exString = baseURL + "?startIndex=" + startIndex;

            NvdResponse nvdResponse =restTemplate.getForObject(exString,NvdResponse.class);
            if (nvdResponse == null || nvdResponse.getVulnerabilities() == null) break;

            totalResults = nvdResponse.getTotalResults();
            //getVulnerabilities() gives set of vulnerablities, each vulnerable is a cve record.
            //so we traverse each vulnerable, extract detail(a cve record) and store it.
            nvdResponse.getVulnerabilities().forEach(vuln->{

              CveDto cveDto =   vuln.getCve();
              CVE cve = new CVE();
              cve.setId(cveDto.getId());
             cve.setSourceIdentifier( cveDto.getSourceIdentifier());
             DateTimeFormatter f = DateTimeFormatter.ISO_DATE_TIME;

             if(cveDto.getPublished()!=null)
             {
                cve.setPublished(LocalDateTime.parse(cveDto.getPublished(),f));
             }

             
             if(cveDto.getLastModified()!=null)
             {
                cve.setLastModified(LocalDateTime.parse(cveDto.getLastModified(),f));
             }
             cve.setVulnStatus(cveDto.getVulnStatus());


            if(cveDto.getCveTags()!=null){

                String tags = cveDto.getCveTags()
                .stream()
                .map(d->d.getTag())
                .collect(Collectors.joining(","));

                cve.setCveTags(tags);
            }

            if(cveDto.getDescriptions()!=null){
                String english = cveDto.getDescriptions()
                .stream()
              //filtering the lang="eg" coz there are many like french,russian lang.
                .filter(d-> "en".equalsIgnoreCase(d.getLang()))
                .map(d->d.getValue())
                .collect(Collectors.joining(" "));
                cve.setDescriptions(english);
            }

            // Extract baseScore from metrics if available
            if (cveDto.getMetrics() != null && 
                cveDto.getMetrics().getCvssMetricV2() != null && 
                !cveDto.getMetrics().getCvssMetricV2().isEmpty()) {
                
                cve.setBaseScore(cveDto.getMetrics().getCvssMetricV2().get(0)
                    .getCvssData().getBaseScore());
            }

            cveRepo.save(cve);
       
     });
        startIndex += nvdResponse.getResultsPerPage();


           




        }
        
    }
    public CVE getById(String id)
    {
    return cveRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("Entity not found"));
    }

    
    public List<CVE> getAllCves(){
        return cveRepo.findAll();
    }
    public List<CVE> getByLastMod(long days)
    {
        LocalDateTime localDateTime =LocalDateTime.now();
        LocalDateTime prev = localDateTime.minusDays(days);
        return cveRepo.findByLastModifiedAfter(prev);


    }
     public List<CVE> getCvesByYear(int year) {
        String prefix = "CVE-" + year + "-";
        return cveRepo.findByIdStartingWith(prefix);
    }

    public List<CVE> getCvesByBaseScore(Double baseScore) {
        return cveRepo.findByBaseScoreGreaterThanEqual(baseScore);
    }
}
