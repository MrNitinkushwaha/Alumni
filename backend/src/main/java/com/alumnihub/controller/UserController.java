package com.alumnihub.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alumnihub.dto.UserDTO;
import com.alumnihub.service.UserService;

@RestController
@RequestMapping("/api/alumni")
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllAlumni(
            @RequestParam(required = false) Integer graduationYear,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String search
    ) {
        List<UserDTO> alumni;
        
        if (graduationYear != null || department != null || industry != null || company != null || search != null) {
            alumni = userService.getUsersByFilters(graduationYear, department, industry, company, search);
        } else {
            alumni = userService.getAllUsers();
        }
        
        return ResponseEntity.ok(alumni);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getAlumniById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<UserDTO>> searchAlumni(@RequestParam String q) {
        return ResponseEntity.ok(userService.searchUsers(q));
    }
    
    @GetMapping("/mentors")
    public ResponseEntity<List<UserDTO>> getMentors() {
        return ResponseEntity.ok(userService.getMentors());
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        long totalAlumni = userService.getTotalUsers();
        long totalMentors = userService.getTotalMentors();
        
        return ResponseEntity.ok(Map.of(
            "totalAlumni", totalAlumni,
            "totalMentors", totalMentors
        ));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(userService.updateUser(id, userDTO));
    }
}
