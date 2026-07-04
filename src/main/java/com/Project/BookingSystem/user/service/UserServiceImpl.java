package com.Project.BookingSystem.user.service;

import com.Project.BookingSystem.exception.BusinessException;
import com.Project.BookingSystem.exception.ResourceNotFoundException;
import com.Project.BookingSystem.user.dto.UserRequest;
import com.Project.BookingSystem.user.dto.UserResponse;
import com.Project.BookingSystem.user.entity.User;
import com.Project.BookingSystem.user.mapper.UserMapper;
import com.Project.BookingSystem.user.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService{
     private final UserRepository userRepository;
     private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserRequest request) {
        log.info("Creating user with email: {}", request.getEmail());
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new BusinessException("User with email already exists");
        }
        User user=userMapper.toEntity(request);
        User savedUser =userRepository.save(user);

        log.info("Created user with email: {}",request.getEmail());

        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly=true)
    public UserResponse getUserById(Long id) {
        User user=userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+ id));


        return userMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }


}
