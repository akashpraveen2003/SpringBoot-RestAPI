package com.example.ecom_application.Service;

import com.example.ecom_application.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
@Service

public class UserService {
    List<User> users = new ArrayList<User>();

    public List<User> getUsers() {
        return users;
    }
    public List<User> addUser(User user) {
        users.add(user);
        return users;
    }
    public User getUser(long id) {
        for(User user:users){
            if(user.getId()==id){
                return user;
            }
        }
        return null;
    }
    public String updateUser(long id,User newuser) {
        for(User user:users){
            if(user.getId()==id){
                user.setFirstName(newuser.getFirstName());
                user.setLastName(newuser.getLastName());
                return "Updated user successfully";
            }
        }
        return "User kadalaiyae illaiyam!!!";
    }
    public String deleteUser(long id) {
        for(User user:users){
            if(user.getId()==id){
                users.remove(user);
                return "En melaiyae kai vachitala!!!";
            }
        }
        return "User kadalaiyae illaiyam!!!";
    }
}
