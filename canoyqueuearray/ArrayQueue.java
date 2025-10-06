/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package canoyqueuearray;

/**
 *
 * @author User
 */
public class ArrayQueue {
     private Student[] queue;
   private int front, rear, size, capacity;
   
   ArrayQueue(int capacity) {
       this.capacity = capacity;
       queue = new Student[capacity];
       front = size = 0;
       rear = capacity - 1;
   }
   
   boolean isEmpty(){
       return size == 0;
   }
   
   boolean isFull(){
       return size == capacity;
   }
   
   void enqueue(Student s){
       if (isFull()) {
           System.out.println("Queue isfull");
           return;
       }
       rear = (rear + 1) % capacity;
       queue[rear] = s;
       size++;
   }
   
   Student dequeue() {
       if (isEmpty()) {
           System.out.println("Queue isEmpty!");
           return null;
       }
       Student item = queue[front];
       front = (front + 1) % capacity;
       size--;
       return item;
   }
   
   void display() {
       if(isEmpty()) {
           System.out.println("Queue isEmpty!");
           return;
       }
       System.out.println("Student in Queue:");
       for (int i = 0; i < size; i++) {
           System.out.println(queue[(front + i) % capacity]);
       }
   }
}


