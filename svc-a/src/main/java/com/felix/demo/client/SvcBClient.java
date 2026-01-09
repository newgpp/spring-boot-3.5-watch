package com.felix.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@FeignClient(name = "svc-b", path = "/api")
public interface SvcBClient {

    @GetMapping("/hello")
    Map<String, Object> hello();
}
