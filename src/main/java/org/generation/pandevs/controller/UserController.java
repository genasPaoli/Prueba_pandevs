package org.generation.pandevs.controller;


import org.apache.juli.logging.Log;
import org.generation.pandevs.exceptions.UserNotFoundException;
import org.generation.pandevs.model.User;
import org.generation.pandevs.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // Mapear getUsers()
    @GetMapping("/users")
    public List<User> findAll() {
        return userService.getUsers();
    }

    //Mapear createUser()
    /*@PostMapping("/new-user")
    public User saveUser(@RequestBody User newUser) {
        return userService.createUser(newUser);
    }*/
    @PostMapping("/new-user")
    public ResponseEntity<User> saveUser(@RequestBody User newUser) {
        // Recuperar el username y el email de un newUser usando getters y métodos JPA Query

        User userByUsername = userService.findByUsername(newUser.getUsername());
        User userByEmail = userService.findByEmail(newUser.getEmail());
        // Evaluar si los valores de una instancia ya existen
        // Implementar dos códigos de estado (409 y 201)
        if (userByUsername != null || userByEmail != null) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } else {
            //return new ResponseEntity<>(HttpStatus.CREATED);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(userService.createUser(newUser));
        }
    }

    // Mapear findById(200 y 404)
    @GetMapping("/user/{id}")
    public ResponseEntity<User> userFindById(@PathVariable Long id){
        try {
            return ResponseEntity.ok(userService.findById(id));
        } catch (UserNotFoundException e){
            //return ResponseEntity.notFound().build();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }

    }

    //Mappear deleteuser
    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<User> deleteById(@PathVariable Long id){
        try{
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
            // return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch(UserNotFoundException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // updateUser
    @PutMapping("/update-user/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable Long id){
        try{
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(userService.updateUser(user,id));
        }catch (UserNotFoundException e){
            return ResponseEntity
                    .notFound()
                    .build();
        }
    }

}