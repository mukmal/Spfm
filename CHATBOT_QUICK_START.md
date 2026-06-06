# 🤖 AI Chatbot - Quick Start Guide

## 30-Second Setup

### 1️⃣ Get OpenAI API Key
Visit: https://platform.openai.com/account/api-keys
- Sign up/Login
- Create new API key
- Copy the key (format: `sk-...`)

### 2️⃣ Set Environment Variable

**Linux/Mac:**
```bash
export OPENAI_API_KEY="sk-your-key-here"
```

**Windows (PowerShell):**
```powershell
$env:OPENAI_API_KEY="sk-your-key-here"
```

**Windows (Command Prompt):**
```cmd
set OPENAI_API_KEY=sk-your-key-here
```

### 3️⃣ Start Backend
```bash
cd /home/mukesh/Downloads/spfm
mvn clean install
mvn spring-boot:run
```

### 4️⃣ Start Frontend
```bash
cd spfm-frontend
npm start
```

### 5️⃣ Test It!
- Open app in browser
- Click 💬 button (bottom-right)
- Ask: "What's my balance?"

✅ **Done!**

---

## 📱 Try These Commands

### Finance Questions
```
"How much did I spend this month?"
"What's my total balance?"
"Top spending category?"
"Give me saving tips"
"How much income did I earn?"
```

### General Questions
```
"Tell me a funny joke"
"How to save money effectively?"
"What's the best investment?"
"Give me a motivation quote"
```

---

## 🐛 Not Working?

### Problem: Chatbot says "not connected to AI"
```
✓ Solution: API key not set
  → Run: export OPENAI_API_KEY="sk-..."
  → Restart the app
```

### Problem: Messages not sending
```
✓ Solution: Check browser console (F12)
  → Check internet connection
  → Check backend is running on :8080
```

### Problem: Backend won't start
```
✓ Solution: Maven build failed
  → Run: mvn clean compile
  → Check Java version (Java 11+)
```

---

## 📚 Documentation

- 📖 **Setup Guide**: `CHATBOT_SETUP.md`
- 📊 **Upgrade Summary**: `CHATBOT_UPGRADE_SUMMARY.md`
- ✅ **Checklist**: `CHATBOT_COMPLETION_CHECKLIST.md`

---

## 💬 Chat Features

✨ **Smart Routing**
- Finance questions → Database queries
- General questions → AI-powered responses

✨ **Modern UI**
- ChatGPT-like interface
- Smooth animations
- Dark mode support
- Mobile responsive

✨ **Conversation Memory**
- AI remembers context
- Multi-turn conversations work naturally
- Never forgets conversation history

---

## 🔒 Security

⚠️ **Never share your API key!**

✅ Keep it in environment variables  
✅ Don't commit to git  
✅ Monitor usage on OpenAI dashboard  
✅ Set spending limits  

---

## 💰 Costs

**Typical usage is very cheap:**
- GPT-3.5-turbo: ~$0.001 per 1K tokens
- Average message: 50-200 tokens
- Cost per message: ~$0.00005 - $0.0002 (less than 1 cent)

**Example:** 1000 messages/month ≈ $0.05-$0.20

---

## 🚀 Architecture

```
You ask something
       ↓
App determines: Finance or General?
       ↓
Finance? → Use your real financial data
General? → Send to OpenAI for AI answer
       ↓
Display response in chat
       ↓
Context saved for next question
```

---

## ✅ Quick Verification

Run these commands to verify setup:

```bash
# 1. Check Java
java -version

# 2. Check Maven
mvn -version

# 3. Check API key is set
echo $OPENAI_API_KEY

# 4. Compile backend
cd /path/to/spfm
mvn clean compile

# 5. Check frontend
cd spfm-frontend
npm list react

# 6. View logs
# (Check browser console: F12 → Console)
```

---

## 🎯 What to Try First

1. **Ask about your finances:**
   - "How much have I spent?"
   - "What's my balance?"

2. **Ask a general question:**
   - "Tell me about investing"
   - "How to budget?"

3. **Try a conversation:**
   - "What's my balance?"
   - "What should I do?"
   - "Any tips?" (AI remembers previous context!)

---

## 📞 Support

| Issue | Solution |
|-------|----------|
| API key problems | Check environment variable |
| Backend won't run | Check if port 8080 is free |
| Frontend won't start | Delete node_modules, run npm install |
| Slow responses | OpenAI servers might be busy |
| Wrong API key | Get new one from platform.openai.com |

---

## 🎉 You're All Set!

Your chatbot is now:
- 🤖 AI-powered (with OpenAI)
- 💰 Finance-aware (uses real data)
- 🎨 Modern UI (ChatGPT-like)
- 📱 Mobile-friendly
- 🌙 Dark mode ready

**Enjoy your AI Finance Assistant!**

---

Last Updated: March 2026
