package com.felix.demo.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class BController {

    @Value("${server.port}")
    private String port;

    private static final Logger log = LoggerFactory.getLogger(BController.class);

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        log.info("/api/hello, port={}", port);
        return Map.of("service", "svc-b", "port", port, "time", System.currentTimeMillis());
    }

}
