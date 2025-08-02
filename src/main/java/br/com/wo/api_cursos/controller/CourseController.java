package br.com.wo.api_cursos.controller;

import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.dto.CourseRequestDTO;
import br.com.wo.api_cursos.model.dto.CourseResponseDTO;
import br.com.wo.api_cursos.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/courses")
@Tag(name = "CURSOS", description = "API CURSOS")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(
            summary = "cria um novo curso.",
            description = "Esse recurso irá criar um novo curso.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201", description = "Novo curso criado com sucesso.",
                    content = {
                            @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = CourseResponseDTO.class))}
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            })
    })
    @PostMapping("/cria")
    public ResponseEntity<CourseResponseDTO> createCourse(@RequestBody @Valid CourseRequestDTO courseRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCourse(courseRequestDTO));
    }

    @Operation(
            summary = "busca um curso pelo nome/categoria, caso não tenha retorna todos. .",
            description = "Retorna todos os cursos.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200", description = "Cursos retornados com sucesso.",
                    content = {
                            @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = Course.class))}
            ),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            })
    })
    @GetMapping("/busca")
    public ResponseEntity<List<Course>> getAllCourses(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "category", required = false) String category) {

        return ResponseEntity.ok().body(courseService.getAllCourses(name, category));

    }

    @Operation(
            summary = "edita um curso passando o id.",
            description = "Edita curso.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204", description = "Curso editado com sucesso.",
                    content = {
                            @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEntity.class))}
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            }),
            @ApiResponse(responseCode = "404", description = "Curso inexistente", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            })
    })
    @PutMapping("/{id}/edita")
    public ResponseEntity<Void> editCourse(@PathVariable Long id, @RequestBody @Valid CourseRequestDTO requestDTO) {
        courseService.editCourse(id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "remove um curso passando o id.",
            description = "Remove curso.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204", description = "Curso removido com sucesso.",
                    content = {
                            @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEntity.class))}
            ),
            @ApiResponse(responseCode = "404", description = "Curso inexistente", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            })
    })
    @DeleteMapping("/{id}/remove")
    public ResponseEntity<Void> removeCourse(@PathVariable Long id) {
        courseService.removeCourse(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "ativa ou inativa um curso passando o id.",
            description = "Ativa/Inativa curso.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204", description = "Curso ativado/inativado com sucesso.",
                    content = {
                            @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEntity.class))}
            ),
            @ApiResponse(responseCode = "404", description = "Curso inexistente", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            }),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseEntity.class))
            })
    })
    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> activeCourse(@PathVariable Long id) {
        courseService.activeCourse(id);
        return ResponseEntity.noContent().build();
    }


}
