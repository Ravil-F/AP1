package user;

public class User{
    private String name_;
    private int age_;

    public User(String name, int age){
        name_ = name;
        age_ = age;
    }

    public int getAge(){
        return age_;
    }

    public String getName(){
        return name_;
    }
}