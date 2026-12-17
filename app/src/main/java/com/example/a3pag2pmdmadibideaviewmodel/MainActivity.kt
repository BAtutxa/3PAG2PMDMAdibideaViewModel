package com.example.a3pag2pmdmadibideaviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a3pag2pmdmadibideaviewmodel.ui.theme._3PAG2PMDMAdibideaViewModelTheme
import com.example.a3pag2pmdmadibideaviewmodel.viewmodel.PostreaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _3PAG2PMDMAdibideaViewModelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PostreakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PostreakAPP(modifier: Modifier = Modifier) {
    PostreakForm()
}

@Composable
fun PostreakForm (postreakVM: PostreaViewModel = viewModel()){
    var izena:String by rememberSaveable { mutableStateOf("") }
    var prezioa:String by rememberSaveable { mutableStateOf("") }

    Card(){
        TextField(
            value = izena,
            onValueChange = {izena = it},
            label = {Text(text = "Izena")}
        )
        TextField(
            value = prezioa,
            onValueChange = {prezioa = it},
            label = {Text(text = "Prezioa")}
        )
        Button(
            onClick = {
                val prezioaDouble = prezioa.toDoubleOrNull() ?: 0.0
                postreakVM.gehituPostrea(izena,prezioaDouble)

            }
        ) {
            Text(text = "Gehitu")
        }
    }
}

@Composable
fun BistaratuPostreak (){

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _3PAG2PMDMAdibideaViewModelTheme {
        PostreakAPP()
    }
}