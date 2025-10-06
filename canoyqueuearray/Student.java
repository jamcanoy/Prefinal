/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canoyqueuearray;

/**
 *
 * @author User
 */
public class Student {
   int ID;
   String Name;
   String Program;
   
   Student(int ID, String Name, String Program) {
       this.ID = ID;
       this.Name = Name;
       this.Program = Program;
   }
   
    @Override
    public String toString() {
        return "ID: " + ID + ", Name: " + Name + ", Program: " + Program;
    }
    
}


    

   


   

