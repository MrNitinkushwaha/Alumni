package com.alumnihub.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jobs")
public class Job {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String company;
    
    private String location;
    
    private String type; // Full-time, Part-time, Internship
    
    private String salary;
    
    @Column(name = "posted_by")
    private Long postedBy;
    
    @Column(name = "is_alumni_referral")
    private Boolean isAlumniReferral;
    
    @Column(name = "easy_apply")
    private Boolean easyApply;
    
    @ElementCollection
    @CollectionTable(name = "job_requirements", joinColumns = @JoinColumn(name = "job_id"))
    @Column(name = "requirement")
    private List<String> requirements = new ArrayList<>();
    
    @Column(name = "posted_date")
    private LocalDateTime postedDate;
    
    @Column(name = "is_active")
    private Boolean isActive;
    
    public Job() {
    }
    
    @PrePersist
    protected void onCreate() {
        postedDate = LocalDateTime.now();
        if (isActive == null) isActive = true;
        if (isAlumniReferral == null) isAlumniReferral = false;
        if (easyApply == null) easyApply = false;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCompany() {
        return company;
    }
    
    public void setCompany(String company) {
        this.company = company;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getSalary() {
        return salary;
    }
    
    public void setSalary(String salary) {
        this.salary = salary;
    }
    
    public Long getPostedBy() {
        return postedBy;
    }
    
    public void setPostedBy(Long postedBy) {
        this.postedBy = postedBy;
    }
    
    public Boolean getIsAlumniReferral() {
        return isAlumniReferral;
    }
    
    public void setIsAlumniReferral(Boolean isAlumniReferral) {
        this.isAlumniReferral = isAlumniReferral;
    }
    
    public Boolean getEasyApply() {
        return easyApply;
    }
    
    public void setEasyApply(Boolean easyApply) {
        this.easyApply = easyApply;
    }
    
    public List<String> getRequirements() {
        return requirements;
    }
    
    public void setRequirements(List<String> requirements) {
        this.requirements = requirements;
    }
    
    public LocalDateTime getPostedDate() {
        return postedDate;
    }
    
    public void setPostedDate(LocalDateTime postedDate) {
        this.postedDate = postedDate;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    // Builder pattern
    public static JobBuilder builder() {
        return new JobBuilder();
    }
    
    public static class JobBuilder {
        private Long id;
        private String title;
        private String description;
        private String company;
        private String location;
        private String type;
        private String salary;
        private Long postedBy;
        private Boolean isAlumniReferral;
        private Boolean easyApply;
        private List<String> requirements = new ArrayList<>();
        private LocalDateTime postedDate;
        private Boolean isActive;
        
        public JobBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public JobBuilder title(String title) {
            this.title = title;
            return this;
        }
        
        public JobBuilder description(String description) {
            this.description = description;
            return this;
        }
        
        public JobBuilder company(String company) {
            this.company = company;
            return this;
        }
        
        public JobBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public JobBuilder type(String type) {
            this.type = type;
            return this;
        }
        
        public JobBuilder salary(String salary) {
            this.salary = salary;
            return this;
        }
        
        public JobBuilder postedBy(Long postedBy) {
            this.postedBy = postedBy;
            return this;
        }
        
        public JobBuilder isAlumniReferral(Boolean isAlumniReferral) {
            this.isAlumniReferral = isAlumniReferral;
            return this;
        }
        
        public JobBuilder easyApply(Boolean easyApply) {
            this.easyApply = easyApply;
            return this;
        }
        
        public JobBuilder requirements(List<String> requirements) {
            this.requirements = requirements;
            return this;
        }
        
        public JobBuilder postedDate(LocalDateTime postedDate) {
            this.postedDate = postedDate;
            return this;
        }
        
        public JobBuilder isActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }
        
        public Job build() {
            Job job = new Job();
            job.setId(id);
            job.setTitle(title);
            job.setDescription(description);
            job.setCompany(company);
            job.setLocation(location);
            job.setType(type);
            job.setSalary(salary);
            job.setPostedBy(postedBy);
            job.setIsAlumniReferral(isAlumniReferral);
            job.setEasyApply(easyApply);
            job.setRequirements(requirements);
            job.setPostedDate(postedDate);
            job.setIsActive(isActive);
            return job;
        }
    }
}
