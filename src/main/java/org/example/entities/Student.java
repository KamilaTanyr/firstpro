package org.example.entities;

public class Student {

    public Student(){

    }
    public Student(String firstname, String lastname){
        this.firstname=firstname;
        this.lastname=lastname;
    }

    public String firstname;
    public String lastname;
    public int barcode;
    public float gpa;


    public String toString(){
        return this.firstname+" "+this.lastname+" "+ this.barcode+ " "+ this.gpa;
    }


}
