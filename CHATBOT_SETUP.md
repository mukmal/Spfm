# AI Chatbot Module - Setup Guide

## Overview

This guide explains how to set up and configure the upgraded AI Chatbot module for the Smart Personal Finance Manager (SPFM) application.

## Features

✅ **Smart Intent Detection**
- Automatically detects if queries are finance-related or general
- Finance queries: Uses real database data (balance, expenses, income, etc.)
- General queries: Powered by OpenAI's GPT API

✅ **Modern UI Design**
- ChatGPT-like interface
- Smooth animations
- Dark mode support
- Mobile responsive

✅ **Conversation Context**
- Maintains chat history
- Passes previous messages to AI for better context
- Conversational and natural responses

---

## Backend Setup

### 1. Get OpenAI API Key

1. Go to [https://platform.openai.com/account/api-keys](https://platform.openai.com/account/api-keys)
2. Sign up or log in to OpenAI
3. Create a new API key
4. Copy the key safely (don't share it!)

### 2. Configure Environment Variable

Set the OpenAI API key as an environment variable on your system:

**On Linux/Mac:**
```bash
export OPENAI_API_KEY="sk-..."
```

**On Windows (Command Prompt):**
```cmd
set OPENAI_API_KEY=sk-...
```

**On Windows (PowerShell):**
```powershell
$env:OPENAI_API_KEY="sk-..."
```

**Or add to application.properties:**
```properties
openai.api.key=sk-your-api-key-here
```

### 3. Configuration in application.properties

The following properties are automatically configured:

```properties
# OPENAI CONFIGURATION
openai.api.key=${OPENAI_API_KEY:}           # Your API key
openai.api.url=https://api.openai.com/v1/chat/completions
```

### 4. Verify Backend Setup

```bash
cd /path/to/spfm
mvn clean compile
```

Check for any compilation errors.

---

## Frontend Integration

The chatbot is already integrated in `App.js`. But ensure it's properly imported:

```jsx
import Chatbot from "./components/Chatbot";

// Inside App component, after BrowserRouter and Routes:
<Chatbot />
```

---

## How It Works

### Finance Query Flow
```
User: "How much did I spend this month?"
      ↓
ChatbotService: Detects "expense" + "month" keywords
      ↓
→ Is Finance Query? YES
      ↓
Use ExpenseRepository.getTotalMonthlyExpense()
      ↓
Return: "Your total expense this month is ₹5,234.50"
```

### General Query Flow
```
User: "What's the best way to save money?"
      ↓
ChatbotService: No finance keywords found
      ↓
→ Is Finance Query? NO
      ↓
Call AIService.getAIResponse()
      ↓
Send to OpenAI API with conversation history
      ↓
Return: AI generated response
```

---

## API Endpoints

### POST /api/chatbot/ask

Send a message to the chatbot.

**Request:**
```json
{
  "message": "What's my balance?",
  "conversationHistory": [
    {
      "role": "user",
      "content": "Hi"
    },
    {
      "role": "assistant",
      "content": "Hello! How can I help?"
    }
  ]
}
```

**Response:**
```json
{
  "success": true,
  "message": "Chatbot response generated successfully",
  "data": {
    "reply": "Your total balance is ₹25,000.00"
  },
  "timestamp": "2026-03-22T18:35:00"
}
```

---

## Supported Finance Queries

The chatbot recognizes these keywords for finance queries:

- **Balance/Account**: "balance", "total balance", "account", "how much"
- **Expenses**: "expense", "spent", "spending", "cost", "payment"
- **Income**: "income", "earned", "earning", "money received"
- **Categories**: "top", "highest", "category", "budget"
- **Savings**: "tips", "advice", "save", "saving", "suggestions"

---

## Features Explained

### 1. Smart Intent Detection
The service checks if a message contains finance keywords. If yes, it uses database logic. Otherwise, it calls OpenAI.

```java
if (isFinanceQuery(userMessage)) {
    // Use database
} else {
    // Use AI
}
```

### 2. Conversation History
The last 10 messages are passed to OpenAI for better context:

```javascript
const conversationHistory = messages
  .slice(-10)
  .map(msg => ({
    role: msg.type === "user" ? "user" : "assistant",
    content: msg.text
  }));
```

### 3. Error Handling
- If API key is not set, graceful fallback
- Network errors are caught and handled
- User-friendly error messages

---

## Testing the Chatbot

### Test Finance Query
```
User: "What's my total balance?"
Expected: Real balance from database
```

### Test General Query
```
User: "Tell me a funny joke"
Expected: AI-generated funny response
```

### Test Budget Query
```
User: "What's my budget for groceries?"
Expected: Category spending info
```

---

## Troubleshooting

### Issue: "I'm not connected to AI right now"

**Cause**: OpenAI API key not configured
**Solution**: 
1. Verify `OPENAI_API_KEY` environment variable is set
2. Check `application.properties` for the key
3. Restart the application

### Issue: "Sorry, I'm unable to respond"

**Cause**: Network issue or API rate limit
**Solution**:
1. Check internet connection
2. Check OpenAI status: https://status.openai.com
3. Check API rate limits on OpenAI dashboard
4. Retry after a moment

### Issue: Chatbot not appearing on frontend

**Cause**: Component not imported
**Solution**:
1. Verify `import Chatbot from "./components/Chatbot"` in App.js
2. Verify `<Chatbot />` is inside BrowserRouter
3. Check browser console for errors

---

## Configuration Options

### Model Settings (in AIService.java)

```java
private static final String MODEL = "gpt-3.5-turbo";  // Can change to gpt-4
private static final double TEMPERATURE = 0.7;         // 0-2, higher = more creative
private static final int MAX_TOKENS = 500;             // Max response length
```

---

## Security Considerations

⚠️ **Never expose your API key:**
- Don't commit to git
- Use environment variables
- Don't share with unauthorized people

💡 **Best Practices:**
- Use environment variables (recommended)
- Rotate keys regularly
- Monitor API usage on OpenAI dashboard
- Set spending limits on OpenAI account

---

## Costs

OpenAI charges per token used:
- **GPT-3.5-turbo**: ~$0.001 per 1K tokens (very cheap)
- **GPT-4**: ~$0.03 per 1K tokens (more expensive but better)

Each message typically uses 50-200 tokens depending on length.

---

## Future Enhancements

- [ ] Add chat persistence (save to database)
- [ ] Add chat history export
- [ ] Add sentiment analysis
- [ ] Add multi-language support
- [ ] Integrate with more AI providers (Gemini, Claude)
- [ ] Add voice input/output
- [ ] Add rate limiting per user

---

## Support

For issues with:
- **OpenAI API**: https://help.openai.com
- **SPFM Project**: Check GitHub issues
- **Spring Boot**: https://spring.io/projects/spring-boot

---

Last Updated: March 2026
