# 🎯 Budget vs Actual Component - Code Examples

## Basic Usage

### Example 1: Simple Integration (Current)
```javascript
// In Dashboard.js
import BudgetVsActual from "../components/BudgetVsActual";

export default function Dashboard() {
  const [totalExpense, setTotalExpense] = useState(0);
  
  // ... fetch data ...
  
  return (
    <Container>
      {/* ... other rows ... */}
      
      {/* ROW 3.5 - Budget vs Actual */}
      <Row className="mb-4">
        <Col md={6}>
          <BudgetVsActual actualSpending={totalExpense} />
        </Col>
      </Row>
      
      {/* ... rest of dashboard ... */}
    </Container>
  );
}
```

---

## Customization Examples

### Example 2: Custom Budget Amount
```javascript
// Option A: Direct modification in component
// BudgetVsActual.js - Line 10
const [budgetAmount] = useState(10000); // Changed from 5000

// Option B: Pass as prop (future enhancement)
<BudgetVsActual 
  actualSpending={totalExpense} 
  budget={10000}  // Add this prop
/>
```

### Example 3: Fetch Budget from API
```javascript
// BudgetVsActual.js - Enhanced version
import { useState, useEffect } from "react";
import { getBudgetData } from "../api/budgetApi";

function BudgetVsActual({ actualSpending = 0 }) {
  const [budgetAmount, setBudgetAmount] = useState(5000);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchBudget();
  }, []);

  const fetchBudget = async () => {
    try {
      const response = await getBudgetData();
      setBudgetAmount(response.data.budget || 5000);
      setLoading(false);
    } catch (error) {
      console.error("Error fetching budget:", error);
      setLoading(false);
    }
  };

  if (loading) return <div>Loading...</div>;

  // ... rest of component
}
```

### Example 4: Multiple Budget Categories
```javascript
// Enhanced version with category budgets
function BudgetVsActual({ expenses = [] }) {
  const [budgets, setBudgets] = useState({
    groceries: 3000,
    transport: 2000,
    entertainment: 1500,
    utilities: 1000
  });

  const calculateByCategory = () => {
    return expenses.reduce((acc, expense) => {
      const category = expense.category.toLowerCase();
      acc[category] = (acc[category] || 0) + expense.amount;
      return acc;
    }, {});
  };

  const actualByCategory = calculateByCategory();

  return (
    <Row>
      {Object.keys(budgets).map(category => (
        <Col md={6} key={category}>
          <BudgetCard
            category={category}
            budget={budgets[category]}
            actual={actualByCategory[category] || 0}
          />
        </Col>
      ))}
    </Row>
  );
}
```

---

## Alert Threshold Customization

### Example 5: Custom Warning Thresholds
```javascript
// BudgetVsActual.js - Modify warning levels
const WARNING_THRESHOLD = 75;  // Changed from 80
const CRITICAL_THRESHOLD = 95; // Added new level

useEffect(() => {
  const percentage = (actualSpending / budgetAmount) * 100;
  setPercentageUsed(Math.min(percentage, 100));
  setIsExceeded(actualSpending > budgetAmount);
  setRemaining(Math.max(budgetAmount - actualSpending, 0));
}, [actualSpending, budgetAmount]);

// In render:
{percentageUsed > CRITICAL_THRESHOLD && !isExceeded && (
  <div className="alert-critical">
    <strong>🔴 Critical! Budget Almost Exceeded</strong>
    <p>You have used {Math.round(percentageUsed)}% of your budget.</p>
  </div>
)}

{percentageUsed > WARNING_THRESHOLD && percentageUsed <= CRITICAL_THRESHOLD && !isExceeded && (
  <div className="alert-warning">
    <strong>🟡 Warning</strong>
    <p>You have used {Math.round(percentageUsed)}% of your budget.</p>
  </div>
)}
```

---

## Color Customization

