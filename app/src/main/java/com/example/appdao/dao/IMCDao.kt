package com.example.appdao.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import com.example.appdao.model.IMC

@Dao
interface IMCDao {

    @Insert
    fun inserir(imc: IMC): Long

    @Query("SELECT * FROM imc ORDER BY id DESC")
    fun listarTodos(): List<IMC>

    @Query("SELECT * FROM imc WHERE id = :id")
    fun buscarPorId(id: Int): IMC?

    @Delete
    fun deletar(imc: IMC)
}