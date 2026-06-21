package com.portfolio.nammatech.Repository;

import com.portfolio.nammatech.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByUserId(Long userId);

    List<Project> findByUserIdAndFeatured(Long userId, Boolean featured);
}
