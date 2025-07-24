package br.com.wo.api_cursos.repository;

import br.com.wo.api_cursos.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("""
                SELECT c FROM Course c
                WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))
                   OR LOWER(c.category) LIKE LOWER(CONCAT('%', :category, '%'))
            """)
    List<Course> findByNameAndCategory(
            @Param("name") String name,
            @Param("category") String category
    );
}
