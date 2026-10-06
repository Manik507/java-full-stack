/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javapractice;

/**
 *
 * @author ADMIN
 */
class InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String msg)
    {
        super(msg);
    }
}   
public class ExceptionHandlingExample {
    void withdraw(int balance, int amount) throws InsufficientBalanceException
    {
        if(amount<=0)
        {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if(amount>balance)
        {
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        System.out.println("Withdrawal Successful");
        System.out.println("Remaining Balance :- "+(balance-amount));
    }
    public static void main(String args[]) {
        ExceptionHandlingExample e1=new ExceptionHandlingExample();
        try{
            e1.withdraw(10000,30000);
        }
        catch(IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println(e.getMessage());
        }
        finally
        {
            System.out.println("Thank You for using the ATM");
        }
    }
}
