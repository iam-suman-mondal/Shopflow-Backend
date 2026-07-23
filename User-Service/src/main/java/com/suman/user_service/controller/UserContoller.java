//package com.suman.user_service.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.suman.user_service.dto.LoginDto;
//import com.suman.user_service.entity.User;
//import com.suman.user_service.service.UserService;
//
//@RestController
//@RequestMapping("/api/users")
//public class UserContoller {
//
//	@Autowired
//	private UserService userService;
//	
//    @PostMapping
//    public ResponseEntity<User> addUser(@RequestBody User user) {
//        User savedUser = userService.addUser(user);
//        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
//    }
//
//    @PostMapping("/get")
//    public ResponseEntity<User> getUserByEmailAndPassword(@RequestBody LoginDto dto) {
//        User user = userService.getUser(dto.email(), dto.password());
//        return ResponseEntity.ok(user);
//    }
//	
//}
