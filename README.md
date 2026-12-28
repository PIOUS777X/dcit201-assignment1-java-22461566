DCIT 201 Assignment 1

 Name: Hafiz Alhassan
 Student ID: 22461566
 Repository: https://github.com/PIOUS777X/dcit201-assignment1-java-22461566


Question 1

Run:

cd q1-encapsulation
javac *.java
java WalletTest

Output:

Deposit 10000: true
Deposit -50: false
Withdraw, wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
Kofi withdraws 1000 (over balance): false
Ama withdraws 4500 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00

Explanation

With no setBalance(), the balance can only change through deposit(), withdraw() and transfer(), which all check the rules. With no getPin(), other code cannot read the PIN; it can only offer a PIN that the wallet checks itself. If balance were public, any code could write wallet.balance = 1000000; or make it negative, skipping the PIN, the daily limit and the transaction count.

Question 2

Run:

cd q2-inheritance
javac *.java
java VehicleTest

Output:

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Explanation

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Compiler error from overriding getRegistrationNumber() in Taxi:

Taxi.java:11: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error

The method is declared final in Vehicle, so no subclass may override it. This guarantees every vehicle reports its registration number the same way.

Question 3

Run:

cd q3-polymorphism
javac *.java
java PayrollTest

Output:

S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 2500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 20000.00
Kwame Ofori is on a fixed amount

Explanation

Compile-time polymorphism is the two overloaded calculateBonus methods in Payroll. The compiler picks one from the arguments.

Run-time polymorphism is the overriding of calculatePay() and getRole(). The calls in toString() and totalPayroll() run the version belonging to the actual object.

Each employee prints the correct role although the array type is Employee[] because the array type only decides which methods may be called. Java chooses which implementation runs from the object's real class while the program is running (dynamic dispatch).

Question 4

Run:

cd q4-abstraction
javac *.java
java NotificationTest

Output:

SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc12345: Lab moved to Room 2. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00

Explanation

Compiler error from new Notification("a", "b"):

NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error

Notification is abstract: it has methods with no body, so an object of it would be incomplete. Only concrete subclasses can be created.

Notification is an abstract class because all channels share fields, a constructor, getters and the send() logic. Schedulable is an interface because it is only an ability that some channels have (SMS and email, not push). A class can extend just one class but can implement interfaces as well.
