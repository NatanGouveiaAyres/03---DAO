package com.example.appdao

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appdao.database.BancoDados
import java.util.concurrent.Executors

class ResultadoActivity : AppCompatActivity() {

    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtIMC = findViewById<TextView>(R.id.txtIMC)
        val txtClassificacao =
            findViewById<TextView>(R.id.txtClassificacao)

        val id = intent.getLongExtra("ID_IMC", -1L)

        val banco = BancoDados.getDatabase(this)

        executor.execute {

            val registro = banco.imcDao().buscarPorId(id.toInt())

            runOnUiThread {

                if (registro != null) {

                    txtIMC.text =
                        "Seu IMC: %.2f".format(registro.resultado)

                    txtClassificacao.text =
                        registro.classificacao

                } else {

                    Toast.makeText(
                        this,
                        "Registro não encontrado.",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }
}
