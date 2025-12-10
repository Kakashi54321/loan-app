package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import java.math.BigDecimal;
import java.util.List;
import java.util.Comparator;

/**
 * Optimization strategy that maximizes the loan term.
 * Selects the longest possible loan term that meets the interest constraint.
 */
public class MaximizeLoanTermStrategy implements OptimizationStrategy {
    
    @Override
    public LoanPlan selectOptimalPlan(List<LoanPlan> validPlans, 
                                     BigDecimal loanAmount,
                                     BigDecimal maxAllowableInterest) {
        
        if (validPlans == null || validPlans.isEmpty()) {
            return null;
        }
        
        // Find the plan with the maximum loan term (longest duration)
        return validPlans.stream()
            .max(Comparator.comparingInt(LoanPlan::getLoanTermMonths))
            .orElse(null);
    }
    
    @Override
    public String getStrategyName() {
        return "Maximize Loan Term Strategy";
    }
} 