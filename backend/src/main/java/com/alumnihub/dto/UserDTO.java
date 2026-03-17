package com.alumnihub.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String role;
    private Integer graduationYear;
    private String department;
    private String company;
    private String position;
    private String industry;
    private String location;
    private String bio;
    private String avatar;
    private String phone;
    private String linkedIn;
    private Boolean isAvailableForMentoring;
    private List<String> skills = new ArrayList<>();
    private LocalDateTime createdAt;
    
    public UserDTO() {
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public Integer getGraduationYear() {
        return graduationYear;
    }
    
    public void setGraduationYear(Integer graduationYear) {
        this.graduationYear = graduationYear;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getCompany() {
        return company;
    }
    
    public void setCompany(String company) {
        this.company = company;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public String getIndustry() {
        return industry;
    }
    
    public void setIndustry(String industry) {
        this.industry = industry;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getBio() {
        return bio;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public String getAvatar() {
        return avatar;
    }
    
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getLinkedIn() {
        return linkedIn;
    }
    
    public void setLinkedIn(String linkedIn) {
        this.linkedIn = linkedIn;
    }
    
    public Boolean getIsAvailableForMentoring() {
        return isAvailableForMentoring;
    }
    
    public void setIsAvailableForMentoring(Boolean isAvailableForMentoring) {
        this.isAvailableForMentoring = isAvailableForMentoring;
    }
    
    public List<String> getSkills() {
        return skills;
    }
    
    public void setSkills(List<String> skills) {
        this.skills = skills;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // Builder pattern
    public static UserDTOBuilder builder() {
        return new UserDTOBuilder();
    }
    
    public static class UserDTOBuilder {
        private Long id;
        private String name;
        private String email;
        private String password;
        private String role;
        private Integer graduationYear;
        private String department;
        private String company;
        private String position;
        private String industry;
        private String location;
        private String bio;
        private String avatar;
        private String phone;
        private String linkedIn;
        private Boolean isAvailableForMentoring;
        private List<String> skills = new ArrayList<>();
        private LocalDateTime createdAt;
        
        public UserDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public UserDTOBuilder name(String name) {
            this.name = name;
            return this;
        }
        
        public UserDTOBuilder email(String email) {
            this.email = email;
            return this;
        }
        
        public UserDTOBuilder password(String password) {
            this.password = password;
            return this;
        }
        
        public UserDTOBuilder role(String role) {
            this.role = role;
            return this;
        }
        
        public UserDTOBuilder graduationYear(Integer graduationYear) {
            this.graduationYear = graduationYear;
            return this;
        }
        
        public UserDTOBuilder department(String department) {
            this.department = department;
            return this;
        }
        
        public UserDTOBuilder company(String company) {
            this.company = company;
            return this;
        }
        
        public UserDTOBuilder position(String position) {
            this.position = position;
            return this;
        }
        
        public UserDTOBuilder industry(String industry) {
            this.industry = industry;
            return this;
        }
        
        public UserDTOBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public UserDTOBuilder bio(String bio) {
            this.bio = bio;
            return this;
        }
        
        public UserDTOBuilder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }
        
        public UserDTOBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }
        
        public UserDTOBuilder linkedIn(String linkedIn) {
            this.linkedIn = linkedIn;
            return this;
        }
        
        public UserDTOBuilder isAvailableForMentoring(Boolean isAvailableForMentoring) {
            this.isAvailableForMentoring = isAvailableForMentoring;
            return this;
        }
        
        public UserDTOBuilder skills(List<String> skills) {
            this.skills = skills;
            return this;
        }
        
        public UserDTOBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public UserDTO build() {
            UserDTO dto = new UserDTO();
            dto.setId(id);
            dto.setName(name);
            dto.setEmail(email);
            dto.setPassword(password);
            dto.setRole(role);
            dto.setGraduationYear(graduationYear);
            dto.setDepartment(department);
            dto.setCompany(company);
            dto.setPosition(position);
            dto.setIndustry(industry);
            dto.setLocation(location);
            dto.setBio(bio);
            dto.setAvatar(avatar);
            dto.setPhone(phone);
            dto.setLinkedIn(linkedIn);
            dto.setIsAvailableForMentoring(isAvailableForMentoring);
            dto.setSkills(skills);
            dto.setCreatedAt(createdAt);
            return dto;
        }
    }
}
