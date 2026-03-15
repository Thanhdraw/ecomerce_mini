package com.cybersoft.jpabai2lan2.controller;


import com.cybersoft.jpabai2lan2.dto.response.UsersResponse;
import com.cybersoft.jpabai2lan2.service.UsersService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @GetMapping
    public ResponseEntity<List<UsersResponse>> getAllUsers() {
        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @GetMapping("/search")
    public ResponseEntity<List<UsersResponse>> searchUsersByEmail(@RequestParam String email) {
        return ResponseEntity.ok(usersService.getUsersByEmail(email));
    }

    @GetMapping("/exist")
    public ResponseEntity<?> existsByEmail(@RequestParam String email) {
        return ResponseEntity.ok(usersService.existsByEmail(email));
    }
}
