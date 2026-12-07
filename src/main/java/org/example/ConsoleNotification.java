package org.example;

public class ConsoleNotification implements NotificationService{
    @Override
    public void notifystudent(StudentModel student){
        System.out.println("welcomne" +student.getName()+" | your registration is completed");
    }
}
