package org.example.feature.repository;

import org.example.feature.model.Privilege;
import org.example.feature.model.enums.PrivilegeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {
    Privilege findByType(PrivilegeEnum type);
}
