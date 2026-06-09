package com.example.calculadorafreteindustrial

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editRegiao: EditText
    private lateinit var editValorMercadoria: EditText
    private lateinit var textPercentualFrete: TextView
    private lateinit var textValorFrete: TextView
    private lateinit var textValorTotalFrete: TextView
    private lateinit var buttonCalcularFrete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editRegiao          = findViewById(R.id.editRegiao)
        editValorMercadoria = findViewById(R.id.editValorMercadoria)
        textPercentualFrete = findViewById(R.id.textPercentualFrete)
        textValorFrete      = findViewById(R.id.textValorFrete)
        textValorTotalFrete = findViewById(R.id.textValorTotalFrete)
        buttonCalcularFrete = findViewById(R.id.buttonCalcularFrete)

        buttonCalcularFrete.setOnClickListener {
            calcularFreteIndustrial()
        }
    }

    private fun calcularFreteIndustrial() {
        val regiao = editRegiao.text.toString().trim().uppercase()
        val valorMercadoria = editValorMercadoria.text.toString().toFloatOrNull()

        if (regiao.isEmpty()) {
            textPercentualFrete.text = "Preencha a região!"
            textPercentualFrete.setTextColor(Color.YELLOW)
            textValorFrete.text = ""
            textValorTotalFrete.text = ""
            return
        }

        if (valorMercadoria == null) {
            textPercentualFrete.text = "Digite um valor válido!"
            textPercentualFrete.setTextColor(Color.YELLOW)
            textValorFrete.text = ""
            textValorTotalFrete.text = ""
            return
        }

        val percentual: Float = when (regiao) {
            "SUL"                          -> 0.05f
            "SUDESTE"                      -> 0.07f
            "CENTRO-OESTE", "CENTRO OESTE" -> 0.08f
            "NORDESTE"                     -> 0.10f
            "NORTE"                        -> 0.12f
            else                           -> -1f
        }

        if (percentual == -1f) {
            textPercentualFrete.text = "Região inválida!"
            textPercentualFrete.setTextColor(Color.RED)
            textValorFrete.text = "Verifique o nome digitado"
            textValorTotalFrete.text = ""
            return
        }

        val valorFrete = valorMercadoria * percentual
        val valorTotal = valorMercadoria + valorFrete

        textPercentualFrete.text = "${(percentual * 100).toInt()}%"
        textValorFrete.text      = "R$ ${"%.2f".format(valorFrete).replace(".", ",")}"
        textValorTotalFrete.text = "R$ ${"%.2f".format(valorTotal).replace(".", ",")}"

        if (percentual <= 0.07f) {
            textPercentualFrete.setTextColor(Color.GREEN)
            textValorFrete.setTextColor(Color.GREEN)
            textValorTotalFrete.setTextColor(Color.GREEN)
        } else {
            textPercentualFrete.setTextColor(Color.RED)
            textValorFrete.setTextColor(Color.RED)
            textValorTotalFrete.setTextColor(Color.RED)
        }
    }
}