package repository;

import java.util.ArrayList;

import model.User;


public class UserRepository {


    private ArrayList<User> users = new ArrayList<>();


    // Save user

    public void saveUser(User user){

        users.add(user);

    }



    // Find user by email

    public User findByEmail(String email){


        for(User user : users){


            if(user.getEmail().equals(email)){

                return user;

            }

        }


        return null;

    }



    // Get all users

    public ArrayList<User> getAllUsers(){

        return users;

    }



}