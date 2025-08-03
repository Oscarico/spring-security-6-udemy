package com.osulaa.app_security.controllers;

import java.util.Collections;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/account")
public class AccountsController {

    @GetMapping
    public Map<String, String> account() {
        return Collections.singletonMap("msg", "account");
    }
}
