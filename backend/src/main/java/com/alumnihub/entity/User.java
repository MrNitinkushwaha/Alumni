package com.alumnihub.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "role")
    private String role; // ALUMNI, STUDENT, ADMIN
    
    @Column(name = "graduation_year")
    private Integer graduationYear;
    
    private String department;
    
    private String company;
    
    private String position;
    
    private String industry;
    
    private String location;
    
    @Column(columnDefinition = "TEXT")
    private String bio;
    
    private String avatar;
    
    private String phone;
    
    private String linkedIn;
    
    @Column(name = "is_available_for_mentoring")
    private Boolean isAvailableForMentoring;
    
    @ElementCollection
    @CollectionTable(name = "user_skills", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "skill")
    private List<String> skills = new ArrayList<>();
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public User() {
    }
    
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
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
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // Builder pattern methods
    public static UserBuilder builder() {
        return new UserBuilder();
    }
    
    public static class UserBuilder {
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
        private LocalDateTime updatedAt;
        
        public UserBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public UserBuilder name(String name) {
            this.name = name;
            return this;
        }
        
        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }
        
        public UserBuilder password(String password) {
            this.password = password;
            return this;
        }
        
        public UserBuilder role(String role) {
            this.role = role;
            return this;
        }
        
        public UserBuilder graduationYear(Integer graduationYear) {
            this.graduationYear = graduationYear;
            return this;
        }
        
        public UserBuilder department(String department) {
            this.department = department;
            return this;
        }
        
        public UserBuilder company(String company) {
            this.company = company;
            return this;
        }
        
        public UserBuilder position(String position) {
            this.position = position;
            return this;
        }
        
        public UserBuilder industry(String industry) {
            this.industry = industry;
            return this;
        }
        
        public UserBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public UserBuilder bio(String bio) {
            this.bio = bio;
            return this;
        }
        
        public UserBuilder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }
        
        public UserBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }
        
        public UserBuilder linkedIn(String linkedIn) {
            this.linkedIn = linkedIn;
            return this;
        }
        
        public UserBuilder isAvailableForMentoring(Boolean isAvailableForMentoring) {
            this.isAvailableForMentoring = isAvailableForMentoring;
            return this;
        }
        
        public UserBuilder skills(List<String> skills) {
            this.skills = skills;
            return this;
        }
        
        public UserBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public UserBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        
        public User build() {
            User user = new User();
            user.setId(id);
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            user.setRole(role);
            user.setGraduationYear(graduationYear);
            user.setDepartment(department);
            user.setCompany(company);
            user.setPosition(position);
            user.setIndustry(industry);
            user.setLocation(location);
            user.setBio(bio);
            user.setAvatar(avatar);
            user.setPhone(phone);
            user.setLinkedIn(linkedIn);
            user.setIsAvailableForMentoring(isAvailableForMentoring);
            user.setSkills(skills);
            user.setCreatedAt(createdAt);
            user.setUpdatedAt(updatedAt);
            return user;
        }
    }
}
