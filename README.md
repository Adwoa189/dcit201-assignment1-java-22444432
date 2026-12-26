Name: Agyei Christabel Adwoa

Student ID: 22444432

Repository: https://github.com/Adwoa189/dcit201-assignment1-java-22444432

## How to run
Open a question's folder, run `javac *.java`, then:
- q1-encapsulation: `java WalletTest`
- q2-inheritance: `java VehicleTest`
- q3-polymorphism: `java PayrollTest`
- q4-abstraction: `java NotificationTest`

## AI statement
I used Claude, an AI tool. It guided me step by step, explained the errors, and wrote some of the README explanations and expected outputs.

## Question 1
```
Deposit 200: true
Deposit -5: false
Wrong PIN: false
Withdraw 50: true
Send Kofi 30: true
Too much: false
Over daily limit: false
Change PIN: true
Caught: Invalid phone number
Ama Mensah (024****567): GHS 10120.00
Kofi Boateng (020****543): GHS 30.00
```
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret. If balance were public, any code could set it to any amount, even a negative one, without a PIN or a limit.

## Question 2
```
Reg: GR-1111-24 | Capacity: 5
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-2222-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 42.00
Reg: AS-3333-24 | Capacity: 40 | Company: STC
Fare for 20 km: GHS 35.00
Reg: GW-4444-24 | Capacity: 30 | Company: VIP | Wi-Fi: true
Fare for 20 km: GHS 52.50
```
Class hierarchy:
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```
Compiler error:
```
Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
Vehicle marked the method final, so a child class cannot override it.

## Question 3
```
S001 | Ama | Salaried | GHS 3000.00
S002 | Kofi | Hourly | GHS 1750.00
S003 | Esi | Commission | GHS 2100.00
S004 | Yaw | Intern | GHS 1200.00
Total payroll: GHS 8050.0
Bonus (10%): GHS 300.0
Bonus (15%): GHS 450.0
Ama is on a fixed amount
Kofi worked 170.0 hours
Esi sold GHS 1000.0
Yaw is on a fixed amount
```
Compile-time polymorphism: the two calculateBonus methods (overloading). Run-time polymorphism: calculatePay() and getRole() (overriding). Each employee prints the correct role because Java uses the actual object's method while running, even though the array type is Employee[].

## Question 4
```
SMS to 0241234567: Class starts at 8am (GHS 0.05)
SMS to 0209876543: aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa... (GHS 0.10)
FAILED: invalid recipient 12345
Email to ama@ug.edu.gh: Results are out (GHS 0.00)
Push to tok_abcdefgh: Fees reminder (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@ug.edu.gh scheduled for 2027-01-15 08:00
```
Compiler error:
```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```
An abstract class is not complete , so no object can be made from it. Notification is an abstract class. This is because the notification types share fields and code. Schedulable is an interface because it is only an ability, which SMS and email have but push does not.
