package narxoz.endterm.mapper;

import narxoz.endterm.dto.ClubDto;
import narxoz.endterm.entity.ClubEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClubMapper {
    ClubDto toDto(ClubEntity entity);
    ClubEntity toEntity(ClubDto dto);
    List<ClubDto> toDtoList(List<ClubEntity> list);
    List<ClubEntity> toEntityList(List<ClubDto> list);
}
