package org.example.dto;

import org.example.enumerator.LeaveStatus;
import org.example.feature.model.UserInfo;

import javax.persistence.*;
import java.time.LocalDate;

public class LeaveRequestDTO {

    private Long id;
    private UserInfo user;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus status;
    private LocalDate createdAt;
    private LocalDate updatedAt;

}
