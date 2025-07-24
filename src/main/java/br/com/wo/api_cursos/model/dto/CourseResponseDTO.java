package br.com.wo.api_cursos.model.dto;

import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.enums.Active;

import java.time.LocalDate;

public record CourseResponseDTO(
        Long id,
        String name,
        String category,
        Active active,
        LocalDate createdAt
) {
    public CourseResponseDTO(Course course) {
        this(course.getId(), course.getName(), course.getCategory(),
                course.getActive(), course.getCreatedAt());
    }
}
