package com.example.myfirstcomposeapp.ui.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "name_table")
data class NameEntity (
    @PrimaryKey(true)
    val id: Int? = null,
    val name: String
)