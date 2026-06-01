package org.example.feature.repository;

import org.example.feature.model.Role;
import org.example.feature.model.enums.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByType(RoleEnum type);
}
