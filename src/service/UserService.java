package service;


import model.User;
import repository.UserRepository;


public class UserService {


    private UserRepository userRepository;


    private int userCounter = 1;



    public UserService(){

        userRepository = new UserRepository();

    }



    // Register new user

    public User registerUser(
            String name,
            String email,
            String password,
            String role
    ){


        if(userRepository.findByEmail(email)!=null){

            System.out.println("Email already registered");

            return null;

        }



        User user = new User(
                userCounter++,
                name,
                email,
                password,
                role
        );



        userRepository.saveUser(user);



        return user;


    }





    // Login user


    public User login(
            String email,
            String password
    ){


        User user = userRepository.findByEmail(email);



        if(user!=null &&
                user.getPassword().equals(password)){


            return user;


        }



        return null;


    }





    // Retrieve user


    public User getUser(String email){


        return userRepository.findByEmail(email);


    }


}