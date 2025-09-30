package org.example.ConstructorInjecDepend;

public class Student2 {

    private Courser2 courser2;

    public Student2() {
    }

    public Student2(Courser2 courser2) {
        this.courser2 = courser2;
    }

    public void study(){
        int start = courser2.rollNo();
        if(start>= 1){
            System.out.println("Journey Start");
        }else{
            System.out.println("Payment Failed");
        }
    }
}