### Example 6: Custom Color Scheme
```css
/* BudgetVsActual.css - Change colors */

/* Option 1: Change for all users */
.status-item .budget-value {
  color: #00D9FF; /* Changed from #4BC0C0 */
}

.status-item .spending-value {
  color: #FF6B9D; /* Changed from #36A2EB */
}

/* Option 2: Custom theme variant */
.budget-card.custom-theme {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.budget-card.custom-theme .status-item .label {
  color: #e0c3fc;
}

.budget-card.custom-theme .progress-bar-fill.normal {
  background: linear-gradient(90deg, #667eea, #764ba2);
}

/* Option 3: Season/Holiday colors */
.budget-card.festive {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.budget-card.festive .progress-bar-fill.normal {
  background: linear-gradient(90deg, #FF6B35, #F7931E);
}
```

---

## Layout Customization

### Example 7: Full-Width Layout
```javascript
// Dashboard.js - Make component full width
<Row className="mb-4">
  <Col md={12}> {/* Changed from md={6} */}
    <BudgetVsActual actualSpending={totalExpense} />
  </Col>
</Row>
```

### Example 8: Compact Variant
```javascript
// Create a compact version
function BudgetVsActualCompact({ actualSpending = 0 }) {
  return (
    <Card className="budget-card-compact">
      <Card.Body>
        <Card.Title className="small">Budget Status</Card.Title>
        <div className="d-flex justify-content-between">
          <div>
            <p className="small">Budget: ₹5000</p>
            <p className="small">Spent: ₹{actualSpending}</p>
          </div>
          <div className="text-end">
            <p className="h6">{Math.round((actualSpending / 5000) * 100)}%</p>
            <ProgressBar now={(actualSpending / 5000) * 100} />
          </div>
        </div>
      </Card.Body>
    </Card>
  );
}
```

---

## Advanced Features

### Example 9: Budget Comparison with Previous Month
```javascript
function BudgetVsActual({ actualSpending = 0, previousMonthSpending = 0 }) {
  const [budgetAmount] = useState(5000);
  const previousSpent = previousMonthSpending || actualSpending;
  const percentageChange = ((actualSpending - previousSpent) / previousSpent * 100);

  return (
    <Card className="budget-card">
      <Card.Body>
        {/* Original content */}
        
        {/* New comparison section */}
        <div className="comparison-section">
          <h6>vs Previous Month</h6>
          {percentageChange > 0 ? (
            <p className="text-danger">
              📈 {Math.abs(percentageChange).toFixed(1)}% higher
            </p>
          ) : (
            <p className="text-success">
              📉 {Math.abs(percentageChange).toFixed(1)}% lower
            </p>
          )}
        </div>
      </Card.Body>
    </Card>
  );
}
```

### Example 10: Monthly Trend (Multiple Months)
```javascript
function BudgetVsActualTrend({ monthlyData = [] }) {
  return (
    <Card className="budget-card">
      <Card.Body>
        <Card.Title>Budget Trends (6 Months)</Card.Title>
        <Bar 
          data={{
            labels: monthlyData.map(m => m.month),
            datasets: [
              {
                label: 'Budget',
                data: monthlyData.map(m => m.budget),
                backgroundColor: '#4BC0C0'
              },
              {
                label: 'Actual',
                data: monthlyData.map(m => m.actual),
                backgroundColor: '#36A2EB'
              }
            ]
          }}
        />
      </Card.Body>
    </Card>
  );
}
```

---

## Testing Examples

### Example 11: Unit Testing
```javascript
// BudgetVsActual.test.js
import { render, screen } from '@testing-library/react';
import BudgetVsActual from './BudgetVsActual';

describe('BudgetVsActual Component', () => {
  test('renders budget value correctly', () => {
    render(<BudgetVsActual actualSpending={3000} />);
    expect(screen.getByText('₹ 5,000')).toBeInTheDocument();
  });

  test('displays spending value', () => {
    render(<BudgetVsActual actualSpending={3000} />);
    expect(screen.getByText('₹ 3,000')).toBeInTheDocument();
  });

  test('shows warning when > 80%', () => {
    render(<BudgetVsActual actualSpending={4500} />);
    expect(screen.getByText(/Approaching Budget Limit/i)).toBeInTheDocument();
  });

  test('shows exceeded message when > 100%', () => {
    render(<BudgetVsActual actualSpending={5500} />);
    expect(screen.getByText(/Budget Exceeded/i)).toBeInTheDocument();
  });

  test('calculates percentage correctly', () => {
    render(<BudgetVsActual actualSpending={2500} />);
    expect(screen.getByText('50%')).toBeInTheDocument();
  });
});
```

