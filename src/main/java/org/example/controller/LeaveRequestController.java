package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.LeaveRequestDTO;
import org.example.entity.LeaveRequest;
import org.example.enumerator.LeaveStatus;
import org.example.feature.model.UserInfo;
import org.example.service.LeaveRequestService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/leave-requests")
@RequiredArgsConstructor
public class LeaveRequestController {
    private final LeaveRequestService leaveService;

    @GetMapping
    public Page<LeaveRequestDTO> listRequests(@RequestBody  LeaveRequest leaveRequest,
                                              @AuthenticationPrincipal UserInfo currentUser) {
        // Se ADMIN: todos não rejeitados
        // Se MANAGER: requests dos seus colaboradores
        // Se COLLABORATOR: apenas os próprios
      return leaveService.validateNoOverlap(leaveRequest, currentUser);
    }

    @PostMapping
    public LeaveRequest create(@RequestBody @Valid LeaveRequest dto,
                                  @AuthenticationPrincipal UserInfo currentUser) {
        // COLLABORATOR só para si; ADMIN pode especificar userId
        return leaveService.createLeaveRequest(dto, currentUser);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public LeaveRequest updateStatus(@PathVariable Long id,
                                        @RequestParam LeaveStatus status,
                                        @AuthenticationPrincipal UserInfo currentUser) {
        // Manager só se request.user.manager == approver
       return leaveService.approveLeaveRequest(id, currentUser);
    }
}
