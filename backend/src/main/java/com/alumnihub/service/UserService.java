package com.alumnihub.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alumnihub.dto.UserDTO;
import com.alumnihub.entity.User;
import com.alumnihub.repository.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }
    
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }
    
    public List<UserDTO> searchUsers(String search) {
        return userRepository.findByNameContainingIgnoreCase(search).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    public List<UserDTO> getUsersByFilters(Integer graduationYear, String department, 
            String industry, String company, String search) {
        return userRepository.findWithFilters(graduationYear, department, industry, company, search)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    public List<UserDTO> getMentors() {
        return userRepository.findByIsAvailableForMentoring(true).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public UserDTO createUser(UserDTO userDTO, String password) {
        User user = mapToEntity(userDTO);
        user.setPassword(passwordEncoder.encode(password));
        User saved = userRepository.save(user);
        return mapToDTO(saved);
    }
    
    @Transactional
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setName(userDTO.getName());
        user.setCompany(userDTO.getCompany());
        user.setPosition(userDTO.getPosition());
        user.setIndustry(userDTO.getIndustry());
        user.setLocation(userDTO.getLocation());
        user.setBio(userDTO.getBio());
        user.setPhone(userDTO.getPhone());
        user.setLinkedIn(userDTO.getLinkedIn());
        user.setIsAvailableForMentoring(userDTO.getIsAvailableForMentoring());
        user.setSkills(userDTO.getSkills());
        
        User updated = userRepository.save(user);
        return mapToDTO(updated);
    }
    
    public long getTotalUsers() {
        return userRepository.count();
    }
    
    public long getTotalMentors() {
        return userRepository.findByIsAvailableForMentoring(true).size();
    }
    
    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .graduationYear(user.getGraduationYear())
                .department(user.getDepartment())
                .company(user.getCompany())
                .position(user.getPosition())
                .industry(user.getIndustry())
                .location(user.getLocation())
                .bio(user.getBio())
                .avatar(user.getAvatar())
                .phone(user.getPhone())
                .linkedIn(user.getLinkedIn())
                .isAvailableForMentoring(user.getIsAvailableForMentoring())
                .skills(user.getSkills())
                .createdAt(user.getCreatedAt())
                .build();
    }
    
    private User mapToEntity(UserDTO dto) {
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .role(dto.getRole() != null ? dto.getRole() : "ALUMNI")
                .graduationYear(dto.getGraduationYear())
                .department(dto.getDepartment())
                .company(dto.getCompany())
                .position(dto.getPosition())
                .industry(dto.getIndustry())
                .location(dto.getLocation())
                .bio(dto.getBio())
                .avatar(dto.getAvatar())
                .phone(dto.getPhone())
                .linkedIn(dto.getLinkedIn())
                .isAvailableForMentoring(dto.getIsAvailableForMentoring())
                .skills(dto.getSkills())
                .build();
    }
}
