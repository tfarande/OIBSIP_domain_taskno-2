# 🏧 ATM Simulation in Java

This is a **console-based ATM application** built in Java.  
It demonstrates **Object-Oriented Programming (OOP)** principles and simulates real ATM operations such as login authentication, deposit, withdrawal, transfer, and transaction history.

---

## 📂 Project Structure
- **Account.java** → Represents a user account (balance, transactions, authentication)
- **Bank.java** → Stores accounts and provides lookup
- **ATMMenu.java** → Displays ATM menu options
- **ATM.java** → Handles ATM operations (login, withdraw, deposit, transfer, history)
- **ATMApp.java** → Main class to start the ATM system

---

## 🚀 Features
- 🔑 **Login system** (User ID + PIN authentication)
- 📜 **Transaction history** (records all deposits, withdrawals, and transfers)
- 💵 **Deposit money** into account
- 💰 **Withdraw money** (checks for sufficient funds)
- 🔄 **Transfer funds** between accounts
- 🚪 **Quit option** to exit safely

---

## 🖥️ How to Run
### Using Command Line
1. Save the file as `ATMApp.java`
2. Open terminal/command prompt in the same folder.
3. Compile:
   ```bash
   javac ATMApp.java
