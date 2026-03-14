package org.lawaiservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LawAiServiceApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("测试环境变量是否生效");
        System.out.println(System.getenv("OPENAI_API_KEY"));
        System.out.println(System.getenv("DB_PASSWORD"));
        System.out.println(System.getenv("OSS_ACCESS_KEY_ID"));

    }

}
