package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import java.math.BigDecimal;
import java.util.List;
import java.util.Comparator;

/**
 * Optimization strategy that minimizes the total cost of the loan.
 * Selects the plan with the lowest total interest cost.
 */
public class MinimizeTotalCostStrategy implements OptimizationStrategy {
    
    @Override
    public LoanPlan selectOptimalPlan(List<LoanPlan> validPlans, 
                                     BigDecimal loanAmount,
                                     BigDecimal maxAllowableInterest) {
        
        if (validPlans == null || validPlans.isEmpty()) {
            return null;
        }
        
        // Find the plan with the minimum total cost
        return validPlans.stream()
            .min(Comparator.comparing(LoanPlan::getTotalCost))
            .orElse(null);
    }
    
    @Override
    public String getStrategyName() {
        return "Minimize Total Cost Strategy";
    }
} 