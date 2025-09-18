package com.wipro.bank.main;

import com.wipro.bank.service.BankService;
public class MainClass {
    public static void main(String[] args) {
        BankService service = new BankService();

        System.out.println("Test Case 1\n ");
        service.calculate(2000, 5, 35, "female"); 

        System.out.println("Test Case 2 \n");
        service.calculate(800, 10, 40, "male"); 
        System.out.println("Test Case 3 \n");
        service.calculate(5000, 5, 18, "male");

        System.out.println("Test Case 4\n ");
        service.calculate(3000, 10, 58, "female");

        System.out.println("Test Case 5 \n");
        service.calculate(4500, 5, 70, "male"); 
    }
}