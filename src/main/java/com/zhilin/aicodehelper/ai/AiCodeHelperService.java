package com.zhilin.aicodehelper.ai;

import dev.langchain4j.service.SystemMessage;
import org.springframework.stereotype.Service;

@Service
public interface AiCodeHelperService {


    @SystemMessage(fromResource = "system-proment.txt")
    String chat(String Message);

}
