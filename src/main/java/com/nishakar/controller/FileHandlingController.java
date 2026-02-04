package com.nishakar.controller;

import com.nishakar.client.FileServiceHttpClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@AllArgsConstructor
public class FileHandlingController {

    private final FileServiceHttpClient fileServiceHttpClient;

    @GetMapping("/file/handle")
    public String hello() {
        log.info("FileHandlingController -> hello() !");
        return fileServiceHttpClient.hello();
    }
}
