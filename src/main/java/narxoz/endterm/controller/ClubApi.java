package narxoz.endterm.controller;
import lombok.RequiredArgsConstructor;
import narxoz.endterm.dto.ClubDto;
import narxoz.endterm.service.ClubService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/club")
public class ClubApi {

    private final ClubService clubService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ClubDto clubDto) {
        clubService.createClub(clubDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(clubService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return new ResponseEntity<>(clubService.getById(id), HttpStatus.OK);
    }
}
