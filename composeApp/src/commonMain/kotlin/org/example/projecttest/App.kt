package org.example.projecttest

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlinprojecttest.composeapp.generated.resources.Res
import kotlinprojecttest.composeapp.generated.resources.arsenal
import kotlinx.coroutines.launch
import org.example.projecttest.networking.InsultApiClient
import org.example.projecttest.svgImages.Arsenalfc
import org.example.projecttest.utils.onError
import org.example.projecttest.utils.onSuccess


@Composable
@Preview
fun App(
    batteryLevelManager: BatteryLevelManager,
    client: InsultApiClient?=null
) {
    val scope=rememberCoroutineScope()
    MaterialTheme {
        if (client!=null){
            scope.launch {
                client.censorClient("hey dick")
                    .onSuccess {
                        println("Success: $it")
                    }
                    .onError {
                        println("Error: $it")
                    }
            }
        }
     
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
            
        ){
      Column {
          Image(
              imageVector = Arsenalfc,
              contentDescription = null,
              modifier = Modifier.size(120.dp)
          )
          
          Text(text = "Battery leve: ${batteryLevelManager.getBatteryLevel()} ",
              style = TextStyle.Default,
              color = Color.Blue
          )
      }
        }
    }
}