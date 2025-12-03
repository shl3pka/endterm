package narxoz.endterm.mapper;

import narxoz.endterm.dto.StudentDto;
import narxoz.endterm.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "firstNameDto", source = "firstNameEntity")
    @Mapping(target = "lastNameDto", source = "lastNameEntity")
    @Mapping(target = "courseId", source = "course.id")
    @Mapping(target = "courseName", source = "course.name")
    StudentDto toDto(StudentEntity studentEntity);

    @Mapping(target = "firstNameEntity", source = "firstNameDto")
    @Mapping(target = "lastNameEntity", source = "lastNameDto")

    StudentEntity toEntity(StudentDto studentDto);

    List<StudentEntity> toEntityList(List<StudentDto> studentDtoList);
    List<StudentDto> toDtoList(List<StudentEntity> studentEntityList);
}
