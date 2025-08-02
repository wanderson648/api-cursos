package br.com.wo.api_cursos.model.dto;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

public record CourseRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        String name,
        @NotBlank(message = "Categoria é obrigatória")
        String category
) implements Serializable {
    @Serial
    private final static long serialVersionUID = 1L;
}
