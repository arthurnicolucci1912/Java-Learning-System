package Users;

public class User {
    private String name;
    private String email;
    private int password;

    public User(String name, String email, int password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    //get
    public String getName(){
        return name;
    }

    //set
    public void setName(String name){
        this.name = name;
    }

    //getEmail
    public String getEmail(){
        return email;
    }

    //setEmail
    public void setEmail(String email){
        this.email = email;
    }

    //getPassword
    public int getPassword(){
        return password;
    }

    //setPassword
    public void setPassword(int password){
        this.password = password;
    }

    //print
    public void PrintUser(){
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}



