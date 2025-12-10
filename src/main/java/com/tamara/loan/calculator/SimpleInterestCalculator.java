package com.tamara.loan.calculator;

import com.tamara.loan.model.Installment;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Simple interest calculator implementation.
 * Calculates interest based on the remaining balance each month.
 */
public class SimpleInterestCalculator implements InstallmentCalculator {
    
    private static final int DECIMAL_SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private static final BigDecimal HUNDRED = new BigDecimal("100");
    
    @Override
    public Installment calculateInstallment(int installmentNumber,
                                          BigDecimal remainingBalance,
                                          BigDecimal principalPayment,
                                          BigDecimal monthlyInterestRate) {
        
        // Calculate interest: remainingBalance * (rate / 100)
        BigDecimal interestAmount = remainingBalance
            .multiply(monthlyInterestRate)
            .divide(HUNDRED, DECIMAL_SCALE, ROUNDING_MODE);
        
        // Total payment = principal + interest
        BigDecimal totalPayment = principalPayment.add(interestAmount);
        
        return new Installment(
            installmentNumber,
            monthlyInterestRate,
            remainingBalance,
            principalPayment,
            interestAmount
        );
    }
} 