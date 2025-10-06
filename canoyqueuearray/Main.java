/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canoyqueuearray;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue(5);
        q.enqueue(new Student(101, "Canoy", "Computer Science"));
        q.enqueue(new Student(102, "Canoy", "Information Techology"));
        q.enqueue(new Student(103, "Canoy", "Engineering"));
        
        q.display();
        
        System.out.println("\nDequeued: " + q.dequeue());
        q.display();
    }

} 
       