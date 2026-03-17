package com.alumnihub.repository;

import com.alumnihub.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    List<Job> findByPostedBy(Long postedBy);
    
    List<Job> findByIsActiveTrue();
    
    List<Job> findByIsAlumniReferralTrue();
    
    List<Job> findByCompany(String company);
    
    @Query("SELECT j FROM Job j WHERE j.isActive = true AND " +
           "(:company IS NULL OR LOWER(j.company) LIKE LOWER(CONCAT('%', :company, '%'))) AND " +
           "(:type IS NULL OR j.type = :type) AND " +
           "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))")
    List<Job> findWithFilters(
            @Param("company") String company,
            @Param("type") String type,
            @Param("location") String location
    );
    
    long countByIsActiveTrue();
}
