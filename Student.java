import java.util.*;
public class Student {
    String name;
    int rollno;

    void display(){
        System.out.println(name);
        System.out.println(rollno);
    }
}

class StudentDemo{
    public static void main(String args[]){
        Student s1 = new Student ();

        s1.name = "Rahul";
        s1.rollno = 101 ;

        s1 .display();   
    }
}