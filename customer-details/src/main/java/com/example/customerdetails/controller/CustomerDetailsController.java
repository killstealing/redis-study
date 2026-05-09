package com.example.customerdetails.controller;

import com.example.customerdetails.controller.request.UserRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class CustomerDetailsController {

    @Value("${user.userName}")
    private String userName;

    @Value("${user.password}")
    private String password;

    /**
     * 简单 GET，用于连通性 / 接口测试。
     * 示例：GET /test 或 GET /test?name=foo
     */
    @GetMapping("/test")
    public Map<String, String> testGet(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return Map.of("status", "ok", "message", "GET test endpoint", "name", name);
        }
        return Map.of("status", "ok", "message", "GET test endpoint");
    }

    @GetMapping("/login")
    public String login(@RequestParam String userName, @RequestParam String passWord){
        if(userName.equalsIgnoreCase(this.userName)&&passWord.equalsIgnoreCase(this.password)){
            return "Login successfully!";
        }
        return "Login failed, please enter correct userName, password!";
    }

    @PostMapping("/helloPost")
    public String helloPost(@RequestBody UserRequest userRequest){
        System.out.println(userRequest);
        return userRequest.toString();
    }
}
