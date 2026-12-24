/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javapractice;

/**
 *
 * @author ADMIN
 */
class InsufficientBalanceException1 extends Exception
{
    InsufficientBalanceException1(String msg)
    {
        super(msg);
    }
}
public class ExceptionHandlingExample2 {
    void withdraw(int balance, int amount) throws InsufficientBalanceException1
    {
        if(amount<=0)
        {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0"); 
        }
        if(balance<0)
        {
            throw new IllegalArgumentException("Invalid account balance");
        }
        if(amount>balance)
        {
            throw new InsufficientBalanceException1("Insufficient Balance");
        }
        else
        {
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance :- "+(balance-amount));
        }
    }
    public static void main(String[] args) {
        ExceptionHandlingExample2 e=new ExceptionHandlingExample2();
        try
        {
            e.withdraw(10000,15000);
        }
        catch(IllegalArgumentException e1)
        {
            System.out.println(e1.getMessage());
        }
        catch(InsufficientBalanceException1 e2)
        {
            System.out.println(e2.getMessage());
        }
        catch(Exception e3)
        {
            System.out.println("Error Occured :- "+e3.getMessage());
        }
        finally
        {
            System.out.println("Thank You for using our bank");
        }
    }
}
