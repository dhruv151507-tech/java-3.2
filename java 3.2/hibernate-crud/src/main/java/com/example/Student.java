
package com.example;
import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    private int marks;
    public Student() {}
    public Student(String name,int marks){ this.name=name; this.marks=marks; }
}
