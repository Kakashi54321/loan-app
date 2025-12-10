package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import java.math.BigDecimal;

/**
 * Main service interface for loan calculation operations.
 * Allows for different implementations of loan calculation strategies.
 */
public interface LoanCalculatorService {
    
    /**
     * Finds the optimal loan repayment plan based on the given constraints.
     * 
     * @param loanAmount The principal amount to be borrowed
     * @param monthlyInterestRates Array of 12 monthly interest rates (as percentages)
     * @param maxAllowableInterest Maximum total interest the customer is willing to pay
     * @return Optimal loan plan, or null if no valid plan exists
     * @throws IllegalArgumentException if input parameters are invalid
     */
    LoanPlan findOptimalLoanPlan(BigDecimal loanAmount, 
                                BigDecimal[] monthlyInterestRates, 
                                BigDecimal maxAllowableInterest);
    
    /**
     * Calculates a loan plan for a specific term.
     * 
     * @param loanAmount The principal amount to be borrowed
     * @param monthlyInterestRates Array of monthly interest rates
     * @param termMonths The desired loan term in months
     * @return Loan plan for the specified term
     * @throws IllegalArgumentException if input parameters are invalid
     */
    LoanPlan calculateLoanPlan(BigDecimal loanAmount, 
                              BigDecimal[] monthlyInterestRates, 
                              int termMonths);
} 