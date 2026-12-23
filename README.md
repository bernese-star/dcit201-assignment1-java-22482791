# dcit201-assignment1-java-22482791
a)Bernice Dwamena Nkansah
Id:22482791

b)https://github.com/bernese-star/dcit201-assignment1-java-22482791

c) How to Run Question 1
1. Open the project in IntelliJ IDEA.
2. Navigate to the q1-encapsulation folder.
3. Open WalletTest.java.
4. Run the main() method.

d)Program Output
DEPOSIT TESTS
Valid deposit: true
Invalid deposit: false

WITHDRAWAL TESTS
Wrong PIN: false
Successful withdrawal: true
Insufficient balance: false

TRANSFER TEST
Transfer successful: true

DAILY LIMIT TEST
Exceeds daily limit: false

Change Pin Test
PIN changed: true
Old PIN withdrawal: false
New PIN withdrawal: true

INVALID PHONE TEST
Invalid phone caught: Invalid phone number

FINAL WALLETS
Bernice Dwamena (020****626): GHS 4400.00
Afi (055****474): GHS 1500.00

e) //Why There Is No setBalance() Method
The setBalance() method is excluded to
prevent users from changing their wallet balances directly.

Allowing unrestricted modification of the balance could
lead to unauthorized transactions and incorrect
financial records.

Instead, the wallet balance is updated through methods
that validate each transaction.

// Why There Is No getPin() Method

The getPin() method is excluded to protect the
confidentiality of the wallet owner's PIN.

Providing direct access to the PIN could expose sensitive
authentication information.

The PIN is verified internally whenever a withdrawal,
transfer, or PIN change is requested.

// What Could Happen If Balance Were Public?

If the balance field were public, other classes could
modify it directly without following the wallet's rules.
This could result in unauthorized balance changes,
inaccurate transaction records, and bypassing
transaction validation.
Declaring the balance private helps maintain data
integrity and security.

f)Yes, I leveraged on AI tools to help tackle  concepts that were quite challenging to implement.
Class Hierarchy
Vehicle to

 Q2
 Trotro to

 Taxi to

 IntercityBus then

VipBus

compiler error (java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final)
Explanation:The getRegistrationNumber() method cannot be overridden in Taxi because it is declared final in the Vehicle class. The final keyword prevents subclasses from replacing the method's implementation. This ensures that all vehicle subclasses use the inherited method for retrieving their registration numbers.

q3-polymorphism
a)Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The methods: calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
They have the same name but different parameter lists.
Java determines which method to execute based on the arguments supplied.

b)Runtime Polymorphism

Runtime polymorphism is demonstrated through method overriding in the employee subclasses.
The methods:calculatePay()
getRole()
are overridden by subclasses where required.

c)Why Each Employee Displays the Correct Role

Although the employees are stored in an Employee[] array, each element refers to an object of a particular employee type.
Java uses dynamic method dispatch to call the appropriate overridden getRole() method.
Also,the toString() method calls getRole() and calculatePay() rather than directly accessing the salary field.
This ensures that each employee displays the correct role and calculated pay.
Q4
a) Compile error message "java: Notification is abstract; cannot be instantiated"
Java does not allow objects to be created directly from abstract classes.
Instead, objects must be created from concrete subclasses that implement the required abstract methods.
b)Why Notification is an abstract while Schedulable Is an Interface
The Notification class is an abstract because it represents the general concept of a notification rather than a specific notification channel.
It contains common fields such as recipient and message, along with shared functionality such as the send() method.
However, different notification types have different validation rules, costs, and channels while
 Schedulable interface defines a scheduling capability that only certain notification types support.Both SmsNotification and EmailNotification implement the interface because they support scheduling.
PushNotification does not implement it because scheduling is not required for push notifications in this assignment.

