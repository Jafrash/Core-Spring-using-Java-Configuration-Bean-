# Spring Java Configuration with @Bean

This project demonstrates **Spring Java-based Configuration** using `@Bean` annotations as an alternative to traditional XML configuration.

## Overview

This application showcases how to configure Spring beans programmatically using Java classes instead of XML files. It implements an expense tracking system with multiple payment methods.

## Key Concepts

### Java Configuration vs XML Configuration

**Traditional XML Configuration:**
```xml
<beans>
    <bean id="emailService" class="org.example.EmailService">
        <constructor-arg value="Hello from XML"/>
    </bean>
</beans>
```

**Modern Java Configuration:**
```java
@Configuration
public class MySpringConfiguration {
    @Bean
    public EmailService getEmailService() {
        return new EmailService("Hello from Java Config");
    }
}
```

## Project Structure

### Configuration Class
- **MySpringConfiguration.java**: Central configuration class annotated with `@Configuration` that defines all Spring beans using `@Bean` methods

### Core Components
- **ExpenseTracker**: Main service for tracking expenses (rent, electricity, mobile recharge)
- **PaymentService** (Interface): Defines payment contract
  - **DebitCardService**: Debit card payment implementation
  - **CreditCardService**: Credit card payment implementation
- **NotificationService** (Interface): Defines notification contract
  - **EmailService**: Email notification implementation
- **HelloService**: Simple message service

## @Bean Annotation Features

### 1. Basic Bean Definition
```java
@Bean
public String getMessage() {
    return "Hi from Spring Java Configuration";
}
```

### 2. Constructor Dependency Injection
```java
@Bean
public EmailService getEmailService(@Qualifier("getEmailMessage") String message) {
    return new EmailService(message);
}
```

### 3. Using @Qualifier for Multiple Beans
When multiple beans of the same type exist, use `@Qualifier` to specify which one to inject:
```java
@Bean
public ExpenseTracker getEt(@Qualifier("getDebitCardService") PaymentService paymentService) {
    return new ExpenseTracker(paymentService);
}
```

## How It Works

1. **AnnotationConfigApplicationContext** loads the configuration class
2. Spring scans `@Bean` methods and registers them in the IoC container
3. Dependencies are automatically resolved and injected
4. Beans are retrieved using `context.getBean()`

## Running the Application

```java
ApplicationContext context = new AnnotationConfigApplicationContext(MySpringConfiguration.class);
ExpenseTracker et = context.getBean(ExpenseTracker.class);
et.payElectricityBill(500);
et.payRent(900);
et.rechargeMobile(100);
```

**Output:**
```
Paying Electricity bill of amount: 500.0
Making payment of amount: 500.0 using Debit Card
Paying rent of amount: 900.0
Making payment of amount: 900.0 using Debit Card
Recharging mobile of amount: 100.0
Making payment of amount: 100.0 using Debit Card
```

## Advantages of Java Configuration

✅ **Type-safe**: Compile-time checking instead of runtime errors  
✅ **Refactoring-friendly**: IDE support for renaming and navigation  
✅ **No XML**: Pure Java, easier to understand and maintain  
✅ **Programmatic control**: Conditional bean creation using Java logic  
✅ **Better IDE support**: Auto-completion and error detection

## Dependencies

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
    <version>7.0.3</version>
</dependency>
```

## Key Annotations Used

- `@Configuration`: Marks class as a source of bean definitions
- `@Bean`: Declares a method as a bean producer
- `@Qualifier`: Specifies which bean to inject when multiple candidates exist
- `@Autowired`: (Used in service classes) Enables automatic dependency injection

## Build & Run

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="org.example.Main"
```

## Java Version
- Java 21
- Spring Framework 7.0.3
