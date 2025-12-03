package narxoz.endterm.service;

import lombok.RequiredArgsConstructor;
import narxoz.endterm.dto.CourseDto;
import narxoz.endterm.entity.CourseEntity;
import narxoz.endterm.mapper.CourseMapper;
import narxoz.endterm.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseDto getById(Long id) {
        return courseMapper.toDto(courseRepository.findById(id).orElseThrow());
    }

    public List<CourseDto> getAll() {
        return courseMapper.toDtoList(courseRepository.findAll());
    }

    public void createCourse(CourseDto dto) {
        CourseEntity entity = courseMapper.toEntity(dto);
        courseRepository.save(entity);
    }

    public void updateCourse(Long id, CourseDto dto) {
        CourseEntity existing = courseRepository.findById(id).orElseThrow();
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        courseRepository.save(existing);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
