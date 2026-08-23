package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor /*no need autowired. This is to inject the repository dependency*/
public class UserService {

    /*without jpa*/
//    private final List<User> userList = new ArrayList<>(); //in memory storage

    /*with jpa*/
    private final UserRepository userRepository;

    public List<User> getUsers(){

        /*with jpa*/
        return userRepository.findAll();

        /*without jpa*/
//        return  userList;
    }

    public  User saveUser(String name){

        /*with jpa*/
        User user = new User();
        user.setName(name);
        return userRepository.save(user);

        /*without jpa*/
//        User user = new User(id,name);
//        userList.add(user);
//        return user;
    }

    public User updateUser(Integer id, User user){

        /*with jpa*/
        Optional<User> usr = userRepository.findById(id);
        if(usr.isPresent()){
            User userFound = usr.get();
            userFound.setName(user.getName());
            return userRepository.save(userFound);
        }
        return null;

        /*without jpa*/
//        Optional<User> usr =  userList.stream().filter(u->u.getId().equals(id)).findFirst();
//        if(usr.isPresent()){
//            User userFound = usr.get();
//            userFound.setName(user.getName());
//            return userFound;
//        }
//        return null;
    }

    public void deleteUser(Integer id){

        /*with jpa*/
        userRepository.deleteById(id);

        /*without jpa*/
//        userList.removeIf(u->u.getId().equals(id));
    }


}
