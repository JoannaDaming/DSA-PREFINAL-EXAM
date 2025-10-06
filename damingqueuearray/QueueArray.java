/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package damingqueuearray;

/**
 *
 * @author User
 */
public class QueueArray {
    Student[] students;
    int maxsize;
    int front;
    int rear;

    public QueueArray(Student[] student, int front, int rear) {
        this.students = student;
        this.front = front;
        this.rear = rear;
    }

   
    public void enqueue(Student student){
        if(isFull()){
        students[++rear]=student;
    }
    else{
        System.out.println("Queue is Full");
    }
    }
    public Student dequeue(Student student){
        Student temp = null;
        temp = students[front];
        if(isEmpty()){
            if (rear == 0){
                students = null;
            }
            else{
                for(int i = front; i < rear; i++){
                    students[i] = students[i+1];
                }
            }
            rear--;
        }
    return temp;
    }
    public Student peek(){
         return students[front];
        
    }
    private boolean isEmpty(){
       return(this.rear == -1);
        
    }
    private boolean isFull(){
        return(this.rear == this.maxsize -1);
        
    }
    public void showQueueElements(){
        if(isEmpty()){
            for(int i = front; i <= rear; i++){
                System.out.println(students[i].getID()+" of "+students[i].getName()+ " and "+ students[i].getProgram());
            }
        }
        else{
            System.out.println("Queue is Empty");
        }
    }
}
