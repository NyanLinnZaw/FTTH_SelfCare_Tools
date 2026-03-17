package com.example.ftth_selfcare_tools.controller;

import com.example.ftth_selfcare_tools.entity.FsLinkFtth;
import com.example.ftth_selfcare_tools.entity.FsUsers;
import com.example.ftth_selfcare_tools.service.FsLinkFtthService;
import com.example.ftth_selfcare_tools.service.FsUsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class FsUsersController {

    private final FsUsersService service;

    public FsUsersController(FsUsersService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<FsUsers> getAllFtthAccounts() {
        return service.getAllUsers();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public FsUsers getById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // CREATE
    @PostMapping
    public FsUsers create(@RequestBody FsUsers users) {
        return service.createUser(users);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteUser(id);
    }
}
