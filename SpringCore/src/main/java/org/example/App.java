package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

       Student student = new Student();
       Course course = new DSA(); //line no 13,14 Manual dependency Injection...
       student.setCourse(course);


       student.study();
    }
}
