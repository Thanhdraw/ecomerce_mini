package com.cybersoft.jpabai2lan2.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profiles")
public class ProfilesEntity {
    @Id
    private Long id;

    private String fullname;
    private String address;
    private String phone;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private UsersEntity user;

}
