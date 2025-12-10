package com.tamara.loan;

import com.tamara.loan.calculator.LoanCalculator;
import com.tamara.loan.model.LoanPlan;

import java.math.BigDecimal;

/**
 * Demo application showing the loan calculator in action with sample data.
 */
public class LoanCalculatorDemo {
    
    public static void main(String[] args) {
        LoanCalculator calculator = new LoanCalculator();
        
        // Sample Case 1 from the problem statement
        System.out.println("=== SAMPLE CASE 1 ===");
        runSampleCase1(calculator);
        
        System.out.println("\n");
        
        // Additional test case
        System.out.println("=== ADDITIONAL TEST CASE ===");
        runAdditionalTestCase(calculator);
    }
    
    /**
     * Sample Case 1 from the problem statement:
     * - Monthly interest rates: 3, 1.5, 1.5, 2, 0.5, 0.5, 0.5, 2, 2, 2, 1.5, 1
     * - Loan amount: SAR 1000
     * - Maximum interest charged: SAR 45
     */
    private static void runSampleCase1(LoanCalculator calculator) {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("45.00");
        
        BigDecimal[] monthlyRates = {
            new BigDecimal("3.0"),    // Month 1
            new BigDecimal("1.5"),    // Month 2
            new BigDecimal("1.5"),    // Month 3
            new BigDecimal("2.0"),    // Month 4
            new BigDecimal("0.5"),    // Month 5
            new BigDecimal("0.5"),    // Month 6
            new BigDecimal("0.5"),    // Month 7
            new BigDecimal("2.0"),    // Month 8
            new BigDecimal("2.0"),    // Month 9
            new BigDecimal("2.0"),    // Month 10
            new BigDecimal("1.5"),    // Month 11
            new BigDecimal("1.0")     // Month 12
        };
        
        System.out.println("Input:");
        System.out.println("Loan Amount: SAR " + loanAmount);
        System.out.println("Maximum Interest: SAR " + maxInterest);
        System.out.print("Monthly Rates: ");
        for (int i = 0; i < monthlyRates.length; i++) {
            System.out.print(monthlyRates[i] + "%");
            if (i < monthlyRates.length - 1) System.out.print(", ");
        }
        System.out.println("\n");
        
        LoanPlan optimalPlan = calculator.findOptimalLoanPlan(loanAmount, monthlyRates, maxInterest);
        
        if (optimalPlan != null) {
            System.out.println("✅ OPTIMAL PLAN FOUND:");
            System.out.println("Loan term: " + optimalPlan.getLoanTermMonths() + " months");
            System.out.println();
            optimalPlan.printSchedule();
        } else {
            System.out.println("❌ No valid loan plan found within the interest constraint");
        }
    }
    
    /**
     * Additional test case with tighter interest constraint
     */
    private static void runAdditionalTestCase(LoanCalculator calculator) {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("25.00"); // Lower constraint
        
        BigDecimal[] monthlyRates = {
            new BigDecimal("3.0"), new BigDecimal("1.5"), new BigDecimal("1.5"), 
            new BigDecimal("2.0"), new BigDecimal("0.5"), new BigDecimal("0.5"),
            new BigDecimal("0.5"), new BigDecimal("2.0"), new BigDecimal("2.0"), 
            new BigDecimal("2.0"), new BigDecimal("1.5"), new BigDecimal("1.0")
        };
        
        System.out.println("Input:");
        System.out.println("Loan Amount: SAR " + loanAmount);
        System.out.println("Maximum Interest: SAR " + maxInterest + " (tighter constraint)");
        System.out.println();
        
        LoanPlan optimalPlan = calculator.findOptimalLoanPlan(loanAmount, monthlyRates, maxInterest);
        
        if (optimalPlan != null) {
            System.out.println("✅ OPTIMAL PLAN FOUND:");
            System.out.println("Loan term: " + optimalPlan.getLoanTermMonths() + " months");
            System.out.println();
            optimalPlan.printSchedule();
        } else {
            System.out.println("❌ No valid loan plan found within the interest constraint");
        }
    }
} 