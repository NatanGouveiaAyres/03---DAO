package com.example.appdao.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.appdao.dao.IMCDao
import com.example.appdao.model.IMC

@Database(
    entities = [IMC::class],
    version = 1,
    exportSchema = false
)
abstract class BancoDados : RoomDatabase() {

    abstract fun imcDao(): IMCDao

    companion object {

        @Volatile
        private var INSTANCE: BancoDados? = null

        fun getDatabase(context: Context): BancoDados {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BancoDados::class.java,
                    "banco_imc"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}