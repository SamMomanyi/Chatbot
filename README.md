# Gemini Chatbot 🤖✨

An Android chatbot application powered by the **Google Gemini API**.  
This project demonstrates API integration, real-time conversation handling, and modern Android UI.

## 🚀 Features
- Chat interface for human–AI interaction
- Connects to **Gemini API** for responses
- Supports multi-turn conversation
- Error handling for failed requests
- Clean and simple UI

## 🛠️ Tech Stack
- **Kotlin**
- **Jetpack Compose** for UI
- **Retrofit** for network calls
- **ViewModel + Coroutines/Flow** for state management
- **Material3** for theming

## 🔑 Setup
1. Get a Gemini API key from Google AI Studio.
2. Create a file `ApiKeys.kt`:
   ```kotlin
   object ApiKeys {
       const val GEMINI_API_KEY = "YOUR_API_KEY"
   }
Run the app and start chatting! 💬

📚 Learning Goals
This project demonstrates:

Integrating LLMs into Android apps

Managing state with Jetpack Compose

Handling JSON requests & responses

Designing a conversational UI