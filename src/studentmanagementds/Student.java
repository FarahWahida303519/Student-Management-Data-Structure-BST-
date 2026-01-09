package studentmanagementds;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Student implements Comparable<Student> {

    private String matricNo;
    private String name;
    private String course;
    private int age;

    public Student(String matricNo, String name, String course, int age) {
        this.matricNo = matricNo;
        this.name = name;
        this.course = course;
        this.age = age;
    }

    public String getMatricNo() {
        return matricNo;
    }

    public int compareTo(Student other) {
        return this.matricNo.compareTo(other.matricNo);
    }

    public String toString() {
        return "\nMatric : " + matricNo + "\n" +
                "Name   : " + name + "\n" +
                "Course : " + course + "\n" +
                "Age    : " + age+"\n" +
                "======================";
                
    }
}
