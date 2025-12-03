package narxoz.endterm;

import narxoz.endterm.dto.StudentDto;
import narxoz.endterm.entity.CourseEntity;
import narxoz.endterm.entity.StudentEntity;
import narxoz.endterm.mapper.StudentMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentMapperTest {
    @Autowired
    private StudentMapper studentMapper;
    @Test
    void convertEntitytoDtoTest(){
        CourseEntity course = new CourseEntity(10L,"Match","desc", null);
        StudentEntity entity = new StudentEntity(1L, "Katya", "Shishkova", 20, "katya@example.com",course, null);
        StudentDto dto = studentMapper.toDto(entity);
        Assertions.assertNotNull(dto);
        Assertions.assertEquals("Katya", dto.getFirstNameDto());
        Assertions.assertEquals("Shishkova", dto.getLastNameDto());
        Assertions.assertEquals(20, dto.getAge());
        Assertions.assertEquals(null, dto.getEmail());
    }
    @Test
    void convertDtotoEntityTest(){
        StudentDto dto = new StudentDto(1L, "Katya","Shishkova", 20, "katya@example.com", null, null, null);
        StudentEntity entity = studentMapper.toEntity(dto);
        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getFirstNameDto(), entity.getFirstNameEntity());
        Assertions.assertEquals(dto.getLastNameDto(), entity.getLastNameEntity());
    }
}


