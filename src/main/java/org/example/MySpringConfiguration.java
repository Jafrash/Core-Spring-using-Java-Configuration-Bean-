package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MySpringConfiguration {
    @Bean
    public String getMessage(){
        return "Hi from Spring Java Configuration";
    }

    @Bean
    public String getAnotherMessage(){
        return "Hi from Spring Java Configuration";
    }

    @Bean
    public String getEmailMessage(){
        return "You have an email notification from Spring Java Configuration";
    }


    @Bean
    public HelloService getHelloService(@Qualifier("getAnotherMessage") String getMessage){
        return new HelloService(getMessage);
    }

    @Bean
    public EmailService getEmailService(@Qualifier("getEmailMessage")String Message){
        return new EmailService(Message);
    }

    @Bean
    public PaymentService getDebitCardService(){
        return new DebitCardService();
    }

    @Bean
    public PaymentService getCreditCardService(){
        return new CreditCardService();
    }

    @Bean
    public ExpenseTracker getEt(@Qualifier("getDebitCardService") PaymentService paymentService){
        return new ExpenseTracker(paymentService);
    }

}
