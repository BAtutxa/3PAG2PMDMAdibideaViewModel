package com.example.a3pag2pmdmadibideaviewmodel.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a3pag2pmdmadibideaviewmodel.model.Postrea

class PostreakViewModel : ViewModel() {
    private val _postreak = mutableStateListOf<Postrea>(
        Postrea(1, "Gazta tarta", 5.0),
        Postrea(2, "Tiramisu", 6.0)
    )

    val postreak: List<Postrea> get() = _postreak

    fun gehituPostrea (izena:String, prezioa:Double){
        Log.d("ViewModel","deia eginda $izena $prezioa")
        val hurrengoID = _postreak.last().id+1
        _postreak.add(Postrea(hurrengoID, izena, prezioa))
        Log.d("ViewModel","deia eginda ${_postreak.toString()}")


    }
}