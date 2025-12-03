package narxoz.endterm.service;

import lombok.RequiredArgsConstructor;
import narxoz.endterm.dto.StudentDto;
import narxoz.endterm.entity.ClubEntity;
import narxoz.endterm.entity.CourseEntity;
import narxoz.endterm.entity.StudentEntity;
import narxoz.endterm.mapper.StudentMapper;
import narxoz.endterm.repository.ClubRepository;
import narxoz.endterm.repository.CourseRepository;
import narxoz.endterm.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final CourseRepository courseRepository;
    private final ClubRepository clubRepository;

    public StudentDto getById(Long id){
        return studentMapper.toDto(studentRepository.findById(id).orElseThrow());
    }

    public List<StudentDto> getAll(){
        return studentMapper.toDtoList(studentRepository.findAll());
    }

    public void createStudent(StudentDto studentDto) {
        StudentEntity studentEntity = studentMapper.toEntity(studentDto);

        if (studentDto.getCourseId() != null) {
            CourseEntity course = courseRepository.findById(studentDto.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            studentEntity.setCourse(course);
        }

        if (studentDto.getClubIds() != null && !studentDto.getClubIds().isEmpty()) {
            Set<ClubEntity> clubs = studentDto.getClubIds().stream()
                    .map(id -> clubRepository.findById(id).orElseThrow(() -> new RuntimeException("Club not found: " + id)))
                    .collect(Collectors.toSet());
            studentEntity.setClubs(clubs);
        }

        studentRepository.save(studentEntity);
    }

    public void updateStudent(Long id, StudentDto studentDto) {
        StudentEntity existing = studentRepository.findById(id).orElseThrow();
        existing.setFirstNameEntity(studentDto.getFirstNameDto());
        existing.setLastNameEntity(studentDto.getLastNameDto());
        existing.setAge(studentDto.getAge());
        existing.setEmail(studentDto.getEmail());

        if (studentDto.getCourseId() != null) {
            CourseEntity course = courseRepository.findById(studentDto.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            existing.setCourse(course);
        } else {
            existing.setCourse(null);
        }

        if (studentDto.getClubIds() != null) {
            Set<ClubEntity> clubs = new HashSet<>();
            for (Long clubId : studentDto.getClubIds()) {
                ClubEntity club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Club not found"));
                clubs.add(club);
            }
            existing.setClubs(clubs);
        }

        studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
