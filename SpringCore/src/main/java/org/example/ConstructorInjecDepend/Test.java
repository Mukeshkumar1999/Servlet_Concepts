package org.example.ConstructorInjecDepend;

public class Test {
    public static void main(String[] args) {
    Student2 student2 = new Student2(new MySql());   // constructor Injection
//        Student2 student2 = new Student2();
       // student2.courser2 = new JavaDeveloper();  // Field Injection.... this is use public variable
        student2.study();
    }
}
