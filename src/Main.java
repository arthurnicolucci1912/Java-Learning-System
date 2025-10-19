import Users.User;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        //Make a JAVA LEARNING System
        Scanner sc = new Scanner(System.in);
        System.out.println("-------JAVA LEARNING SYSTEM--------");
        System.out.println("--------------Login----------------");
        System.out.println("Name: ");
        String name = sc.next();
        System.out.println("Email: ");
        String email = sc.next();
        System.out.println("Password: ");
        int password = sc.nextInt();

        User user = new User(name, email, password);

        boolean auth = false;

        for (int i = 0; i<3 ;i++){
            System.out.println("Welcome " + user.getName() + "!");
            System.out.println("Plaase insert your password: ");
            int inputPassword = sc.nextInt();

            if (inputPassword != user.getPassword()){
                System.out.println("Wrong credential! Attempts left: " + (2 - i));
            } else {
                System.out.println("Welcome to Java Learning");
                auth = true;
                break; //get off the loop
            }
        }
        // auth is a boolean => true or false
        if (auth){
            System.out.println("You're Connected!");
        } else {
            System.out.println("Account blocked! Too many failed attempts.");
        }
        sc.close();
    }
}

