package com.zhilin.aicodehelper.ai;


import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AicCdeHelperTest {

    @Resource
    private  AicCdeHelper aicCdeHelper;

    @Test
    void chat() {

        aicCdeHelper.chat("你好，我是志林，以后你做我的好伙伴");

    }
}