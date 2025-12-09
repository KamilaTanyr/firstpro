package org.example;

import org.example.entities.Student;

public class Main {
    public static void main(String[] args) {
       System.out.println("Hello world!");

       Student stud1= new Student("Kamila","Tanyrbergenova" );
       stud1.lastname="Tanyrbergenova Islyamovna";
       //stud1.firstname="Kamila";

       System.out.println(stud1.toString());
    }

}