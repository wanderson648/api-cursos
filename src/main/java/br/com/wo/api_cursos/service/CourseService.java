package br.com.wo.api_cursos.service;

import br.com.wo.api_cursos.exceptions.CourseNotFoundException;
import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.dto.CourseRequestDTO;
import br.com.wo.api_cursos.model.dto.CourseResponseDTO;
import br.com.wo.api_cursos.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO courseDTO) {
        Course course = courseRepository.save(new Course(courseDTO));
        return new CourseResponseDTO(course);
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses(String name, String category) {
        boolean isNameEmpty = (name == null || name.isBlank());
        boolean isCategoryEmpty = (category == null || category.isBlank());

        if (isNameEmpty && isCategoryEmpty) {
            return courseRepository.findAll();
        }

        return courseRepository.findByNameAndCategory(
                isNameEmpty ? "" : name,
                isCategoryEmpty ? "" : category
        );
    }

    @Transactional
    public void editCourse(Long id, CourseRequestDTO requestDTO) {
        var course = verificaSeCursoExiste(id);
        course.editCourse(requestDTO);
        courseRepository.save(course);
    }

    @Transactional
    public void removeCourse(Long id) {
        var course = verificaSeCursoExiste(id);
        courseRepository.delete(course);
    }

    @Transactional
    public void activeCourse(Long id) {
        var course = verificaSeCursoExiste(id);
        course.activeCourse();
        courseRepository.save(course);
    }

    private Course verificaSeCursoExiste(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Curso não encontrado"));
    }
}
