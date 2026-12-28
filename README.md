# DCIT 201 – Assignment 1: Object-Oriented Programming in Java

- **Name:** Francisca Asi Adoma
- **Student ID:** 22489500
- **GitHub Repository:** https://github.com/Franca-81/dcit201-assignment1-java-22489500

## Repository Structure
- q1-encapsulation — MoMoWallet, WalletTest
- q2-inheritance — Vehicle, Trotro, Taxi, IntercityBus, VipBus, VehicleTest
- q3-polymorphism — Employee, HourlyEmployee, CommissionEmployee, Intern, Payroll, PayrollTest
- q4-abstraction — Notification, Schedulable, SmsNotification, EmailNotification, PushNotification, NotificationService, NotificationTest

## How to Run Each Question
All files use the default package (no package declarations). Open PowerShell inside each folder and run:

- *Question 1 (Encapsulation):*
  ```powershell
  cd q1-encapsulation
  javac *.java
  java WalletTest
  cd q2-inheritance
javac *.java
java VehicleTest
cd q3-polymorphism
javac *.java
java PayrollTest
cd q4-abstraction
javac *.java
java NotificationTest
'''
###Question 1 
'''java WalletTest
Valid deposit (2000): true
Invalid deposit (-50): false
Wrong PIN withdrawal: false
Valid withdrawal (300): true
Transfer (500 to Kwame): true
Over-balance withdrawal (5000): false
Over daily limit withdrawal (4500): false
Change PIN (1234 -> 5678): true
Withdraw with new PIN (100): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024**567): GHS 7100.00
Kwame Boateng (055**543): GHS 500.00
'''
###Questoin 2
'''
Enumerating objects: 16, done.
Counting objects: 100% (16/16), done.
Delta compression using up to 8 threads
Compressing objects: 100% (15/15), done.
Writing objects: 100% (15/15), 5.29 KiB | 1.06 MiB/s, done.
Total 15 (delta 3), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (3/3), done.
'''
###Question 3
'''
Enumerating objects: 16, done.
Counting objects: 100% (16/16), done.
Delta compression using up to 8 threads
Compressing objects: 100% (15/15), done.
Writing objects: 100% (15/15), 5.82 KiB | 1.16 MiB/s, done.
Total 15 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), completed with 1 local object.
'''
###Question 4
'''
[SMS] To 0241234567: "Lecture starts at 8:00 AM." | Cost: GHS 0.05
[SMS] To 0559876543: "Dear student, please note that..." | Cost: GHS 0.10
[Email] To student@ug.edu.gh: "Assignment 1 submission remind..." | Cost: GHS 0.00
[Push] To tok_device_98765: "New announcement posted." | Cost: GHS 0.00
FAILED [Email]: Invalid recipient 'invalid-email'

Total Cost (valid notifications): GHS 0.15

SMS scheduled for 2026-12-28 09:00 to 0241234567
SMS scheduled for 2026-12-28 09:00 to 0559876543
Email scheduled for 2026-12-28 09:00 to student@ug.edu.gh
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500\q4-abstraction> cd ..
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git q4-abstraction
git: 'q4-abstraction' is not a git command. See 'git --help'.
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git add q4-abstraction
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git commit -m "Q4: implement notification abstraction and tests"
[main 744d84f] Q4: implement notification abstraction and tests
 14 files changed, 169 insertions(+)
 create mode 100644 q4-abstraction/EmailNotification.class
 create mode 100644 q4-abstraction/EmailNotification.java
 create mode 100644 q4-abstraction/Notification.class
 create mode 100644 q4-abstraction/Notification.java
 create mode 100644 q4-abstraction/NotificationService.class
 create mode 100644 q4-abstraction/NotificationService.java
 create mode 100644 q4-abstraction/NotificationTest.class
 create mode 100644 q4-abstraction/NotificationTest.java
 create mode 100644 q4-abstraction/PushNotification.class
 create mode 100644 q4-abstraction/PushNotification.java
 create mode 100644 q4-abstraction/Schedulable.class
 create mode 100644 q4-abstraction/Schedulable.java
 create mode 100644 q4-abstraction/SmsNotification.class
 create mode 100644 q4-abstraction/SmsNotification.java
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git push
Enumerating objects: 18, done.
Counting objects: 100% (18/18), done.
Delta compression using up to 8 threads
Compressing objects: 100% (17/17), done.
Writing objects: 100% (17/17), 6.79 KiB | 1.36 MiB/s, done.
Total 17 (delta 4), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (4/4), completed with 1 local object.
To https://github.com/Franca-81/dcit201-assignment1-java-22489500.git
   3a5ec23..744d84f  main -> main
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git add README.md   
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git commit -m "Add assigtnment README"
[main 165c987] Add assigtnment README
 1 file changed, 15 insertions(+), 1 deletion(-)
PS C:\Users\USER\Desktop\dcit201-assignment1-java-22489500> git push
Enumerating objects: 5, done.
Counting objects: 100% (5/5), done.
Delta compression using up to 8 threads
Compressing objects: 100% (3/3), done.
Writing objects: 100% (3/3), 672 bytes | 336.00 KiB/s, done.
Total 3 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), completed with 1 local object.
To https://github.com/Franca-81/dcit201-assignment1-java-22489500.git
 '''