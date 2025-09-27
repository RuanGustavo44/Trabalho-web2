package com.demo.demo.services;

import com.demo.demo.exception.UserNotFoundException;
import com.demo.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.demo.demo.model.User;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public User updateUser(Long id, String newUsername) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("usuario não econtrado"));
        user.setUsername(newUsername);
        return userRepository.save(user);
    }

    @Transactional
    public void deleteUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("usuário não encontrado para deletar"));
        userRepository.delete(user);
    }
}
