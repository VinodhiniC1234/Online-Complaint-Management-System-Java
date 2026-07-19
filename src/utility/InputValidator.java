package utility;



public class InputValidator {



    // Check empty input


    public static boolean isEmpty(String value){


        return value == null ||
                value.trim().isEmpty();


    }






    // Validate email


    public static boolean isValidEmail(
            String email
    ){


        return email.contains("@")
                &&
                email.contains(".");


    }







    // Validate password


    public static boolean isValidPassword(
            String password
    ){


        return password.length() >= 6;


    }



}