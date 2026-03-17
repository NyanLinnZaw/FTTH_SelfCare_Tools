package com.example.ftth_selfcare_tools.controller;

import com.example.ftth_selfcare_tools.service.FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final FileService fileService;

    public AccountController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<List<String>> uploadFile(@RequestParam("file") MultipartFile file) {

        List<String> accounts = fileService.extractAccounts(file);

        return ResponseEntity.ok(accounts);
    }
}
