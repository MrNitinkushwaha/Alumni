package com.alumnihub.dto;

public class AuthDTO {
    
    public static class LoginRequest {
        private String email;
        private String password;
        
        public LoginRequest() {
        }
        
        public LoginRequest(String email, String password) {
            this.email = email;
            this.password = password;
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
        
        public static LoginRequestBuilder builder() {
            return new LoginRequestBuilder();
        }
        
        public static class LoginRequestBuilder {
            private String email;
            private String password;
            
            public LoginRequestBuilder email(String email) {
                this.email = email;
                return this;
            }
            
            public LoginRequestBuilder password(String password) {
                this.password = password;
                return this;
            }
            
            public LoginRequest build() {
                return new LoginRequest(email, password);
            }
        }
    }
    
    public static class RegisterRequest {
        private String name;
        private String email;
        private String password;
        private String role;
        private Integer graduationYear;
        private String department;
        
        public RegisterRequest() {
        }
        
        public RegisterRequest(String name, String email, String password, String role, Integer graduationYear, String department) {
            this.name = name;
            this.email = email;
            this.password = password;
            this.role = role;
            this.graduationYear = graduationYear;
            this.department = department;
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
        
        public static RegisterRequestBuilder builder() {
            return new RegisterRequestBuilder();
        }
        
        public static class RegisterRequestBuilder {
            private String name;
            private String email;
            private String password;
            private String role;
            private Integer graduationYear;
            private String department;
            
            public RegisterRequestBuilder name(String name) {
                this.name = name;
                return this;
            }
            
            public RegisterRequestBuilder email(String email) {
                this.email = email;
                return this;
            }
            
            public RegisterRequestBuilder password(String password) {
                this.password = password;
                return this;
            }
            
            public RegisterRequestBuilder role(String role) {
                this.role = role;
                return this;
            }
            
            public RegisterRequestBuilder graduationYear(Integer graduationYear) {
                this.graduationYear = graduationYear;
                return this;
            }
            
            public RegisterRequestBuilder department(String department) {
                this.department = department;
                return this;
            }
            
            public RegisterRequest build() {
                return new RegisterRequest(name, email, password, role, graduationYear, department);
            }
        }
    }
    
    public static class AuthResponse {
        private String token;
        private String type;
        private Long userId;
        private String name;
        private String email;
        private String role;
        
        public AuthResponse() {
        }
        
        public AuthResponse(String token, String type, Long userId, String name, String email, String role) {
            this.token = token;
            this.type = type;
            this.userId = userId;
            this.name = name;
            this.email = email;
            this.role = role;
        }
        
        public String getToken() {
            return token;
        }
        
        public void setToken(String token) {
            this.token = token;
        }
        
        public String getType() {
            return type;
        }
        
        public void setType(String type) {
            this.type = type;
        }
        
        public Long getUserId() {
            return userId;
        }
        
        public void setUserId(Long userId) {
            this.userId = userId;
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
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public static AuthResponseBuilder builder() {
            return new AuthResponseBuilder();
        }
        
        public static class AuthResponseBuilder {
            private String token;
            private String type;
            private Long userId;
            private String name;
            private String email;
            private String role;
            
            public AuthResponseBuilder token(String token) {
                this.token = token;
                return this;
            }
            
            public AuthResponseBuilder type(String type) {
                this.type = type;
                return this;
            }
            
            public AuthResponseBuilder userId(Long userId) {
                this.userId = userId;
                return this;
            }
            
            public AuthResponseBuilder name(String name) {
                this.name = name;
                return this;
            }
            
            public AuthResponseBuilder email(String email) {
                this.email = email;
                return this;
            }
            
            public AuthResponseBuilder role(String role) {
                this.role = role;
                return this;
            }
            
            public AuthResponse build() {
                return new AuthResponse(token, type, userId, name, email, role);
            }
        }
    }
}
