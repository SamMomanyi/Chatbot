package com.example.simplebot

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.simplebot.ui.theme.SimpleBotTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //to enable shatpage and viewmodel to communicate ,
        //create viewmodel class and its functions
        //instantiate viewmodel class here in main to pass it to mainScreen
        //pass the function in onMessage send using viewModel.onMessageSend(it)
        val chatViewModel = ViewModelProvider(this)[ChatViewModel::class.java]
        setContent {
            SimpleBotTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   mainScreen(
                        modifier = Modifier.padding(innerPadding)
                            .fillMaxSize(),
                       chatViewModel
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun mainScreen(modifier : Modifier = Modifier,viewModel: ChatViewModel) {
    chatPage(modifier,viewModel)
}

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SimpleBotTheme {
        mainScreen(viewModel = ChatViewModel())
    }
}