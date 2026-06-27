package ra.demo.service;

import ra.demo.model.dto.request.MentorRequest;
import ra.demo.model.dto.request.MentorUpdateRequest;
import ra.demo.model.dto.response.MentorResponse;

import java.util.List;

public interface MentorService {
    List<MentorResponse> getMentors();

    MentorResponse getMentorById(Long mentorId);

    MentorResponse insertMentor(MentorRequest mentorRequest);

    MentorResponse updateMentor(Long mentorId, MentorUpdateRequest mentorUpdateRequest);
}
