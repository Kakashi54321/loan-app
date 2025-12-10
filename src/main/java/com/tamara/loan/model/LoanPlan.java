package com.tamara.loan.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Collections;

/**
 * Represents a complete loan repayment plan.
 * Contains all monthly installments and the total cost of the loan.
 */
public class LoanPlan {
    private final List<Installment> installments;
    private final BigDecimal totalCost;
    private final int loanTermMonths;

    public LoanPlan(List<Installment> installments, BigDecimal totalCost) {
        this.installments = Collections.unmodifiableList(installments);
        this.totalCost = totalCost;
        this.loanTermMonths = installments.size();
    }

    public List<Installment> getInstallments() {
        return installments;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public int getLoanTermMonths() {
        return loanTermMonths;
    }

    /**
     * Prints the complete loan repayment schedule to console
     */
    public void printSchedule() {
        System.out.println("=== Loan Repayment Schedule ===");
        for (Installment installment : installments) {
            System.out.println(installment);
        }
        System.out.printf("Total Cost of the plan: %.2f%n", totalCost);
        System.out.println("================================");
    }

    @Override
    public String toString() {
        return String.format("LoanPlan{termMonths=%d, totalCost=%.2f, installments=%d}", 
                           loanTermMonths, totalCost, installments.size());
    }
} 