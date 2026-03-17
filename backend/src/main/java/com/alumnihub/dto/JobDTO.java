package com.alumnihub.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JobDTO {
    private Long id;
    private String title;
    private String description;
    private String company;
    private String location;
    private String type;
    private String salary;
    private Long postedBy;
    private String postedByName;
    private Boolean isAlumniReferral;
    private Boolean easyApply;
    private List<String> requirements = new ArrayList<>();
    private LocalDateTime postedDate;
    private Boolean isActive;
    
    public JobDTO() {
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
    
    public String getPostedByName() {
        return postedByName;
    }
    
    public void setPostedByName(String postedByName) {
        this.postedByName = postedByName;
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
    public static JobDTOBuilder builder() {
        return new JobDTOBuilder();
    }
    
    public static class JobDTOBuilder {
        private Long id;
        private String title;
        private String description;
        private String company;
        private String location;
        private String type;
        private String salary;
        private Long postedBy;
        private String postedByName;
        private Boolean isAlumniReferral;
        private Boolean easyApply;
        private List<String> requirements = new ArrayList<>();
        private LocalDateTime postedDate;
        private Boolean isActive;
        
        public JobDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public JobDTOBuilder title(String title) {
            this.title = title;
            return this;
        }
        
        public JobDTOBuilder description(String description) {
            this.description = description;
            return this;
        }
        
        public JobDTOBuilder company(String company) {
            this.company = company;
            return this;
        }
        
        public JobDTOBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public JobDTOBuilder type(String type) {
            this.type = type;
            return this;
        }
        
        public JobDTOBuilder salary(String salary) {
            this.salary = salary;
            return this;
        }
        
        public JobDTOBuilder postedBy(Long postedBy) {
            this.postedBy = postedBy;
            return this;
        }
        
        public JobDTOBuilder postedByName(String postedByName) {
            this.postedByName = postedByName;
            return this;
        }
        
        public JobDTOBuilder isAlumniReferral(Boolean isAlumniReferral) {
            this.isAlumniReferral = isAlumniReferral;
            return this;
        }
        
        public JobDTOBuilder easyApply(Boolean easyApply) {
            this.easyApply = easyApply;
            return this;
        }
        
        public JobDTOBuilder requirements(List<String> requirements) {
            this.requirements = requirements;
            return this;
        }
        
        public JobDTOBuilder postedDate(LocalDateTime postedDate) {
            this.postedDate = postedDate;
            return this;
        }
        
        public JobDTOBuilder isActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }
        
        public JobDTO build() {
            JobDTO dto = new JobDTO();
            dto.setId(id);
            dto.setTitle(title);
            dto.setDescription(description);
            dto.setCompany(company);
            dto.setLocation(location);
            dto.setType(type);
            dto.setSalary(salary);
            dto.setPostedBy(postedBy);
            dto.setPostedByName(postedByName);
            dto.setIsAlumniReferral(isAlumniReferral);
            dto.setEasyApply(easyApply);
            dto.setRequirements(requirements);
            dto.setPostedDate(postedDate);
            dto.setIsActive(isActive);
            return dto;
        }
    }
}
