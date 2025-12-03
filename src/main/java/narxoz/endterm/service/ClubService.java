package narxoz.endterm.service;

import lombok.RequiredArgsConstructor;
import narxoz.endterm.dto.ClubDto;
import narxoz.endterm.entity.ClubEntity;
import narxoz.endterm.mapper.ClubMapper;
import narxoz.endterm.repository.ClubRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private final ClubMapper clubMapper;

    public void createClub(ClubDto dto) {
        ClubEntity entity = clubMapper.toEntity(dto);
        clubRepository.save(entity);
    }

    public List<ClubDto> getAll() {
        return clubMapper.toDtoList(clubRepository.findAll());
    }

    public ClubDto getById(Long id) {
        ClubEntity entity = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club not found"));
        return clubMapper.toDto(entity);
    }
}
