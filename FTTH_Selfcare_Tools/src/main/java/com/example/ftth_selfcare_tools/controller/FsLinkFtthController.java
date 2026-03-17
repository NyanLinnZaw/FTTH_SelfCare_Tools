package com.example.ftth_selfcare_tools.controller;

import com.example.ftth_selfcare_tools.dto.FtthUserDto;
import com.example.ftth_selfcare_tools.entity.FsLinkFtth;
import com.example.ftth_selfcare_tools.service.FsLinkFtthService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ftth")
public class FsLinkFtthController {

    private final FsLinkFtthService service;

    public FsLinkFtthController(FsLinkFtthService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<FsLinkFtth> getAllFtthAccounts() {
        return service.getAllUsers();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public FsLinkFtth getById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // CREATE
    @PostMapping
    public FsLinkFtth create(@RequestBody FsLinkFtth ftth) {
        return service.createUser(ftth);
    }

    // SEARCH
    @GetMapping("/search")
    public List<FtthUserDto> search(
            @RequestParam(required = false) String ftthAccountId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {

        LocalDateTime fromDateTime = fromDate != null ? fromDate.atStartOfDay() : null;
        LocalDateTime toDateTime = toDate != null ? toDate.atTime(23, 59, 59) : null;

        return service.searchAccounts(ftthAccountId, status, fromDateTime, toDateTime);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteUser(id);
    }

}
