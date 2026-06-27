package ra.demo.model.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MentorUpdateRequest {
    @Size(max = 100, message = "Bộ môn/Khoa không được vượt quá 100 ký tự")
    private String department;

    @Size(max = 50, message = "Học hàm/học vị không được vượt quá 50 ký tự")
    private String academicRank;
}
