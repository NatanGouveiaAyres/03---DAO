package com.example.appdao

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appdao.database.BancoDados
import com.example.appdao.model.IMC
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {

    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtPeso = findViewById<EditText>(R.id.edtPeso)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        val banco = BancoDados.getDatabase(this)

        btnCalcular.setOnClickListener {

            val peso = edtPeso.text.toString()
                .replace(",", ".").toDoubleOrNull()

            val altura = edtAltura.text.toString()
                .replace(",", ".").toDoubleOrNull()

            if (peso == null || altura == null ||
                peso <= 0 || altura <= 0) {

                Toast.makeText(
                    this,
                    "Digite um peso e uma altura válidos.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val imc = peso / (altura * altura)

            val classificacao = when {
                imc < 18.5 -> "Abaixo do peso"
                imc < 25.0 -> "Peso ideal"
                imc < 30.0 -> "Sobrepeso"
                else -> "Obesidade"
            }

            val registro = IMC(
                peso = peso,
                altura = altura,
                resultado = imc,
                classificacao = classificacao
            )

            executor.execute {

                val id = banco.imcDao().inserir(registro)

                runOnUiThread {

                    val intent = Intent(
                        this,
                        ResultadoActivity::class.java
                    )

                    intent.putExtra("ID_IMC", id)

                    startActivity(intent)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }
}
