package vn.iotstar.controller;

import org.springframework.web.bind.annotation.*;
import vn.iotstar.entity.UserInfo;
import vn.iotstar.service.UserInfoDetailService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserInfoDetailService service;

    public UserController(UserInfoDetailService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String addUser(@RequestBody UserInfo userInfo) {
        return service.addUser(userInfo);
    }
}