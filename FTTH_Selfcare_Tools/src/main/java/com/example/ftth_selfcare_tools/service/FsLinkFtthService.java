package com.example.ftth_selfcare_tools.service;

import com.example.ftth_selfcare_tools.dto.FtthUserDto;
import com.example.ftth_selfcare_tools.entity.FsLinkFtth;
import com.example.ftth_selfcare_tools.repository.FsLinkFtthRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class FsLinkFtthService {

    private final FsLinkFtthRepository repository_link_ftth;

    //private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    public FsLinkFtthService(FsLinkFtthRepository repository_link_ftth) {
        this.repository_link_ftth = repository_link_ftth;
    }

    // CREATE
    public FsLinkFtth createUser(FsLinkFtth user) {
        return repository_link_ftth.save(user);
    }

    // READ ALL
    public List<FsLinkFtth> getAllUsers() {
        return repository_link_ftth.findAll();
    }

    // READ BY ID
    public FsLinkFtth getUserById(Long id) {
        Optional<FsLinkFtth> user = repository_link_ftth.findById(id);
        return user.orElse(null);
    }

    // SEARCH
    public List<FtthUserDto> searchAccounts(String ftthAccountId,
                                            String status,
                                            LocalDateTime fromDate,
                                            LocalDateTime toDate) {

        //String fromDateStr = fromDate.format(DATE_FORMATTER);
        //String toDateStr = toDate.format(DATE_FORMATTER);

        return repository_link_ftth.search(ftthAccountId, status, fromDate, toDate);
    }


    // DELETE
    public void deleteUser(Long id) {
        repository_link_ftth.deleteById(id);
    }

}
