package org.example.repository;


import org.example.entity.LeaveRequest;
import org.example.feature.model.UserInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    Page<LeaveRequest> findByUser(UserInfo user, Pageable pageable);

    @Query("SELECT l FROM LeaveRequest l WHERE l.user IN :users AND l.status != 'REJECTED'")
    Page<LeaveRequest> findByUsers(@Param("users") List<UserInfo> users, Pageable pageable);

    @Query("SELECT l FROM LeaveRequest l WHERE l.status != 'REJECTED'")
    Page<LeaveRequest> findAllNonRejected(Pageable pageable);

    @Query("SELECT COUNT(l) > 0 FROM LeaveRequest l WHERE l.user != :excludeUser AND l.status != 'REJECTED' " +
            "AND ((l.startDate <= :endDate AND l.endDate >= :startDate))")
    boolean existsOverlappingLeave(@Param("excludeUser") UserInfo excludeUser,
                                   @Param("startDate") LocalDate startDate,
                                   @Param("endDate") LocalDate endDate);
}
