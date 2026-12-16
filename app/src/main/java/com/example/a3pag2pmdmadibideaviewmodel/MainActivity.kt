package com.example.a3pag2pmdmadibideaviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.a3pag2pmdmadibideaviewmodel.model.Postrea
import com.example.a3pag2pmdmadibideaviewmodel.ui.theme._3PAG2PMDMAdibideaViewModelTheme
import com.example.a3pag2pmdmadibideaviewmodel.viewmodel.PostreakViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _3PAG2PMDMAdibideaViewModelTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PostreakAPP(modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PostreakAPP(postreakViewModel: PostreakViewModel=viewModel(), modifier: Modifier = Modifier) {
    Column() {
        PostreaGehitu(
            gehituPostrea = { izena, prezioa ->
                postreakViewModel.gehituPostrea(izena, prezioa)
            })
        BistaratuZerrenda(postreakViewModel)

    }
}

@Composable
fun BistaratuZerrenda (postreakViewModel: PostreakViewModel=viewModel()){
    LazyColumn{
        items( postreakViewModel.postreak) { PostreaCard(it)
        }
    }
}
@Composable
fun PostreaCard (postrea: Postrea){
    Card() {
        Column() {
            Text(text = "Izena: ${postrea.izena}")
            Text(text = "Prezioa: ${postrea.prezioa}")
        }
    }
}
@Composable
fun PostreaGehitu (gehituPostrea:(String, Double) -> Unit){
    var izena by rememberSaveable {mutableStateOf("")}
    var prezioa by rememberSaveable {mutableStateOf("") }
    Card(){
        TextField(
            value = izena,
            label = {Text(text="Izena")},
            onValueChange = {izena = it}
        )
        TextField(
            value = "$prezioa",
            label = {Text(text="Prezioa")},
            onValueChange = {prezioa = it}
        )
        Button(

            onClick = {
                val prezioaDouble:Double = prezioa.toDoubleOrNull() ?: 0.0
                gehituPostrea(izena, prezioaDouble)
            }
        ) {
            Text(text = "Gehitu")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _3PAG2PMDMAdibideaViewModelTheme {
        PostreakAPP()
    }
}