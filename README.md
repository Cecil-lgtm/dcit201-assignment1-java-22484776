# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Mensah SirCecil  
**Student ID:** 22484776  
**Repository:** https://github.com/Cecil-lgtm/dcit201-assignment1-java-22484776

Requires JDK 16 or newer (the code uses pattern matching with `instanceof`).

## Question 1: Encapsulation

**How to run**

```
cd q1-encapsulation
javac *.java
java WalletTest
```

**Output**

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500 with correct PIN: true
Withdraw 0: false
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws 1000 (more than balance): false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 5678: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7150.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

**Why is there no `setBalance()` and no `getPin()`?**  
The balance should only change for a real reason: a deposit, a withdrawal or a transfer. Each of these methods checks the rules first. A `setBalance()` would let any code set any amount and skip those checks. The PIN is a secret used to prove who you are. The class only needs to compare it with what the user types, so no other code needs to read it.

**What could go wrong if `balance` were public?**  
Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or removed without the PIN, the daily limit would be bypassed, and `transactionCount` would not record the change.

**Note:** the assignment does not ask for dates, so `withdrawnToday` is not reset while the program runs.

## Question 2: Inheritance

**How to run**

```
cd q2-inheritance
javac *.java
java VehicleTest
```

**Output**

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

**Class hierarchy**

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

**Trying to override `getRegistrationNumber()` in `Taxi`**

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method cannot be overridden by a subclass, so the compiler rejects it. This guarantees that every vehicle reports the registration number it was created with.

## Question 3: Polymorphism

**How to run**

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Output**

```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus for Akosua Owusu: GHS 450.00
15% bonus for Akosua Owusu: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Ofori is on a fixed amount
```

### In your README

**Compile-time polymorphism** is method overloading: `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)`. The compiler chooses one from the arguments in the call.

**Run-time polymorphism** is method overriding: `calculatePay()` and `getRole()` in the subclasses. It is used when `toString()` and `totalPayroll()` call these methods.

**Why does each employee print the correct role?**  
The array type `Employee[]` only decides which methods we are allowed to call. Each element still refers to an object of its real class. When `getRole()` is called, Java looks at the real object at run time and runs that class's version. This is called dynamic method dispatch.

## Question 4: Abstraction

**How to run**

```
cd q4-abstraction
javac *.java
java NotificationTest
```

**Output**

```
Long SMS length: 190
SMS to 0241234567: Lectures start at 8am. (cost GHS 0.05)
SMS to 0209876543: Reminder: the DCIT 201 lab has... (cost GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
Push to tok_a1b2c3d4: New assignment posted. (cost GHS 0.00)
FAILED: invalid Email recipient: kofi.ug.edu.gh
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

### In your README

**Trying `new Notification(...)` in `main`**

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies. An object of it would not know what to do if they were called, so Java only allows objects of subclasses that implement them.

**Why is `Notification` an abstract class and `Schedulable` an interface?**  
All notifications share data (`recipient`, `message`) and code (the getters and `send()`). An abstract class can hold these fields and constructor, so it is the right choice for a common base. `Schedulable` is only an ability that some notifications have (SMS and email, but not push). It needs no shared data. A class can extend only one class but can implement interfaces as well, so the ability is added without changing the hierarchy.

## Use of AI tools

I used Claude to explain the questions
