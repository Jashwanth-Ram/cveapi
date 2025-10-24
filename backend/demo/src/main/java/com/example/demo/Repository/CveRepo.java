package com.example.demo.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.CVE;

@Repository
public interface CveRepo extends JpaRepository<CVE,String>{

    public List<CVE> findByLastModifiedAfter(LocalDateTime localDateTime);

    public List<CVE> findByIdStartingWith(String prefix);

    public List<CVE> findByBaseScoreGreaterThanEqual(Double baseScore);
}
