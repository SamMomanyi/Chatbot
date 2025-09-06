package com.example.simplebot

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplebot.Constants.apiKey
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.launch

//we will create the sendMessage Method here
class ChatViewModel: ViewModel() {
    //to use the api dependecy as written in documnetation
    //we have to create the generativeModel(needs model name and API key which we have to create) the the startchat the send the message
    //to get APIkey start by searching gemini API Key -> GOOGLE AI STUDIO ->GET API KEY->login->createapikey->create apikey in new project ->copy->create constant class and save it there
    val generativeModel : GenerativeModel = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = Constants.apiKey
    )
    //when we send the message it will be one message model and receive it will be another message model
    val messageList by lazy {
        mutableStateListOf<MessageModel>()
    }
    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun sendMessage(question : String){
//        Log.i("In ChatViewModel",question)
        //from here we need to send the message to the API
        //since it will take some time to send and get data from api we will use coroutines
        viewModelScope.launch {
            try {
                //from documentation first we create chat then send message
                val chat = generativeModel.startChat(
                    //send history to API
                    history = messageList.map {
                        content(it.role) { text(it.message) }
                    }.toList()
                )
                //before sending we add message model
                messageList.add(MessageModel(question, "user"))
                //since we take some time to show message we can add since it is fake remove it when we get real message removeLast()
                messageList.add(MessageModel("Typing.....", "model"))
                val response = chat.sendMessage(question)
                //and same when receiving
                messageList.removeLast()
                messageList.add(MessageModel(response.text.toString(), "model"))
//            Log.i("Responsefrom gem",response.text.toString())
                //since we know receive the message we can implement MessageModel to take the message and show it in UI
            }catch(e : Exception){
                messageList.removeLast()
                messageList.add(MessageModel("Error : " +e.message.toString(), " model"))
            }
        }

    }
}
