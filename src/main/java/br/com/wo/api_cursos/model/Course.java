package br.com.wo.api_cursos.model;

import br.com.wo.api_cursos.model.dto.CourseRequestDTO;
import br.com.wo.api_cursos.model.enums.Active;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "tb_curso")
@Schema(description = "Representa um curso")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID do curso")
    private Long id;

    @Schema(description = "Nome do curso")
    private String name;

    @Schema(description = "Categoria do curso")
    private String category;

    @Enumerated(EnumType.STRING)
    private Active active;

    @CreationTimestamp
    private LocalDate createdAt;
    @CreationTimestamp
    private LocalDate updatedAt;

    public Course(CourseRequestDTO courseDTO) {
        this.name = courseDTO.name();
        this.category = courseDTO.category();
        this.active = Active.ACTIVE;
        this.createdAt = LocalDate.now();
    }

    public void editCourse(CourseRequestDTO requestDTO) {
        this.name = requestDTO.name();
        this.category = requestDTO.category();
        this.updatedAt = LocalDate.now();
    }

    public void activeCourse() {
        this.active = Objects.equals(this.active, Active.ACTIVE) ? Active.INACTIVE : Active.ACTIVE;
    }
}
