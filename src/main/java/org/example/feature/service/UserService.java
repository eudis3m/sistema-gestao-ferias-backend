package org.example.feature.service;

import org.example.core.rest.patch.Patch;
import org.example.feature.model.UserInfo;
import org.example.feature.model.dto.RoleDto;
import org.example.feature.model.dto.UserDto;

import java.util.List;

public interface UserService {

    UserInfo saveUser(UserInfo user);

    UserInfo saveUserAndFlush(UserInfo user);

    UserInfo updateUser(Long id, UserDto dto);

    void removeUserById(Long id);

    List<UserInfo> getAllUser();

    UserInfo getUserByEmail(String email);

    UserInfo getUserById(Long id);

    UserInfo patchUser(Long id, Patch patch);

    boolean isEmailAlreadyExist(String email);

    UserInfo addUserRole(Long id, RoleDto dto);
}
