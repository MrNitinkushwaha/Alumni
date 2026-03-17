package com.alumnihub.repository;

import com.alumnihub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    List<User> findByGraduationYear(Integer graduationYear);
    
    List<User> findByDepartment(String department);
    
    List<User> findByIndustry(String industry);
    
    List<User> findByCompany(String company);
    
    List<User> findByIsAvailableForMentoring(Boolean isAvailableForMentoring);
    
    @Query("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> findByNameContainingIgnoreCase(@Param("name") String name);
    
    @Query("SELECT u FROM User u WHERE " +
           "(:graduationYear IS NULL OR u.graduationYear = :graduationYear) AND " +
           "(:department IS NULL OR u.department = :department) AND " +
           "(:industry IS NULL OR u.industry = :industry) AND " +
           "(:company IS NULL OR LOWER(u.company) LIKE LOWER(CONCAT('%', :company, '%'))) AND " +
           "(:search IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%')))")
    List<User> findWithFilters(
            @Param("graduationYear") Integer graduationYear,
            @Param("department") String department,
            @Param("industry") String industry,
            @Param("company") String company,
            @Param("search") String search
    );
    
    long countBy();
}
