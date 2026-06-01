package org.example.service;

import org.example.dto.LeaveRequestDTO;
import org.example.entity.LeaveRequest;
import org.example.feature.model.UserInfo;
import org.springframework.data.domain.Page;

public interface LeaveRequestService {
    Page<LeaveRequestDTO> validateNoOverlap(LeaveRequest request, UserInfo user);
    LeaveRequest createLeaveRequest(LeaveRequest request, UserInfo requester);

    LeaveRequest approveLeaveRequest(Long id, UserInfo approver);
}
