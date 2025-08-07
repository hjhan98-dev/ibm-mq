package com.hj.test.ibmmq.controller;

import com.hj.test.ibmmq.service.MQSendService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MQSendController {
    private final MQSendService mqSendService;

    @PostMapping("/ibm/mq/send")
    public boolean putMessage(@RequestParam String message) {
        return mqSendService.sendMessage(message);
    }
}
