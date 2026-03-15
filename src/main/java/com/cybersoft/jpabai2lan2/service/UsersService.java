package com.cybersoft.jpabai2lan2.service;

import com.cybersoft.jpabai2lan2.dto.response.ProfileResponse;
import com.cybersoft.jpabai2lan2.dto.response.UsersResponse;
import com.cybersoft.jpabai2lan2.entity.ProfilesEntity;
import com.cybersoft.jpabai2lan2.entity.UsersEntity;
import com.cybersoft.jpabai2lan2.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService {
    private final UsersRepository usersRepository;


    public List<UsersResponse> getAllUsers() {
        List<UsersEntity> usersEntities = usersRepository.findAll();

        return usersEntities.stream().map(usersEntity -> {
            UsersResponse usersResponse = new UsersResponse();
            usersResponse.setId(usersEntity.getId());
            usersResponse.setEmail(usersEntity.getEmail());
            usersResponse.setRole(usersEntity.getRole());
            ProfilesEntity profilesEntity = usersEntity.getProfile();
            if (profilesEntity != null) {
                ProfileResponse profileResponse = new ProfileResponse();
                profileResponse.setId(profilesEntity.getId());
                profileResponse.setFullname(profilesEntity.getFullname());
                profileResponse.setAddress(profilesEntity.getAddress());
                profileResponse.setPhone(profilesEntity.getPhone());
                usersResponse.setProfile(profileResponse);
            }
            return usersResponse;
        }).toList();
    }

    public List<UsersResponse> getUsersByEmail(String email) {
        List<UsersEntity> usersEntities = usersRepository.findByEmail(email);

        return usersEntities.stream().map(usersEntity -> {
            UsersResponse usersResponse = new UsersResponse();
            usersResponse.setId(usersEntity.getId());
            usersResponse.setEmail(usersEntity.getEmail());
            usersResponse.setRole(usersEntity.getRole());
            ProfilesEntity profilesEntity = usersEntity.getProfile();
            if (profilesEntity != null) {
                ProfileResponse profileResponse = new ProfileResponse();
                profileResponse.setId(profilesEntity.getId());
                profileResponse.setFullname(profilesEntity.getFullname());
                profileResponse.setAddress(profilesEntity.getAddress());
                profileResponse.setPhone(profilesEntity.getPhone());
                usersResponse.setProfile(profileResponse);
            }
            return usersResponse;
        }).toList();
    }

    public boolean existsByEmail(String email) {
        return usersRepository.existsByEmail(email);
    }

}
