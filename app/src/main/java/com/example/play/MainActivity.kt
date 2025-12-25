package com.example.play

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.play.ui.theme.PlayTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity(){
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      PlayTheme {
        Column(modifier = Modifier.statusBarsPadding()) {

        }
      }
    }
  }
}


class AppViewModel : ViewModel() {
  suspend fun getData(): String{
    delay(5000)
    return "we got data"
  }

  companion object{


    val Factory =  object : ViewModelProvider.Factory {
      override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if(modelClass.isAssignableFrom(AppViewModel::class.java)){
          return AppViewModel() as T
        }
        throw IllegalStateException()

      }
    }
  }
}
