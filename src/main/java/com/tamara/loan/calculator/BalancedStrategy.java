package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Balanced optimization strategy that considers both loan term and total cost.
 * Selects plans that offer a good balance between longer terms and lower costs.
 * 
 * This demonstrates how easy it is to add new business logic with the interface design.
 */
public class BalancedStrategy implements OptimizationStrategy {
    
    private static final BigDecimal TERM_WEIGHT = new BigDecimal("0.6"); // 60% weight to term
    private static final BigDecimal COST_WEIGHT = new BigDecimal("0.4"); // 40% weight to cost
    
    @Override
    public LoanPlan selectOptimalPlan(List<LoanPlan> validPlans, 
                                     BigDecimal loanAmount,
                                     BigDecimal maxAllowableInterest) {
        
        if (validPlans == null || validPlans.isEmpty()) {
            return null;
        }
        
        if (validPlans.size() == 1) {
            return validPlans.get(0);
        }
        
        // Find the ranges for normalization
        int maxTerm = validPlans.stream().mapToInt(LoanPlan::getLoanTermMonths).max().orElse(12);
        int minTerm = validPlans.stream().mapToInt(LoanPlan::getLoanTermMonths).min().orElse(3);
        
        BigDecimal maxCost = validPlans.stream()
            .map(LoanPlan::getTotalCost)
            .max(BigDecimal::compareTo)
            .orElse(maxAllowableInterest);
        BigDecimal minCost = validPlans.stream()
            .map(LoanPlan::getTotalCost)
            .min(BigDecimal::compareTo)
            .orElse(BigDecimal.ZERO);
        
        LoanPlan bestPlan = null;
        BigDecimal bestScore = BigDecimal.ZERO;
        
        for (LoanPlan plan : validPlans) {
            BigDecimal score = calculateBalancedScore(plan, minTerm, maxTerm, minCost, maxCost);
            
            if (bestPlan == null || score.compareTo(bestScore) > 0) {
                bestPlan = plan;
                bestScore = score;
            }
        }
        
        return bestPlan;
    }
    
    /**
     * Calculates a balanced score considering both term length and cost.
     * Higher score is better.
     */
    private BigDecimal calculateBalancedScore(LoanPlan plan, 
                                            int minTerm, int maxTerm,
                                            BigDecimal minCost, BigDecimal maxCost) {
        
        // Normalize term score (0-1, higher is better for longer terms)
        BigDecimal termRange = new BigDecimal(maxTerm - minTerm);
        BigDecimal termScore = BigDecimal.ZERO;
        
        if (termRange.compareTo(BigDecimal.ZERO) > 0) {
            termScore = new BigDecimal(plan.getLoanTermMonths() - minTerm)
                .divide(termRange, 4, RoundingMode.HALF_UP);
        }
        
        // Normalize cost score (0-1, higher is better for lower costs)
        BigDecimal costRange = maxCost.subtract(minCost);
        BigDecimal costScore = BigDecimal.ONE;
        
        if (costRange.compareTo(BigDecimal.ZERO) > 0) {
            costScore = BigDecimal.ONE.subtract(
                plan.getTotalCost().subtract(minCost)
                    .divide(costRange, 4, RoundingMode.HALF_UP)
            );
        }
        
        // Calculate weighted score
        BigDecimal weightedTermScore = termScore.multiply(TERM_WEIGHT);
        BigDecimal weightedCostScore = costScore.multiply(COST_WEIGHT);
        
        return weightedTermScore.add(weightedCostScore);
    }
    
    @Override
    public String getStrategyName() {
        return "Balanced Strategy (60% Term + 40% Cost)";
    }
} 