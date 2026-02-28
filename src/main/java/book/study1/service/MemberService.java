package book.study1.service;

import book.study1.dto.MemberRequest;
import book.study1.dto.MemberResponse;

import java.util.List;

public interface MemberService {

    MemberResponse create(MemberRequest request);

    MemberResponse getById(Long id);

    List<MemberResponse> getAll();

    MemberResponse update(Long id, MemberRequest request);

    void delete(Long id);
}