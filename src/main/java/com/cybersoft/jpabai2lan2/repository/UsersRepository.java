package com.cybersoft.jpabai2lan2.repository;

import com.cybersoft.jpabai2lan2.entity.UsersEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<UsersEntity,Long> {

    @EntityGraph(attributePaths = {"profile"})
    List<UsersEntity> findAll();


    List<UsersEntity> findByEmail(String email);

    boolean existsByEmail(String email);

}
