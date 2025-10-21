package com.example.app1lika

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
// Part I: Base Class (Encapsulation)
open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit of $$amount successful. New balance: $$balance")
        } else {
            println("Deposit amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal of $$amount successful. Remaining balance: $$balance")
        } else {
            println("Withdrawal failed. Insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Info:")
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $$balance")
        println("---------------------------")
    }
}

// Part II: Inheritance
class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Transaction failed: Withdrawal limit is $500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (amount > 0 && getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("Transaction fee of $$transactionFee applied.")
        } else {
            println("Withdrawal failed. Not enough funds to cover $$amount + $$transactionFee fee.")
        }
    }
}

// Part III: Testing (Main Function)
fun main() {
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    savings.deposit(1000.0)
    vip.deposit(1000.0)

    println("\n--- Savings Account Test ---")
    savings.withdraw(600.0)
    savings.withdraw(400.0)

    println("\n--- VIP Account Test ---")
    vip.withdraw(300.0)

    println("\n--- Final Account Info ---")
    savings.printInfo()
    vip.printInfo()
}
