package com.example.a3pag2pmdmadibideaviewmodel.viewmodel

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a3pag2pmdmadibideaviewmodel.model.Postrea

class PostreaViewModel: ViewModel() {
    private val _postreak: MutableList<Postrea> = mutableStateListOf(
        Postrea(1,"Gazta tarta",5.0),
        Postrea(2, "Tiramisu", 6.0))

    val postreak : List<Postrea> get() = _postreak

    fun gehituPostrea (izena:String, prezioa: Double){
        val id: Int = _postreak.last().id+1
        Log.d ("View Model: ", _postreak.toString())
        _postreak.add(Postrea(id, izena, prezioa))
        Log.d("View Model: ", _postreak.toString())
    }


}