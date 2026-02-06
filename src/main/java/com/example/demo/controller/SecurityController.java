package com.example.demo.controller;

import com.example.demo.pojo.AppUserPojo;
import com.example.demo.service.CustomAppUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security/newuser")
public class SecurityController {

    @Autowired
    private CustomAppUserDetailService customAppUserDetailService;

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody AppUserPojo appUserPojo){
        return ResponseEntity.ok(customAppUserDetailService.addUser(appUserPojo));
    }
}
