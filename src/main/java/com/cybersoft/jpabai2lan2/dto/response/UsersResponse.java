package com.cybersoft.jpabai2lan2.dto.response;


import com.cybersoft.jpabai2lan2.Enum.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersResponse {

    private Long id;

    private String email;

    private Role role;

    private ProfileResponse profile;

}
