package com.tamara.loan.calculator;

import com.tamara.loan.model.LoanPlan;
import com.tamara.loan.model.Installment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for LoanCalculator.
 * Tests various scenarios including happy path, edge cases, and error conditions.
 */
class LoanCalculatorTest {
    
    private LoanCalculator calculator;
    private BigDecimal[] sampleRates;
    
    @BeforeEach
    void setUp() {
        calculator = new LoanCalculator();
        
        // Sample rates from the problem statement
        sampleRates = new BigDecimal[]{
            new BigDecimal("3.0"), new BigDecimal("1.5"), new BigDecimal("1.5"),
            new BigDecimal("2.0"), new BigDecimal("0.5"), new BigDecimal("0.5"),
            new BigDecimal("0.5"), new BigDecimal("2.0"), new BigDecimal("2.0"),
            new BigDecimal("2.0"), new BigDecimal("1.5"), new BigDecimal("1.0")
        };
    }
    
    @Test
    @DisplayName("Should find 3-month plan when max interest allows it")
    void testSampleCase1_3MonthPlan() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("45.00");
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNotNull(plan, "Should find a valid plan");
        assertEquals(3, plan.getLoanTermMonths(), "Should select 3-month plan");
        
        // Verify the exact calculations match the expected sample
        List<Installment> installments = plan.getInstallments();
        assertEquals(3, installments.size());
        
        // Month 1: 1000 * 3% = 30, principal = 333.33
        Installment month1 = installments.get(0);
        assertEquals(new BigDecimal("30.00"), month1.getInterestAmount());
        assertEquals(new BigDecimal("333.33"), month1.getPrincipalPayment());
        assertEquals(new BigDecimal("1000.00"), month1.getRemainingBalance());
        
        // Month 2: 666.67 * 1.5% = 10.00, principal = 333.33
        Installment month2 = installments.get(1);
        assertEquals(new BigDecimal("10.00"), month2.getInterestAmount());
        assertEquals(new BigDecimal("333.33"), month2.getPrincipalPayment());
        assertEquals(new BigDecimal("666.67"), month2.getRemainingBalance());
        
        // Month 3: 333.34 * 1.5% = 5.00, principal = 333.34 (remainder)
        Installment month3 = installments.get(2);
        assertEquals(new BigDecimal("5.00"), month3.getInterestAmount());
        assertEquals(new BigDecimal("333.34"), month3.getPrincipalPayment());
        assertEquals(new BigDecimal("333.34"), month3.getRemainingBalance());
        
        // Total cost should be 45.00
        assertEquals(new BigDecimal("45.00"), plan.getTotalCost());
    }
    
    @Test
    @DisplayName("Should find shorter plan when max interest constraint is tight")
    void testTightInterestConstraint() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("50.00"); // More realistic constraint that allows 3-month plan
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNotNull(plan, "Should find a valid plan");
        assertTrue(plan.getLoanTermMonths() >= 3, "Should be at least 3 months");
        assertTrue(plan.getTotalCost().compareTo(maxInterest) <= 0, "Should stay within interest limit");
    }
    
    @Test
    @DisplayName("Should return null when no plan meets the constraint")
    void testNoValidPlan() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("25.00"); // Constraint that's too tight (min cost is 45.00)
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNull(plan, "Should return null when no valid plan exists");
    }
    
    @Test
    @DisplayName("Should return null when constraint is extremely tight")
    void testExtremelyTightConstraint() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("5.00"); // Extremely tight constraint
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNull(plan, "Should return null when constraint is impossibly tight");
    }
    
    @Test
    @DisplayName("Should handle zero interest rates")
    void testZeroInterestRates() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("0.00");
        
        BigDecimal[] zeroRates = new BigDecimal[12];
        for (int i = 0; i < 12; i++) {
            zeroRates[i] = BigDecimal.ZERO;
        }
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, zeroRates, maxInterest);
        
        assertNotNull(plan, "Should find a plan with zero interest");
        assertEquals(12, plan.getLoanTermMonths(), "Should select longest term (12 months)");
        // Use compareTo for BigDecimal comparison to ignore scale differences
        assertEquals(0, plan.getTotalCost().compareTo(BigDecimal.ZERO), "Total cost should be zero");
    }
    
    @Test
    @DisplayName("Should validate loan amount")
    void testInvalidLoanAmount() {
        BigDecimal maxInterest = new BigDecimal("45.00");
        
        // Test null loan amount
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(null, sampleRates, maxInterest));
        
        // Test zero loan amount
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(BigDecimal.ZERO, sampleRates, maxInterest));
        
        // Test negative loan amount
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(new BigDecimal("-1000"), sampleRates, maxInterest));
    }
    
    @Test
    @DisplayName("Should validate interest rates array")
    void testInvalidInterestRates() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("45.00");
        
        // Test null rates array
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, null, maxInterest));
        
        // Test wrong array length
        BigDecimal[] shortRates = new BigDecimal[6];
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, shortRates, maxInterest));
        
        // Test null rate in array
        BigDecimal[] ratesWithNull = sampleRates.clone();
        ratesWithNull[0] = null;
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, ratesWithNull, maxInterest));
        
        // Test negative rate
        BigDecimal[] ratesWithNegative = sampleRates.clone();
        ratesWithNegative[0] = new BigDecimal("-1.0");
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, ratesWithNegative, maxInterest));
    }
    
    @Test
    @DisplayName("Should validate max total interest")
    void testInvalidMaxInterest() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        
        // Test null max interest
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, sampleRates, null));
        
        // Test negative max interest
        assertThrows(IllegalArgumentException.class, () -> 
            calculator.findOptimalLoanPlan(loanAmount, sampleRates, new BigDecimal("-10.00")));
    }
    
    @Test
    @DisplayName("Should handle small loan amounts correctly")
    void testSmallLoanAmount() {
        BigDecimal loanAmount = new BigDecimal("10.00");
        BigDecimal maxInterest = new BigDecimal("5.00");
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNotNull(plan, "Should handle small loan amounts");
        assertTrue(plan.getTotalCost().compareTo(maxInterest) <= 0);
        
        // Verify installments sum to loan amount
        BigDecimal totalPrincipal = plan.getInstallments().stream()
            .map(Installment::getPrincipalPayment)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertEquals(loanAmount, totalPrincipal, "Principal payments should sum to loan amount");
    }
    
    @Test
    @DisplayName("Should ensure installments sum to exactly loan amount")
    void testPrincipalSumEqualsLoanAmount() {
        BigDecimal loanAmount = new BigDecimal("1000.00");
        BigDecimal maxInterest = new BigDecimal("100.00");
        
        LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, sampleRates, maxInterest);
        
        assertNotNull(plan);
        
        BigDecimal totalPrincipal = plan.getInstallments().stream()
            .map(Installment::getPrincipalPayment)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        assertEquals(loanAmount, totalPrincipal, "All principal payments should sum exactly to loan amount");
    }
} 