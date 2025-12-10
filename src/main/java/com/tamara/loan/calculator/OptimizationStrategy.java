package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface for different loan optimization strategies.
 * Allows for pluggable optimization algorithms.
 */
public interface OptimizationStrategy {
    
    /**
     * Selects the optimal loan plan from a list of valid plans.
     * 
     * @param validPlans List of loan plans that meet the constraints
     * @param loanAmount The original loan amount
     * @param maxAllowableInterest The maximum interest constraint
     * @return The optimal plan according to this strategy, or null if none suitable
     */
    LoanPlan selectOptimalPlan(List<LoanPlan> validPlans, 
                              BigDecimal loanAmount,
                              BigDecimal maxAllowableInterest);
    
    /**
     * Gets the name/description of this optimization strategy.
     * 
     * @return Strategy description
     */
    String getStrategyName();
} 