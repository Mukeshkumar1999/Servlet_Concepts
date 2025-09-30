package org.example;

public class Student {

    private Course course ;
     // dependency injection....
    // 1. setter injection ...

    public void setCourse(Course course) {
        this.course = course;
    }

    public void study(){
        int start = course.rollNo();
        if(start >= 1){
            System.out.println("Journey start !!");
        }else{
            System.out.println("Payment failed !!");
        }
    }
}
