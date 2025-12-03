package narxoz.endterm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String firstNameDto;
    private String lastNameDto;
    private int age;
    private String email;
    private String courseName;
    private Long courseId;
    private Set<Long> clubIds;
}
