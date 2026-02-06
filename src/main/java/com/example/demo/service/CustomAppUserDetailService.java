package com.example.demo.service;

import com.example.demo.config.CustomUserDetails;
import com.example.demo.entity.ApplicationUser;
import com.example.demo.pojo.AppUserPojo;
import com.example.demo.repository.AppUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class CustomAppUserDetailService implements UserDetailsService {

    @Autowired
    private AppUserRepo appUserRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CustomAppUserDetailService(){

    }
    @Override
    public UserDetails loadUserByUsername (String username) throws UsernameNotFoundException {
        //employeeRepo.findById();

       Optional<ApplicationUser> opt= appUserRepo.findByUsername(username);
       if(opt.isPresent()){
           ApplicationUser appUser = opt.get();
           CustomUserDetails appUserDetails = new CustomUserDetails(appUser.getUsername(),appUser.getPassword(),appUser.getRoles());
           /*UserDetails userDetails = User
                   .withUsername(appUser.getUsername())
                   .password(appUser.getPassword())
                   .roles(appUser.getRoles())
                   .build();*/
           return appUserDetails;
       }
      throw new UsernameNotFoundException("User not found with name "+username);
    }

    public String addUser(AppUserPojo appUserPojo) {

        if (appUserPojo.getPassword() == null || appUserPojo.getPassword().isEmpty()) {
            return "Error: Password is required";
        }
        Optional<ApplicationUser> existingUserOpt = appUserRepo.findByUsername(appUserPojo.getUsername());

        if (existingUserOpt.isPresent()) {
            ApplicationUser existingUser = existingUserOpt.get();

            if (passwordEncoder.matches(appUserPojo.getPassword(), existingUser.getPassword())) {
                return "Error: Username and password already exist";
            } else {
                return "Error: Username already exists with a different password";
            }
        }

        String encodedPassword = passwordEncoder.encode(appUserPojo.getPassword());
        ApplicationUser applicationUser = new ApplicationUser(appUserPojo.getUsername(),encodedPassword,appUserPojo.getRoles());
        appUserRepo.save(applicationUser);
        return "user details-created Successfully";
    }


}
