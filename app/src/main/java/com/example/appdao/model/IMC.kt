package com.example.appdao.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "imc")
data class IMC(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val peso: Double,

    val altura: Double,

    val resultado: Double,

    val classificacao: String
)