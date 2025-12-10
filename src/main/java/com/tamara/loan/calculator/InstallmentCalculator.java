package com.tamara.loan.calculator;

import com.tamara.loan.model.Installment;
import java.math.BigDecimal;

/**
 * Interface for calculating individual loan installments.
 * Allows for different calculation strategies (simple interest, compound interest, etc.)
 */
public interface InstallmentCalculator {
    
    /**
     * Calculates a single installment for the given parameters.
     * 
     * @param installmentNumber The installment number (1-based)
     * @param remainingBalance The remaining loan balance before this installment
     * @param principalPayment The principal portion to be paid in this installment
     * @param monthlyInterestRate The interest rate for this month (as percentage)
     * @return Calculated installment details
     */
    Installment calculateInstallment(int installmentNumber,
                                   BigDecimal remainingBalance,
                                   BigDecimal principalPayment,
                                   BigDecimal monthlyInterestRate);
} 