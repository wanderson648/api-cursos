package br.com.wo.api_cursos.controller;

import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.dto.CourseRequestDTO;
import br.com.wo.api_cursos.model.dto.CourseResponseDTO;
import br.com.wo.api_cursos.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@RequestBody CourseRequestDTO courseRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCourse(courseRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "category", required = false) String category) {

        return ResponseEntity.ok().body(courseService.getAllCourses(name, category));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> editCourse(@PathVariable Long id, @RequestBody CourseRequestDTO requestDTO) {
        courseService.editCourse(id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCourse(@PathVariable Long id) {
        courseService.removeCourse(id);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> activeCourse(@PathVariable Long id) {
        courseService.activeCourse(id);
        return ResponseEntity.noContent().build();
    }




}
