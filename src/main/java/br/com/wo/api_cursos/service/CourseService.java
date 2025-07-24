package br.com.wo.api_cursos.service;

import br.com.wo.api_cursos.model.Course;
import br.com.wo.api_cursos.model.dto.CourseRequestDTO;
import br.com.wo.api_cursos.model.dto.CourseResponseDTO;
import br.com.wo.api_cursos.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO courseDTO) {
        Course course = courseRepository.save(new Course(courseDTO));
        return new CourseResponseDTO(course);
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses(String name, String category) {
        if (name.isEmpty() || category.isEmpty()) {
            return courseRepository.findAll();
        }
        return courseRepository.findByNameAndCategory(name, category);
    }

    @Transactional
    public void editCourse(Long id, CourseRequestDTO requestDTO) {
       Course course = courseRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

       course.editCourse(requestDTO);
       courseRepository.save(course);
    }

    @Transactional
    public void removeCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
        courseRepository.delete(course);
    }

    @Transactional
    public void activeCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        course.activeCourse();
        courseRepository.save(course);
    }
}
