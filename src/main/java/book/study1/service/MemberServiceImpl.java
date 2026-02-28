package book.study1.service;

import book.study1.dto.MemberRequest;
import book.study1.dto.MemberResponse;
import book.study1.entity.Address;
import book.study1.entity.Member;
import book.study1.exception.ResourceNotFoundException;
import book.study1.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository repository;

    @Override
    public MemberResponse create(MemberRequest request) {
        Member member = mapToEntity(request);
        Member saved = repository.save(member);
        return mapToResponse(saved);
    }

    @Override
    public MemberResponse getById(Long id) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
        return mapToResponse(member);
    }

    @Override
    public List<MemberResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MemberResponse update(Long id, MemberRequest request) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));

        member.setName(request.getName());
        member.setGsm(request.getGsm());
        member.setMembershipStartDate(request.getMembershipStartDate());
        member.setMembershipExpiryDate(request.getMembershipExpiryDate());
        member.setProfilePhotoUrl(request.getProfilePhotoUrl());
        member.setSubscriptionFeePaid(request.isSubscriptionFeePaid());

        Address address = new Address();
        address.setAddress(request.getAddress());
        address.setPostcode(request.getPostcode());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());

        member.setAddress(address);

        Member updated = repository.save(member);
        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));

        repository.delete(member);
    }

    // =======================
    // MAPPERS
    // =======================

    private Member mapToEntity(MemberRequest request) {
        Member member = new Member();

        member.setName(request.getName());
        member.setGsm(request.getGsm());
        member.setMembershipStartDate(request.getMembershipStartDate());
        member.setMembershipExpiryDate(request.getMembershipExpiryDate());
        member.setProfilePhotoUrl(request.getProfilePhotoUrl());
        member.setSubscriptionFeePaid(request.isSubscriptionFeePaid());

        Address address = new Address();
        address.setAddress(request.getAddress());
        address.setPostcode(request.getPostcode());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());

        member.setAddress(address);

        return member;
    }

    private MemberResponse mapToResponse(Member member) {
        MemberResponse response = new MemberResponse();

        response.setId(member.getId());
        response.setName(member.getName());
        response.setGsm(member.getGsm());

        if (member.getAddress() != null) {
            response.setAddress(member.getAddress().getAddress());
            response.setPostcode(member.getAddress().getPostcode());
            response.setCity(member.getAddress().getCity());
            response.setState(member.getAddress().getState());
            response.setCountry(member.getAddress().getCountry());
        }

        response.setMembershipStartDate(member.getMembershipStartDate());
        response.setMembershipExpiryDate(member.getMembershipExpiryDate());
        response.setProfilePhotoUrl(member.getProfilePhotoUrl());
        response.setSubscriptionFeePaid(member.isSubscriptionFeePaid());

        return response;
    }
}