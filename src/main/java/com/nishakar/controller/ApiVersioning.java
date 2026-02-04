package com.nishakar.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/hello")
public class ApiVersioning {

    // Header versioning
    @GetMapping(version = "1")
    public String helloWorldHeaderVersioning() {
        return "Hello World, Header Versioning 1";
    }

    @GetMapping(version = "2")
    public String helloWorldNishakarHeaderVersioning() {
        return "Hello World Nishakar, Header Versioning 2";
    }

    // Query Param Versioning
    @GetMapping(params = "version=1")
    public String helloWorldQueryParamVersioning() {
        return "Hello World, QueryParam Version 1";
    }

    @GetMapping(params = "version=2")
    public String helloWorldNishakarQueryParamVersioning() {
        return "Hello World Nishakar, QueryParam Version 2";
    }

    // Path Segment Versioning, not working need to fix
    /*@GetMapping(value = "/{version}", version = "v1")
    public String helloWorldPathVersioning() {
        return "Hello World, Path Segment Versioning 1";
    }

    @GetMapping(value = "/{version}", version = "v2")
    public String helloWorldNishakarPathVersioning() {
        return "Hello World Nishakar, Path Segment Versioning 2";
    }*/

}
