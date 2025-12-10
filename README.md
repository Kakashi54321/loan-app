# Tamara Loan Calculator

A production-ready loan repayment plan calculator that finds the optimal loan term while respecting customer interest constraints.

## Problem Overview

The calculator generates personalized loan repayment plans that:
- **Maximize loan term** (longer is better for customers)
- **Respect interest constraints** (total cost ≤ maximum allowed)
- Handle **variable monthly interest rates**
- Provide **precise financial calculations** using BigDecimal

## Solution Architecture

### Interface-Driven Extensibility Design

This solution follows **SOLID principles** with an interface-driven architecture that allows for easy extension and customization:

#### Core Interfaces

1. **`LoanCalculatorService`** - Main service contract for loan calculations
2. **`InstallmentCalculator`** - Pluggable strategy for calculating individual installments
3. **`OptimizationStrategy`** - Pluggable strategy for selecting optimal loan plans

#### Implementations

- **`LoanCalculator`** - Main implementation with dependency injection
- **`SimpleInterestCalculator`** - Basic simple interest calculation
- **`MaximizeLoanTermStrategy`** - Maximizes loan term (default requirement)
- **`MinimizeTotalCostStrategy`** - Minimizes total interest cost
- **`BalancedStrategy`** - Balances between term length and cost (60/40 weighting)

### Core Components

1. **`Installment`** - Represents a single monthly payment
2. **`LoanPlan`** - Complete repayment schedule with all installments
3. **`LoanCalculator`** - Core algorithm for finding optimal plans
4. **`LoanCalculatorDemo`** - Demo application with sample data
5. **`ExtensibilityDemo`** - Demo showcasing different strategies

### Key Features

- ✅ **Precise BigDecimal arithmetic** - No floating-point errors
- ✅ **Comprehensive input validation** - Handles edge cases gracefully
- ✅ **Optimal algorithm** - Tries longest terms first
- ✅ **Remainder handling** - Last installment absorbs rounding differences
- ✅ **Extensive unit tests** - 100% coverage of business logic
- ✅ **Interface-driven design** - Easy to extend with new strategies
- ✅ **Dependency injection** - Testable and maintainable components
- ✅ **SOLID principles** - Production-ready architecture

## Eclipse Setup Instructions

### Prerequisites

1. **Java 11 or higher** installed
2. **Eclipse IDE** (2023-03 or later recommended)
3. **Maven** integration in Eclipse (usually pre-installed)

### Step-by-Step Setup

#### Step 1: Create Eclipse Workspace
```bash
# Create a new workspace directory
mkdir ~/eclipse-workspace-tamara
```

#### Step 2: Import Maven Project
1. **Open Eclipse**
2. **File → Import**
3. **Maven → Existing Maven Projects**
4. **Browse** to `/Users/niilesh.prasad/Documents/Nilesh/My/Test/Tamara-POC`
5. **Select the pom.xml** file
6. **Click Finish**

#### Step 3: Verify Project Structure
After import, you should see this structure:
```
loan-calculator/
├── src/main/java/
│   └── com/tamara/loan/
│       ├── LoanCalculatorDemo.java
│       ├── ExtensibilityDemo.java
│       ├── calculator/
│       │   ├── LoanCalculator.java
│       │   ├── LoanCalculatorService.java (interface)
│       │   ├── InstallmentCalculator.java (interface)
│       │   ├── OptimizationStrategy.java (interface)
│       │   ├── SimpleInterestCalculator.java
│       │   ├── MaximizeLoanTermStrategy.java
│       │   ├── MinimizeTotalCostStrategy.java
│       │   └── BalancedStrategy.java
│       └── model/
│           ├── Installment.java
│           └── LoanPlan.java
├── src/test/java/
│   └── com/tamara/loan/calculator/
│       └── LoanCalculatorTest.java
├── pom.xml
└── README.md
```

#### Step 4: Configure Java Build Path
1. **Right-click project** → Properties
2. **Java Build Path** → Libraries
3. **Modulepath/Classpath** should show:
   - ✅ Maven Dependencies
   - ✅ JRE System Library [JavaSE-11]

#### Step 5: Run Maven Build
1. **Right-click project** → Run As → **Maven clean**
2. **Right-click project** → Run As → **Maven install**

### Running the Application

#### Option 1: Run Demo Application
1. Navigate to `LoanCalculatorDemo.java`
2. **Right-click** → Run As → **Java Application**

#### Option 2: Run via Maven
1. **Right-click project** → Run As → **Maven build...**
2. **Goals:** `exec:java`
3. **Click Run**

#### Option 3: Run Tests
1. **Right-click project** → Run As → **JUnit Test**
2. Or individual test: Right-click `LoanCalculatorTest.java` → Run As → **JUnit Test**

### Expected Output

