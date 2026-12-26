# DCIT 201 Assignment 1 (Java)

**Full name:** Jeremiah Nii Aboagye Otuafo
**Student ID:** 22443512
**Repository:** https://github.com/archimedjerry123bm/dcit201-assignment1-java-22443512


## Question 1: Encapsulation (Mobile Money Wallet)

### How to run
```bash
cd Q1
javac *.java
java WalletTest
```

### Output
```
Valid deposit of 2000: true
Invalid deposit of -50: false
Withdrawal with wrong PIN: false
Successful withdrawal of 500: true
Transfer of 300 to Kofi: true
Withdrawal of 3000 (more than balance): false
Deposit of 8000: true
Withdrawal of 4500 (breaks daily limit): false
PIN change: true
Withdrawal with old PIN: false
Withdrawal with new PIN: true
Caught: Phone number must be 10 digits starting with 0

Ama Mensah (024****567): GHS 9190.00
Kofi Boateng (020****543): GHS 300.00
```

### Why there is no setBalance() and no getPin()
The balance should only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules and count each transaction. A `setBalance()` would let other code skip those checks. The PIN is a secret: other code only needs to supply it for checking, never to read it. A `getPin()` would let any code holding the wallet read the PIN and use it.

### What could go wrong if balance were public
Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or removed without a PIN, without respecting the daily limit and without being counted as a transaction.

## Question 2: Inheritance (Transport Fares)

### How to run
```bash
cd Q2
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-1357-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi
I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

Compiler error:

```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees that every vehicle reports its registration number in the same way. I removed the method afterwards.

## Question 3: Polymorphism (Staff Payroll)

### How to run
```bash
cd Q3
javac *.java
java PayrollTest
```

### Output
```
E001 | Ama Mensah | Salaried | GHS 4000.00
E002 | Kofi Boateng | Hourly | GHS 3500.00
E003 | Esi Owusu | Commission | GHS 3500.00
E004 | Yaw Asare | Intern | GHS 1200.00

Total payroll: GHS 12200.00
Bonus for Ama Mensah (10%): GHS 400.00
Bonus for Ama Mensah (15%): GHS 600.00

Ama Mensah is on a fixed amount.
Kofi Boateng worked 170.0 hours.
Esi Owusu sold GHS 30000.00.
Yaw Asare is on a fixed amount.
```

### Compile-time and run-time polymorphism
**Compile-time (overloading):** `Payroll` has `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses between them from the arguments.

**Run-time (overriding):** the subclasses override `getRole()`, and `HourlyEmployee` and `CommissionEmployee` also override `calculatePay()`. When `toString()`, `totalPayroll()` or `calculateBonus()` calls these methods, Java chooses the version while the program runs.

### Why each employee prints the correct role
The array type `Employee[]` only decides which methods can be called on each element. Each element still refers to an object of its own class. For an overridden instance method, Java uses the object's actual class (dynamic method dispatch), so `toString()` calls that class's `getRole()`.

## Question 4: Abstraction (Student Notification Service)

### How to run
```bash
cd Q4
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Your parcel has arrived. | Cost: GHS 0.05
SMS to 0209876543: Reminder: lectures begin on Mo... | Cost: GHS 0.10
Email to ama@example.com: Your registration for the seme... | Cost: GHS 0.00
Push to tok_a1b2c3d4: You have a new message. | Cost: GHS 0.00
FAILED: invalid SMS recipient: 12345

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-04 09:00
SMS to 0209876543 scheduled for 2027-01-04 09:00
Email to ama@example.com scheduled for 2027-01-04 09:00
```

### Trying new Notification(...)
I added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so it cannot be instantiated. It declares `getChannel()`, `isValidRecipient()` and `getCost()` without bodies, so only a concrete subclass can be created. I removed the line afterwards.

### Why Notification is an abstract class and Schedulable is an interface
`Notification` holds what every notification shares: the `recipient` and `message` fields, a constructor, getters and the `send()` method. An abstract class can provide all of these while leaving the channel-specific methods to subclasses.

`Schedulable` describes an ability that only some notifications have. SMS and email implement it, but push does not. A class can extend only one class but can implement several interfaces.

## Use of AI tools
I used an AI tool, Claude (by Anthropic). It wrote the Java code and test programs for all four questions, ran them, and drafted this README, including the written answers and compiler error experiments.