package com.tamara.loan;

import com.tamara.loan.calculator.*;
import com.tamara.loan.model.LoanPlan;

import java.math.BigDecimal;

/**
 * Demo showing the extensibility of the interface-driven design.
 * Demonstrates how different strategies can be plugged in easily.
 */
public class ExtensibilityDemo {
    
    public static void main(String[] args) {
        
        // Sample data
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("50.00");
        BigDecimal[] interestRates = {
            new BigDecimal("3.00"), new BigDecimal("1.50"), new BigDecimal("1.50"),
            new BigDecimal("2.00"), new BigDecimal("2.50"), new BigDecimal("3.00"),
            new BigDecimal("1.00"), new BigDecimal("1.75"), new BigDecimal("2.25"),
            new BigDecimal("2.75"), new BigDecimal("3.25"), new BigDecimal("1.25")
        };
        
        System.out.println("=== EXTENSIBILITY DEMO ===");
        System.out.println("Loan Amount: " + loanAmount);
        System.out.println("Max Interest: " + maxInterest);
        System.out.println();
        
        // Strategy 1: Maximize Loan Term (Default behavior)
        demonstrateStrategy("MAXIMIZE LOAN TERM STRATEGY", 
            new LoanCalculator(new SimpleInterestCalculator(), new MaximizeLoanTermStrategy()),
            loanAmount, interestRates, maxInterest);
        
        System.out.println();
        
        // Strategy 2: Minimize Total Cost
        demonstrateStrategy("MINIMIZE TOTAL COST STRATEGY",
            new LoanCalculator(new SimpleInterestCalculator(), new MinimizeTotalCostStrategy()),
            loanAmount, interestRates, maxInterest);
        
        System.out.println();
        
        // Strategy 3: Default constructor (uses MaximizeLoanTermStrategy)
        demonstrateStrategy("DEFAULT CALCULATOR",
            new LoanCalculator(),
            loanAmount, interestRates, maxInterest);
            
        System.out.println();
        
        // Strategy 4: Balanced Strategy (New!)
        demonstrateStrategy("BALANCED STRATEGY (60% Term + 40% Cost)",
            new LoanCalculator(new SimpleInterestCalculator(), new BalancedStrategy()),
            loanAmount, interestRates, maxInterest);
            
        System.out.println();
        System.out.println("=== EXTENSIBILITY BENEFITS ===");
        System.out.println("✅ Easy to add new optimization strategies");
        System.out.println("✅ Easy to add new interest calculation methods");
        System.out.println("✅ Testable components in isolation");
        System.out.println("✅ Follows SOLID principles");
        System.out.println("✅ Production-ready for different business requirements");
    }
    
    private static void demonstrateStrategy(String strategyName, 
                                          LoanCalculatorService calculator,
                                          BigDecimal loanAmount,
                                          BigDecimal[] interestRates,
                                          BigDecimal maxInterest) {
        
        System.out.println("--- " + strategyName + " ---");
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, interestRates, maxInterest);
        
        if (plan != null) {
            System.out.println("✅ Optimal Plan Found:");
            System.out.println("   Term: " + plan.getLoanTermMonths() + " months");
            System.out.println("   Total Cost: " + plan.getTotalCost());
            System.out.println("   First Payment: " + plan.getInstallments().get(0).getTotalPayment());
        } else {
            System.out.println("❌ No valid plan found within constraints");
        }
    }
} 