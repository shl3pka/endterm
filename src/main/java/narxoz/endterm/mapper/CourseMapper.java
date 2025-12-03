package narxoz.endterm.mapper;

import narxoz.endterm.dto.CourseDto;
import narxoz.endterm.entity.CourseEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseDto toDto(CourseEntity courseEntity);

    CourseEntity toEntity(CourseDto courseDto);

    List<CourseDto> toDtoList(List<CourseEntity> courseEntityList);
    List<CourseEntity> toEntityList(List<CourseDto> courseDtoList);
}
