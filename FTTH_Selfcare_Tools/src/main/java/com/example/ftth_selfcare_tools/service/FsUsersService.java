package com.example.ftth_selfcare_tools.service;

import com.example.ftth_selfcare_tools.entity.FsUsers;
import com.example.ftth_selfcare_tools.repository.FsUsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FsUsersService {

    private final FsUsersRepository repository_user;

    public FsUsersService(FsUsersRepository repository_user) {
        this.repository_user = repository_user;
    }

    // CREATE
    public FsUsers createUser(FsUsers user) {
        return repository_user.save(user);
    }

    // READ ALL
    public List<FsUsers> getAllUsers() {
        return repository_user.findAll();
    }

    // READ BY ID
    public FsUsers getUserById(Long id) {
        Optional<FsUsers> user = repository_user.findById(id);
        return user.orElse(null);
    }

    // DELETE
    public void deleteUser(Long id) {
        repository_user.deleteById(id);
    }
}
