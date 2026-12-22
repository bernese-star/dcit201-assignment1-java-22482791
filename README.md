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

 Trotro to

 Taxi to

 IntercityBus then

VipBus

compiler error (java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final)
Explanation:The getRegistrationNumber() method cannot be overridden in Taxi because it is declared final in the Vehicle class. The final keyword prevents subclasses from replacing the method's implementation. This ensures that all vehicle subclasses use the inherited method for retrieving their registration numbers.