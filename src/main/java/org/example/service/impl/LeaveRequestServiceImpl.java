package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.dto.LeaveRequestDTO;
import org.example.entity.LeaveRequest;
import org.example.enumerator.LeaveStatus;
import org.example.exception.BusinessException;
import org.example.feature.model.UserInfo;
import org.example.repository.LeaveRequestRepository;
import org.example.service.LeaveRequestService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;

    public Page<LeaveRequestDTO> validateNoOverlap(LeaveRequest request, UserInfo user) {
        boolean overlap = leaveRequestRepository.existsOverlappingLeave(
                user, request.getStartDate(), request.getEndDate()
        );
        if (overlap) {
            throw new BusinessException("Vacation period overlaps with another existing request (pending or approved)");
        }
        return null;
    }

    public LeaveRequest createLeaveRequest(LeaveRequest request, UserInfo requester) {
        validateNoOverlap(request, requester);
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new BusinessException("Start date must be before end date");
        }
        request.setUser(requester);
        return leaveRequestRepository.save(request);
    }

    public LeaveRequest approveLeaveRequest(Long id, UserInfo approver) {
        LeaveRequest request = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Request not found"));
        // check permissions (approver is admin or manager of request.user)
        if (request.getStatus() != LeaveStatus.PENDING) {
            throw new BusinessException("Only pending requests can be approved");
        }
        // Re-validate overlap with other requests (excluding itself)
        boolean overlap = leaveRequestRepository.existsOverlappingLeave(
                request.getUser(), request.getStartDate(), request.getEndDate()
        );
        if (overlap) {
            throw new BusinessException("Cannot approve: overlaps with another request");
        }
        request.setStatus(LeaveStatus.APPROVED);
        return leaveRequestRepository.save(request);
    }
}
