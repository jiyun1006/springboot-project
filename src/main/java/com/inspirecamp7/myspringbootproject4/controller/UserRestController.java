package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {
    private final UserRepository userRepository;

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user) {
        return userRepository.save(user);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserEntity> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public UserEntity getUserById(@PathVariable Long id) {
        Optional<UserEntity> optionalUser = userRepository.findById(id);
        UserEntity user = getOrElseThrow(optionalUser);
        return user;

    }

    private UserEntity getOrElseThrow(Optional<UserEntity> optionalUser) {
        return optionalUser.orElseThrow(
                () -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{email}/")
    public UserEntity getUserByEmail(@PathVariable String email) {
        return getOrElseThrow(userRepository.findByEmail(email));
    }

    @PatchMapping("/{email}/")
    public UserEntity updateUser(@PathVariable String email, @RequestBody UserEntity userDetail) {
        UserEntity userByEmail = getOrElseThrow(userRepository.findByEmail(email));

        //setter method 호출
        userByEmail.setName(userDetail.getName());
        return userRepository.save(userByEmail);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        UserEntity user = getOrElseThrow(userRepository.findById(id));
        userRepository.delete(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

}
