package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context =new AnnotationConfigApplicationContext(MySpringConfiguration.class);

       // EmailService emailService =(EmailService) context.getBean(EmailService.class);
       // emailService.sendNotification("Hello from Spring Java Configuration!");

       ExpenseTracker et=context.getBean(ExpenseTracker.class);
       et.payElectricityBill(500);
       et.payRent(900);
       et.rechargeMobile(100);
    }
}