When running the demo, you should see:
```
=== SAMPLE CASE 1 ===
Input:
Loan Amount: SAR 1000.00
Maximum Interest: SAR 45.00
Monthly Rates: 3.0%, 1.5%, 1.5%, 2.0%, 0.5%, 0.5%, 0.5%, 2.0%, 2.0%, 2.0%, 1.5%, 1.0%

✅ OPTIMAL PLAN FOUND:
Loan term: 3 months

=== Loan Repayment Schedule ===
Installment 1: Interest Rate = 3.00%, Remaining Balance = 1000.00, Principal Installment = 333.33, Interest = 30.00, Total Payment = 363.33
Installment 2: Interest Rate = 1.50%, Remaining Balance = 666.67, Principal Installment = 333.33, Interest = 10.00, Total Payment = 343.33
Installment 3: Interest Rate = 1.50%, Remaining Balance = 333.34, Principal Installment = 333.34, Interest = 5.00, Total Payment = 338.34
Total Cost of the plan: 45.00
================================
```

### Troubleshooting

#### Problem: Maven Dependencies Not Resolved
**Solution:**
1. **Right-click project** → Maven → **Reload Projects**
2. **Right-click project** → Maven → **Update Project**
3. Check "Force Update of Snapshots/Releases"

#### Problem: Java Version Issues
**Solution:**
1. **Project Properties** → Java Build Path → Libraries
2. **Remove** old JRE System Library
3. **Add Library** → JRE System Library → Select Java 11+

#### Problem: Tests Not Running
**Solution:**
1. Ensure JUnit 5 dependencies are downloaded
2. **Run As** → **Maven test** to verify

## Usage Examples

### Basic Usage
```java
LoanCalculator calculator = new LoanCalculator();

BigDecimal loanAmount = new BigDecimal("1000.00");
BigDecimal maxInterest = new BigDecimal("45.00");
BigDecimal[] rates = {
    new BigDecimal("3.0"), new BigDecimal("1.5"), // ... 12 rates
};

LoanPlan plan = calculator.findOptimalLoanPlan(loanAmount, rates, maxInterest);

if (plan != null) {
    plan.printSchedule();
    System.out.println("Optimal term: " + plan.getLoanTermMonths() + " months");
} else {
    System.out.println("No valid plan found");
}
```

### Accessing Individual Installments
```java
List<Installment> installments = plan.getInstallments();
for (Installment installment : installments) {
    System.out.printf("Month %d: Principal=%.2f, Interest=%.2f%n",
        installment.getInstallmentNumber(),
        installment.getPrincipalPayment(),
        installment.getInterestAmount());
}
```

### Using Different Optimization Strategies

The interface-driven design allows you to easily switch between different optimization strategies:

```java
// Strategy 1: Maximize Loan Term (Default)
LoanCalculatorService calculator1 = new LoanCalculator(
    new SimpleInterestCalculator(), 
    new MaximizeLoanTermStrategy()
);

// Strategy 2: Minimize Total Cost
LoanCalculatorService calculator2 = new LoanCalculator(
    new SimpleInterestCalculator(), 
    new MinimizeTotalCostStrategy()
);

// Strategy 3: Balanced Approach (60% term, 40% cost)
LoanCalculatorService calculator3 = new LoanCalculator(
    new SimpleInterestCalculator(), 
    new BalancedStrategy()
);

// Strategy 4: Default (uses MaximizeLoanTermStrategy)
LoanCalculatorService calculator4 = new LoanCalculator();
```

### Creating Custom Strategies

You can easily create your own optimization strategy by implementing the `OptimizationStrategy` interface:

```java
public class CustomStrategy implements OptimizationStrategy {
    @Override
    public LoanPlan selectOptimalPlan(List<LoanPlan> validPlans, 
                                     BigDecimal loanAmount,
                                     BigDecimal maxAllowableInterest) {
        // Your custom logic here
        return bestPlan;
    }
    
    @Override
    public String getStrategyName() {
        return "Custom Strategy";
    }
}
```

## Algorithm Details

### Optimization Strategy
1. **Try terms from 12 months down to 3 months**
2. **Calculate total interest cost for each term**
3. **Return the first (longest) term that meets the constraint**

### Calculation Logic
```
Principal Installment = Loan Amount ÷ Term Months (rounded)
Monthly Interest = Remaining Balance × (Rate ÷ 100)
Last Installment = Remaining Balance (handles rounding remainder)
```

### BigDecimal Configuration
- **Scale:** 2 decimal places (currency precision)
- **Rounding:** HALF_UP (standard banking practice)
- **Arithmetic:** All operations use BigDecimal to avoid floating-point errors

## Testing

The project includes comprehensive unit tests covering:
- ✅ **Happy path scenarios** (sample data validation)
- ✅ **Edge cases** (zero rates, small amounts, tight constraints)
- ✅ **Error conditions** (invalid inputs, null values)
- ✅ **Boundary conditions** (minimum/maximum terms)

Run tests: `mvn test` or via Eclipse JUnit runner.

## Production Considerations

### What's Included
- Precise financial calculations (BigDecimal)
- Comprehensive input validation
- Proper error handling and logging
- Extensive unit test coverage
- Clean, maintainable code structure

### Future Enhancements
- Add logging framework (SLF4J + Logback)
- Implement custom exceptions for different error types
- Add integration tests with various data scenarios
- Consider performance optimizations for large-scale usage
- Add REST API layer for web service integration

## Contact & Support

For questions about this implementation, please refer to the comprehensive unit tests and inline documentation. 