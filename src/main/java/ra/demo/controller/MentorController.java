package ra.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.model.dto.request.MentorRequest;
import ra.demo.model.dto.request.MentorUpdateRequest;
import ra.demo.model.dto.response.ApiDataResponse;
import ra.demo.model.dto.response.MentorResponse;
import ra.demo.service.MentorService;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
@RequiredArgsConstructor
public class MentorController {
    private final MentorService mentorService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<MentorResponse>>> getMentors() {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách mentor thành công", mentorService.getMentors(), null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{mentorId}")
    public ResponseEntity<ApiDataResponse<MentorResponse>> getMentorById(@PathVariable Long mentorId) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy thông tin mentor thành công", mentorService.getMentorById(mentorId), null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<MentorResponse>> insertMentor(@Valid @RequestBody MentorRequest mentorRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm mới mentor thành công", mentorService.insertMentor(mentorRequest), null, HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{mentorId}")
    public ResponseEntity<ApiDataResponse<MentorResponse>> updateMentor(@PathVariable Long mentorId, @Valid @RequestBody MentorUpdateRequest mentorUpdateRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Cập nhật mentor thành công", mentorService.updateMentor(mentorId, mentorUpdateRequest), null, HttpStatus.OK), HttpStatus.OK);
    }
}