---

## API Integration Example

### Example 12: Complete Backend Integration
```javascript
// api/budgetApi.js
import axios from 'axios';

export const getBudgetData = async (userId) => {
  try {
    const response = await axios.get(`/api/budgets/${userId}`);
    return response.data;
  } catch (error) {
    console.error('Error fetching budget:', error);
    throw error;
  }
};

export const saveBudget = async (userId, budget) => {
  try {
    const response = await axios.post(`/api/budgets/${userId}`, { budget });
    return response.data;
  } catch (error) {
    console.error('Error saving budget:', error);
    throw error;
  }
};

export const getBudgetHistory = async (userId) => {
  try {
    const response = await axios.get(`/api/budgets/${userId}/history`);
    return response.data;
  } catch (error) {
    console.error('Error fetching budget history:', error);
    throw error;
  }
};

// BudgetVsActual.js - Using API
import { useEffect, useState } from 'react';
import { getBudgetData } from '../api/budgetApi';

function BudgetVsActual({ actualSpending = 0, userId }) {
  const [budgetAmount, setBudgetAmount] = useState(5000);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (userId) {
      fetchBudget();
    }
  }, [userId]);

  const fetchBudget = async () => {
    try {
      const data = await getBudgetData(userId);
      setBudgetAmount(data.budget);
    } catch (error) {
      console.error('Error:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div>Loading...</div>;

  // ... rest of component
}
```

---

## Real-World Scenarios

### Example 13: Personal Finance App
```javascript
// Usage in personal finance dashboard
<BudgetVsActual 
  actualSpending={totalCurrentMonthExpenses} 
/>
```

### Example 14: Team Expense Tracking
```javascript
// Usage with team budget
<BudgetVsActual 
  actualSpending={teamTotalSpending}
  // Could be enhanced with:
  // budget={teamBudgetLimit}
  // category="Project A"
  // period="Q1"
/>
```

### Example 15: Business Dashboard
```javascript
// Multiple budget cards for different departments
const departments = ['IT', 'HR', 'Marketing', 'Operations'];

return (
  <Row>
    {departments.map(dept => (
      <Col md={6} key={dept}>
        <BudgetVsActual 
          actualSpending={departmentSpending[dept]}
        />
      </Col>
    ))}
  </Row>
);
```

---

## Performance Optimization

### Example 16: Memoization (Optional)
```javascript
import React, { useMemo } from 'react';

function BudgetVsActual({ actualSpending = 0 }) {
  const [budgetAmount] = useState(5000);

  const calculations = useMemo(() => ({
    percentageUsed: (actualSpending / budgetAmount) * 100,
    isExceeded: actualSpending > budgetAmount,
    remaining: Math.max(budgetAmount - actualSpending, 0)
  }), [actualSpending, budgetAmount]);

  // Use calculations in render
}
```

---

## Accessibility Enhancement

### Example 17: ARIA Labels
```javascript
<div 
  className="progress-bar-fill"
  role="progressbar"
  aria-valuenow={percentageUsed}
  aria-valuemin="0"
  aria-valuemax="100"
  aria-label="Budget usage progress"
>
  {Math.round(percentageUsed)}%
</div>
```

---

## Summary

These examples cover:
- ✅ Basic usage
- ✅ Color customization
- ✅ Layout variations
- ✅ API integration
- ✅ Advanced features
- ✅ Testing
- ✅ Real-world scenarios
- ✅ Performance optimization
- ✅ Accessibility

Choose the example(s) that best fit your needs and customize as required!

---

**Last Updated:** April 5, 2026
**Version:** 1.0
**Status:** Ready to Use ✅
