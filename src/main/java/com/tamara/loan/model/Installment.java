package com.tamara.loan.model;

import java.math.BigDecimal;

/**
 * Represents a single monthly installment in a loan repayment plan.
 * Contains all the details for one month's payment calculation.
 */
public class Installment {
    private final int installmentNumber;
    private final BigDecimal interestRate;
    private final BigDecimal remainingBalance;
    private final BigDecimal principalPayment;
    private final BigDecimal interestAmount;
    private final BigDecimal totalPayment;

    public Installment(int installmentNumber, 
                      BigDecimal interestRate, 
                      BigDecimal remainingBalance,
                      BigDecimal principalPayment, 
                      BigDecimal interestAmount) {
        this.installmentNumber = installmentNumber;
        this.interestRate = interestRate;
        this.remainingBalance = remainingBalance;
        this.principalPayment = principalPayment;
        this.interestAmount = interestAmount;
        this.totalPayment = principalPayment.add(interestAmount);
    }

    // Getters
    public int getInstallmentNumber() { return installmentNumber; }
    public BigDecimal getInterestRate() { return interestRate; }
    public BigDecimal getRemainingBalance() { return remainingBalance; }
    public BigDecimal getPrincipalPayment() { return principalPayment; }
    public BigDecimal getInterestAmount() { return interestAmount; }
    public BigDecimal getTotalPayment() { return totalPayment; }

    @Override
    public String toString() {
        return String.format("Installment %d: Interest Rate = %.2f%%, Remaining Balance = %.2f, " +
                           "Principal Installment = %.2f, Interest = %.2f, Total Payment = %.2f",
                installmentNumber, interestRate, remainingBalance, 
                principalPayment, interestAmount, totalPayment);
    }
} 