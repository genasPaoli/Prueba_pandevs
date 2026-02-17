package org.generation.pandevs.service;

import jakarta.persistence.Id;
import org.generation.pandevs.exceptions.UserNotFoundException;
import org.generation.pandevs.model.User;
import org.generation.pandevs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
private final UserRepository userRepository;

@Autowired
    public UserService(UserRepository userRepository){
    this.userRepository = userRepository;

}

//Método para recuperar a todos los usuarios

public List<User> getUsers(){
    return userRepository.findAll();
}
//  Método para crear nuevas instancias
    public User createUser(User newUser){
    // Encriptado el pass del user

     String encryptedPassword = passwordEncoder.encode(newUser.getPassword());
        newUser.setPassword(encryptedPassword);



    return userRepository.save(newUser);
    }

    //finbyusername

    public User findByUsername(String username){
    return userRepository.findByUsername(username);
    }


    //findByEmail

    public User findByEmail(String email){
    return userRepository.findByEmail(email);
    }

    public User findById(Long id){
    return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(id));
    }
    //deleteUser by id

    public void deleteUser(Long id){
    if (userRepository.existsById(id)){
        userRepository.deleteById(id);
    } else {
        throw new UserNotFoundException(id);
    }
    }

    // updateUser
    public User updateUser(User user, Long id){
    return userRepository.findById(id)
            .map(userData ->{
                userData.setUsername(user.getUsername());
                userData.setEmail(user.getEmail());
                userData.setPassword(user.getPassword());
                return userRepository.save(userData);

            })
            .orElseThrow(() -> new UserNotFoundException(id));

    }

}
