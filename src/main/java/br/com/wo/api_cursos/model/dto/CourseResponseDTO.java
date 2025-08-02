package br.com.wo.api_cursos.model.dto;

import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.enums.Active;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

public record CourseResponseDTO(
        @Schema(description = "id do curso") Long id,
        @Schema(description = "Nome do curso") String name,
        @Schema(description = "Categoria do curso") String category,
        @Schema(description = "Curso ativo/inativo") Active active,
        @Schema(description = "Data de criacao do curso") LocalDate createdAt
) implements Serializable {
    @Serial
    private final static long serialVersionUID = 1L;

    public CourseResponseDTO(Course course) {
        this(course.getId(), course.getName(), course.getCategory(),
                course.getActive(), course.getCreatedAt());
    }
}
