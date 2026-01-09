package com.felix.demo.api;

import com.felix.demo.client.SvcBClient;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AController {

    private static final Logger log = LoggerFactory.getLogger(AController.class);

    @Resource
    private SvcBClient svcBClient;

    @GetMapping("/call-b")
    public Map<String, Object> callB() {
        try {
            return svcBClient.hello();
        } catch (Exception e) {
            // 👇 这就是你要的“被吸收的失败”
            log.error("Feign call to svc-b FAILED (will be absorbed by upper layer)", e);
            throw e; // 直连 svc-a 时你能看到失败
        }
    }
}
