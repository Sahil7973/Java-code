import java.*;
class constructor {
    int age;
    String name;
    int marks;
    String job;

    constructor(){
        this.name = "Sahil";
        this.age = 20;
        System.out.println("hii");
    }

    //paramerterized constructor
    constructor(int age, String name, int marks, String job){
        this.name = name;
        this.job = job;
        this.age = age;
        this.marks = marks;
    }

    //copy constructor(deep shallow -> copy each and every data from the constructor)
    constructor(constructor newConstructor){
        this.age = newConstructor.age;
        this.job = newConstructor.job;
        this.marks = newConstructor.marks;
        this.name = newConstructor.name;
    }
}
public class main{
    public static void main(String args[]){
        //default constructor
        constructor c = new constructor();
        // System.out.println(c.name);

        //paarameterized constructor
        constructor c1 = new constructor(17, "Rohan", 52,"SDE");
        System.out.println(c1.job);
        System.out.println(c1.age);

        //copy constructor by deep shallow -> copies all the information
        constructor c2 = new constructor(c1);
        c1.age = 21;
        System.out.println("copy");
        System.out.println(c2.age);
        System.out.println(c1.age);

        //copy constructor with refference
        constructor c3 = c1;
        
        System.out.println("referrence");
        System.out.println(c3.age);
        System.out.println(c1.age);
    }
}