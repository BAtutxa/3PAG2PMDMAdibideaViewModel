package com.example.a3pag2pmdmadibideaviewmodel

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a3pag2pmdmadibideaviewmodel.model.Postrea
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
                        modifier = Modifier.padding(innerPadding, )
                    )
                }
            }
        }
    }
}

@Composable
fun PostreakAPP(postreakVM: PostreaViewModel= viewModel(),modifier: Modifier = Modifier) {
    Column() {
        PostreakForm(onPostreaGehitu = { izena, prezioa ->
            postreakVM.gehituPostrea(izena, prezioa)
        })
        Spacer(modifier.size(20.dp))
        PostreakBistaratu(postreakVM.postreak)
    }
}
@Composable
fun PostreakBistaratu (postreak:List<Postrea>){
    LazyColumn {
        items(postreak) {PostreaCard(it)}
    }
}

@Composable
fun PostreaCard (postrea: Postrea){
    Card() {
        Column() {
            Text(text = postrea.izena, style = MaterialTheme.typography.titleLarge)
            Text(text = "$postrea.prezioa", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun PostreakForm (onPostreaGehitu:(String, Double) -> Unit){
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
                onPostreaGehitu(izena,prezioaDouble)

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