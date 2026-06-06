package com.mukesh.spfm.service;

import com.mukesh.spfm.dto.ChatRequestDTO;
import com.mukesh.spfm.dto.ChatResponseDTO;
import com.mukesh.spfm.entity.User;
import com.mukesh.spfm.repository.ExpenseRepository;
import com.mukesh.spfm.repository.IncomeRepository;
import com.mukesh.spfm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatbotService {

    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;
    private final AIService aiService;

    public ChatResponseDTO processMessage(ChatRequestDTO request, Authentication authentication) {
        return processMessage(request, authentication, null);
    }

    public ChatResponseDTO processMessage(ChatRequestDTO request, Authentication authentication, 
                                         List<Map<String, String>> conversationHistory) {
        String userMessage = request.getMessage().toLowerCase().trim();
        String email = authentication.getName();

        String reply;

        // Detect if message is finance-related
        if (isFinanceQuery(userMessage)) {
            reply = handleFinanceQuery(userMessage, email);
        } else {
            // Send to AI for general questions
            reply = aiService.getAIResponse(request.getMessage(), conversationHistory);
        }

        return ChatResponseDTO.builder()
                .reply(reply)
                .build();
    }

    /**
     * Detect if the query is finance-related
     */
    private boolean isFinanceQuery(String message) {
        String[] financeKeywords = {
                "balance", "total balance", "account", "how much", "how many",
                "expense", "spent", "spending", "cost", "payment",
                "income", "earned", "earning", "money received",
                "top", "highest", "category", "budget", "save",
                "tips", "advice", "saving", "suggestions", "reduce",
                "monthly", "this month", "report", "summary", "breakdown",
                "transaction", "transfer", "deposit", "withdrawal",
                "category breakdown", "expense report"
        };

        for (String keyword : financeKeywords) {
            if (message.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Handle finance-specific queries
     */
    private String handleFinanceQuery(String userMessage, String email) {
        if (containsKeywords(userMessage, "balance", "total balance", "how much", "account")) {
            return getTotalBalance(email);
        } else if (containsKeywords(userMessage, "expense", "spent", "spending", "this month", "cost")) {
            return getTotalExpenseThisMonth(email);
        } else if (containsKeywords(userMessage, "income", "earned", "earning", "this month", "received")) {
            return getTotalIncomeThisMonth(email);
        } else if (containsKeywords(userMessage, "top", "highest", "category", "spending", "expense")) {
            return getTopSpendingCategory(email);
        } else if (containsKeywords(userMessage, "tips", "advice", "save", "saving", "suggestions", "reduce")) {
            return getFinancialTips();
        } else {
            return "I can help with your finances! Try asking about your balance, expenses, income, spending categories, or saving tips.";
        }
    }

    private boolean containsKeywords(String message, String... keywords) {
        for (String keyword : keywords) {
            if (message.contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    private String getTotalBalance(String email) {
        try {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            BigDecimal totalBalance = user.getTotalBalance() != null ? user.getTotalBalance() : BigDecimal.ZERO;

            return String.format("Your total balance is ₹%.2f", totalBalance.doubleValue());
        } catch (Exception e) {
            return "Sorry, I couldn't retrieve your balance. Please try again later.";
        }
    }

    private String getTotalExpenseThisMonth(String email) {
        try {
            LocalDate now = LocalDate.now();
            int month = now.getMonthValue();
            int year = now.getYear();

            Double totalExpense = expenseRepository.getTotalMonthlyExpense(email, month, year);
            totalExpense = totalExpense != null ? totalExpense : 0.0;

            if (totalExpense == 0.0) {
                return "You haven't spent anything this month yet.";
            }

            return String.format("Your total expense this month is ₹%.2f", totalExpense);
        } catch (Exception e) {
            return "Sorry, I couldn't calculate your expenses. Please try again later.";
        }
    }

    private String getTotalIncomeThisMonth(String email) {
        try {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<com.mukesh.spfm.entity.Income> incomes = incomeRepository.findByUserId(user.getId());

            LocalDate now = LocalDate.now();
            int month = now.getMonthValue();
            int year = now.getYear();

            double totalIncome = incomes.stream()
                    .filter(income -> income.getDate() != null &&
                            income.getDate().getMonthValue() == month &&
                            income.getDate().getYear() == year)
                    .mapToDouble(income -> income.getAmount() != null ? income.getAmount() : 0.0)
                    .sum();

            if (totalIncome == 0.0) {
                return "You haven't recorded any income this month yet.";
            }

            return String.format("Your total income this month is ₹%.2f", totalIncome);
        } catch (Exception e) {
            return "Sorry, I couldn't calculate your income. Please try again later.";
        }
    }

    private String getTopSpendingCategory(String email) {
        try {
            LocalDate now = LocalDate.now();
            int month = now.getMonthValue();
            int year = now.getYear();

            List<Object[]> categories = expenseRepository.getMonthlyCategorySummary(email, month, year);

            if (categories.isEmpty()) {
                return "You don't have any expenses recorded this month.";
            }

            Object[] topCategory = categories.stream()
                    .max((a, b) -> ((Number) b[1]).doubleValue() > ((Number) a[1]).doubleValue() ? 1 : -1)
                    .orElse(null);

            if (topCategory != null) {
                String categoryName = String.valueOf(topCategory[0]);
                Double amount = ((Number) topCategory[1]).doubleValue();
                return String.format("Your top spending category this month is '%s' with ₹%.2f spent", categoryName, amount);
            } else {
                return "No spending data available for this month.";
            }
        } catch (Exception e) {
            return "Sorry, I couldn't determine your top spending category. Please try again later.";
        }
    }

    private String getFinancialTips() {
        String[] tips = {
                "📊 Track your daily expenses to identify spending patterns.",
                "💰 Create a budget for each expense category and stick to it.",
                "🎯 Set a monthly savings goal (aim for 10-20% of your income).",
                "🛑 Avoid impulse purchases - wait 24 hours before buying non-essentials.",
                "💳 Use cashback and rewards programs to maximize savings.",
                "📱 Review your subscriptions monthly and cancel unused ones.",
                "🏦 Build an emergency fund with 3-6 months of expenses.",
                "🚗 Consider carpooling or using public transport to save on fuel."
        };

        int randomIndex = (int) (Math.random() * tips.length);
        return "💡 Saving Tip: " + tips[randomIndex];
    }
}
