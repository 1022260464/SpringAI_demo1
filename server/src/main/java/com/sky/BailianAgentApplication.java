package com.sky;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // <--- 【关键】加上这个注解，让启动类也变成一个 Controller
public class BailianAgentApplication {
    public static void main(String[] args) {
        System.setProperty("spring.ai.dashscope.api-key", "sk-cca9801259d145958172ff0ea2a8816e");
        System.setProperty("spring.ai.dashscope.agent.app-id", "d648917b7f8f499cb3590a9ed5951fd8");
        System.setProperty("server.port", "9000");

        SpringApplication.run(BailianAgentApplication.class, args);
        System.out.println("====== 百炼/AI Agent 服务端启动成功 ======");
    }

    // --- 【关键】增加一个极简的测试接口 ---
    @GetMapping("/ping")
    public String ping() {
        return "Pong! Spring Boot Web 服务完全正常！";
    }
}