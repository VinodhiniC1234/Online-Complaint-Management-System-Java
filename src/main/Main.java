package main;

import java.util.Scanner;

import model.ComplaintCategory;
import model.ComplaintPriority;
import model.User;
import service.UserService;
import service.ComplaintService;


public class Main {

    static Scanner scanner = new Scanner(System.in);

    static UserService userService = new UserService();
    static ComplaintService complaintService = new ComplaintService();


    public static void main(String[] args) {


        System.out.println("==========================================");
        System.out.println(" Online Complaint Management System");
        System.out.println("==========================================");


        while (true) {

            System.out.println("\n1. Register User");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");


            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();



            switch(choice) {


                case 1:
                    registerUser();
                    break;


                case 2:
                    userLogin();
                    break;


                case 3:
                    adminLogin();
                    break;


                case 4:

                    System.out.println("Thank you for using Complaint Management System");
                    System.exit(0);


                default:

                    System.out.println("Invalid Choice");

            }

        }


    }



    // USER REGISTRATION

    static void registerUser(){


        System.out.println("\n--- User Registration ---");


        System.out.print("Enter Name: ");
        String name = scanner.nextLine();


        System.out.print("Enter Email: ");
        String email = scanner.nextLine();


        System.out.print("Enter Password: ");
        String password = scanner.nextLine();



        User user = userService.registerUser(
                name,
                email,
                password,
                "USER"
        );


        if(user != null){

            System.out.println("Registration Successful");
            System.out.println("User ID : " + user.getUserId());

        }
        else{

            System.out.println("Registration Failed");

        }

    }





    // USER LOGIN

    static void userLogin(){


        System.out.println("\n--- User Login ---");


        System.out.print("Enter Email: ");
        String email = scanner.nextLine();



        System.out.print("Enter Password: ");
        String password = scanner.nextLine();



        User user = userService.login(email,password);



        if(user != null){

            System.out.println("Login Successful");

            userMenu(user);

        }

        else{

            System.out.println("Invalid Login Details");

        }


    }





    // USER MENU


    static void userMenu(User user){


        while(true){


            System.out.println("\n--- USER DASHBOARD ---");


            System.out.println("1. Register Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Logout");


            System.out.print("Enter Choice: ");

            int choice=scanner.nextInt();
            scanner.nextLine();



            switch(choice){


                case 1:

                    submitComplaint(user);
                    break;



                case 2:

                    complaintService.viewUserComplaints(user.getUserId());
                    break;



                case 3:

                    return;



                default:

                    System.out.println("Invalid Option");

            }


        }


    }





    // SUBMIT COMPLAINT


    static void submitComplaint(User user){


        System.out.println("\n--- Complaint Registration ---");


        System.out.print("Enter Complaint Title: ");
        String title=scanner.nextLine();



        System.out.print("Enter Description: ");
        String description=scanner.nextLine();



        System.out.println("\nSelect Category");

        System.out.println("1. TECHNICAL");
        System.out.println("2. BILLING");
        System.out.println("3. SERVICE");
        System.out.println("4. PRODUCT");
        System.out.println("5. INFRASTRUCTURE");
        System.out.println("6. OTHER");


        int cat=scanner.nextInt();



        ComplaintCategory category =
                ComplaintCategory.values()[cat-1];



        System.out.println("\nSelect Priority");

        System.out.println("1. LOW");
        System.out.println("2. MEDIUM");
        System.out.println("3. HIGH");
        System.out.println("4. CRITICAL");


        int pri=scanner.nextInt();
        scanner.nextLine();



        ComplaintPriority priority =
                ComplaintPriority.values()[pri-1];



        complaintService.submitComplaint(
                user.getUserId(),
                title,
                description,
                category,
                priority
        );



        System.out.println("Complaint Registered Successfully");


    }






    // ADMIN LOGIN


    static void adminLogin(){


        System.out.println("\n--- Admin Login ---");


        System.out.print("Enter Admin Username: ");

        String username=scanner.nextLine();



        System.out.print("Enter Admin Password: ");

        String password=scanner.nextLine();




        if(username.equals("admin") &&
                password.equals("admin123")){


            System.out.println("Admin Login Successful");


            adminMenu();


        }

        else{


            System.out.println("Invalid Admin Credentials");


        }


    }







    // ADMIN MENU


    static void adminMenu(){


        while(true){


            System.out.println("\n--- ADMIN DASHBOARD ---");


            System.out.println("1. View All Complaints");

            System.out.println("2. Logout");



            System.out.print("Enter Choice: ");


            int choice=scanner.nextInt();
            scanner.nextLine();




            switch(choice){


                case 1:

                    complaintService.viewAllComplaints();

                    break;



                case 2:

                    return;



                default:

                    System.out.println("Invalid Option");


            }



        }



    }


}