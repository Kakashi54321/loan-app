package com.tamara.loan.calculator;

import com.tamara.loan.model.Installment;
import com.tamara.loan.model.LoanPlan;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of LoanCalculatorService.
 * Uses dependency injection for extensibility and different calculation strategies.
 */
public class LoanCalculator implements LoanCalculatorService {
    
    private final InstallmentCalculator installmentCalculator;
    private final OptimizationStrategy optimizationStrategy;
    
    private static final int MIN_LOAN_TERM_MONTHS = 3;
    private static final int MAX_LOAN_TERM_MONTHS = 12;
    private static final int DECIMAL_SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private static final BigDecimal HUNDRED = new BigDecimal("100");
    
    /**
     * Constructor with default strategies.
     */
    public LoanCalculator() {
        this(new SimpleInterestCalculator(), new MaximizeLoanTermStrategy());
    }
    
    /**
     * Constructor with custom strategies for dependency injection.
     * 
     * @param installmentCalculator Strategy for calculating individual installments
     * @param optimizationStrategy Strategy for selecting optimal loan plan
     */
    public LoanCalculator(InstallmentCalculator installmentCalculator, 
                         OptimizationStrategy optimizationStrategy) {
        this.installmentCalculator = installmentCalculator;
        this.optimizationStrategy = optimizationStrategy;
    }

    @Override
    public LoanPlan findOptimalLoanPlan(BigDecimal loanAmount, 
                                       BigDecimal[] monthlyInterestRates, 
                                       BigDecimal maxTotalInterest) {
        
        validateInputs(loanAmount, monthlyInterestRates, maxTotalInterest);
        
        // Generate all valid loan plans
        List<LoanPlan> validPlans = new ArrayList<>();
        
        for (int termMonths = MIN_LOAN_TERM_MONTHS; termMonths <= MAX_LOAN_TERM_MONTHS; termMonths++) {
            LoanPlan plan = calculateLoanPlan(loanAmount, monthlyInterestRates, termMonths);
            
            if (plan.getTotalCost().compareTo(maxTotalInterest) <= 0) {
                validPlans.add(plan);
            }
        }
        
        // Use optimization strategy to select the best plan
        return optimizationStrategy.selectOptimalPlan(validPlans, loanAmount, maxTotalInterest);
    }

    @Override
    public LoanPlan calculateLoanPlan(BigDecimal loanAmount, 
                                     BigDecimal[] monthlyInterestRates, 
                                     int termMonths) {
        
        List<Installment> installments = new ArrayList<>();
        BigDecimal totalInterestCost = BigDecimal.ZERO;
        BigDecimal remainingBalance = loanAmount;
        
        // Calculate base principal installment (equal payments)
        BigDecimal basePrincipalInstallment = loanAmount
            .divide(new BigDecimal(termMonths), DECIMAL_SCALE, ROUNDING_MODE);
        
        for (int month = 1; month <= termMonths; month++) {
            BigDecimal monthlyRate = monthlyInterestRates[month - 1];
            
            // Calculate principal payment
            BigDecimal principalPayment;
            if (month == termMonths) {
                // Last installment: pay off remaining balance exactly
                principalPayment = remainingBalance;
            } else {
                principalPayment = basePrincipalInstallment;
            }
            
            // Use installment calculator for precise calculation
            Installment installment = installmentCalculator.calculateInstallment(
                month,
                remainingBalance,
                principalPayment,
                monthlyRate
            );
            
            installments.add(installment);
            
            // Update running totals
            totalInterestCost = totalInterestCost.add(installment.getInterestAmount());
            remainingBalance = remainingBalance.subtract(principalPayment);
        }
        
        return new LoanPlan(installments, totalInterestCost);
    }

    /**
     * Validates input parameters for the loan calculation.
     */
    private void validateInputs(BigDecimal loanAmount, 
                               BigDecimal[] monthlyInterestRates, 
                               BigDecimal maxTotalInterest) {
        
        if (loanAmount == null || loanAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive");
        }
        
        if (monthlyInterestRates == null || monthlyInterestRates.length != 12) {
            throw new IllegalArgumentException("Must provide exactly 12 monthly interest rates");
        }
        
        for (int i = 0; i < monthlyInterestRates.length; i++) {
            if (monthlyInterestRates[i] == null || monthlyInterestRates[i].compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Interest rate at index " + i + " must be non-negative");
            }
        }
        
        if (maxTotalInterest == null || maxTotalInterest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Maximum total interest must be non-negative");
        }
    }
} 