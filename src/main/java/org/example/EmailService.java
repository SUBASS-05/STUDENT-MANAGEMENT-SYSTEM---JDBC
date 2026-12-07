package org.example;

public class EmailService implements NotificationService{
    @Override
    public void notifystudent(StudentModel student) {
        System.out.println("EMail sent to "+student.getName()+" | your registeration completed");
    }
}
