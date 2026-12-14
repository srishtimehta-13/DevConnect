
package com.devconnect.DevConnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devconnect.DevConnect.model.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("""
        SELECT DISTINCT p
        FROM Project p
        LEFT JOIN p.members pm
        WHERE p.owner.developerId = :developerId
           OR pm.developer.developerId = :developerId
    """)
    List<Project> findAllByDeveloperId(
            @Param("developerId") Long developerId
    );
}
