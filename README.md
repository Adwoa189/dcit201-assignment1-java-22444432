Name : Agyei Christabel Adwoa
Student ID : 22444432
Repository: https://github.com/Adwoa189/dcit201-assignment1-java-22444432

## How to run
Open a question's folder, then run:

```
javac *.java
```

Then run the test for that question:
- q1-encapsulation: `java WalletTest`
- q2-inheritance: `java VehicleTest`
- q3-polymorphism: `java PayrollTest`
- q4-abstraction: `java NotificationTest`

## AI statement
I used Claude, an AI tool. It guided me step by step and also explained the errors.
## Question 2
'''
Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
'''

## Question 4
'''
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
'''

This project demonstrates abstraction, inheritance, interfaces and polymorphism in Java. It implements a student notification system that allows messages to be sent through SMS, Email and Push notifications.

2. Class Hierarchy

The class hierarchy is shown below:

              Notification (Abstract Class)
                         |
          +--------------+--------------+
          |              |              |
    SmsNotification  EmailNotification  PushNotification
          |              |
          +--------------+
                 |
             Schedulable
              (Interface)

Both SmsNotification and EmailNotification implement the Schedulable interface, while PushNotification does not.

3. Compiler Error When Creating an Abstract Class Object

I tried creating an object of the Notification class using the following statement in the main method:

Notification n = new Notification("0241234567", "Hello");

The compiler produces an error similar to:

Notification is abstract; cannot be instantiated

This error occurs because an abstract class cannot be used to create objects directly. It is designed to serve as a parent class for other classes. Its subclasses inherit its common properties and provide implementations for its abstract methods.

4. Why Notification Is an Abstract Class

Notification is an abstract class because it represents the general idea of a notification. It contains common fields such as recipient and message, together with methods that are shared by SMS, Email and Push notifications.

It also contains abstract methods such as getChannel(), isValidRecipient() and getCost(), which are implemented differently by the subclasses.

5. Why Schedulable Is an Interface

Schedulable is an interface because it defines a behaviour that certain notification classes must provide. It contains the schedule() method.

SMS and Email notifications implement this interface because they can be scheduled. Push notifications do not implement it because the assignment does not require them to be scheduled.

6. Concepts Demonstrated

* Abstraction: Achieved through the Notification abstract class.
* Inheritance: Achieved when the notification classes extend Notification.
* Interface: Achieved through the Schedulable interface.
* Method Overriding: Each notification class provides its own implementation of the abstract methods.
* Polymorphism: NotificationService uses a List of Notification objects to handle different notification types.
* ArrayList: Used to store multiple notification objects.

7. Conclusion

The Student Notification Service demonstrates how Java abstraction helps organize a program. It allows different notification types to share common properties while maintaining their own behaviours. The use of interfaces also makes it possible to schedule only the notification types that support scheduling.
'''
