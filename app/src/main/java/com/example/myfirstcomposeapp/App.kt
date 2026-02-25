package com.example.myfirstcomposeapp

import android.app.Application
import com.example.myfirstcomposeapp.ui.data.MainDb

class App: Application() {
    val database by lazy { MainDb.createDataBase(this) }
}