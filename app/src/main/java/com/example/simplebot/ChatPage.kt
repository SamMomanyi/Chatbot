package com.example.simplebot

import android.inputmethodservice.Keyboard
import android.os.Build
import android.text.Layout
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simplebot.ui.theme.ColorModelMessage
import com.example.simplebot.ui.theme.ColorUserMessage
import com.example.simplebot.ui.theme.Purple80

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun chatPage(modifier : Modifier = Modifier,viewModel: ChatViewModel){
    Text( text = "Chat Page")
    //first we design the header
    Column(
        modifier = modifier
    ){
        appHeader()
        messageList(modifier = Modifier.weight(1f),messageList =  viewModel.messageList)
        messageInput(onMessageSend = {
            viewModel.sendMessage(it)
        })
    }
}
@Composable
fun appHeader(){
    Box(modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.primary )
    ){
        Text(modifier = Modifier
            .padding(16.dp) ,
            text = "Easy Bot",
            color  = Color.White,
            fontSize = 22.sp)
    }

}
@Composable
fun messageInput(onMessageSend : (String) -> Unit){

    var message by remember {
        mutableStateOf("")
    }

    Row(
        modifier = Modifier
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){

        OutlinedTextField(
            //prevent text button from moving outside the field
            modifier = Modifier
                .weight(1f), //outline text field know grows or shrinks to fill maxwidth
            value = message ,
            onValueChange = {
                //whatever we type
                message = it
            } , //remeber label should always be a composable
            label = { Text("Ask Anything")}
        )
        IconButton(onClick = {
            //onclikc take the message then clear
            //check if message is empty to prevent sending empty messages
            if(message.isNotEmpty()){
                onMessageSend(message);
                message = ""
            }

        }){
            Icon(imageVector = Icons.Default.Send
                , contentDescription = "Send")
        }
    }
}
//created after implementation of messagemodeland much more
@Composable
fun messageList(modifier : Modifier = Modifier, messageList : List<MessageModel>){
    //check if message list is empty then show icon
    //res->new->vectorasset->search->questionanswer->
    if(messageList.isEmpty()){
        //final touches
        //we use modifier passed above
        Column(modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center){
            Icon(
                modifier = Modifier.size (60.dp),
                painter = painterResource(id = R.drawable.baseline_question_answer_24),
                contentDescription = "Empty chat",
                tint = Purple80
            )
            Text(
                text = "Ask me anything ",
                style = TextStyle( fontSize = 22.sp))
        }
    }else {
        //column stacks items ontop of each other
        LazyColumn(
            modifier = modifier,
            reverseLayout = true //for last message to appear first
        ) {
            items(messageList.reversed()) {
//            Text(text = it.message) <- for testing
                //we know need to design the UI
                MessageRow(messageModel = it)
            }
        }
    }
}

@Composable
fun MessageRow(messageModel: MessageModel){
    val isModel = messageModel.role == "model";
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
            .fillMaxWidth()) {
            Box( modifier = Modifier
                .align(
                    if (isModel) Alignment.BottomStart else Alignment.BottomEnd
                )
                .padding(
                    start = if(isModel) 8.dp else 70.dp,
                    end = if(isModel) 70.dp else 8.dp,
                    top = 8.dp,
                    bottom = 8.dp
                )
                .clip(RoundedCornerShape(48f))
                .background(if (isModel) ColorModelMessage else ColorUserMessage)
                .padding(16.dp)
            ) {
                //wrap inside a box to create the left right alignment //then yet inside another box
                //wrap inside select container
                SelectionContainer  {
                    Text(
                        text = messageModel.message,
                        fontWeight = FontWeight.W500,
                        color = Color.White,
                    )
                }
            }
        }
    }
}
