package com.zhilin.aicodehelper.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class AiCodeHelperFactoryTest {


    @Resource
    private AiCodeHelperService AiCodeHelperService;

    @Test
    void aiCodeHelperService() {
        String message = AiCodeHelperService.chat("你好 你有什么功能");
        System.out.println(message);

    }
}