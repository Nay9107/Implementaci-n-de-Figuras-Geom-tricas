package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4a.Presentador.PresentadorFiguras
import com.example.triangulo4a.R

/**
 * MainActivity: Implementa la Vista dentro del patrón MVP.
 * Ahora soporta 3 figuras geométricas:
 *  - Triángulo
 *  - Rectángulo
 *  - Círculo
 */
class MainActivity : AppCompatActivity() {

    private lateinit var presentador: PresentadorFiguras
    private lateinit var tvResultado: TextView

    // EditTexts
    private lateinit var edtL1: EditText
    private lateinit var edtL2: EditText
    private lateinit var edtL3: EditText
    private lateinit var edtBase: EditText
    private lateinit var edtAltura: EditText
    private lateinit var edtRadio: EditText

    // Botones
    private lateinit var btnAreaTri: Button
    private lateinit var btnPerimetroTri: Button
    private lateinit var btnTipoTri: Button
    private lateinit var btnRectangulo: Button
    private lateinit var btnCirculo: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializamos Presentador
        presentador = PresentadorFiguras(object : PresentadorFiguras.VistaFiguras {
            override fun mostrarResultado(resultado: String) {
                tvResultado.text = resultado
            }

            override fun mostrarError(msg: String) {
                Toast.makeText(this@MainActivity, msg, Toast.LENGTH_SHORT).show()
            }
        })

        // Inicializamos vistas
        tvResultado = findViewById(R.id.tvResultado)

        edtL1 = findViewById(R.id.edtL1)
        edtL2 = findViewById(R.id.edtL2)
        edtL3 = findViewById(R.id.edtL3)

        edtBase = findViewById(R.id.edtBase)
        edtAltura = findViewById(R.id.edtAltura)

        edtRadio = findViewById(R.id.edtRadio)

        btnAreaTri = findViewById(R.id.btnAreaTri)
        btnPerimetroTri = findViewById(R.id.btnPerimetroTri)
        btnTipoTri = findViewById(R.id.btnTipoTri)
        btnRectangulo = findViewById(R.id.btnRectangulo)
        btnCirculo = findViewById(R.id.btnCirculo)

        // ------------------ EVENTOS ------------------

        // Triángulo
        btnAreaTri.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                presentador.calcularAreaTriangulo(l1, l2, l3)
            } else mostrarError("Ingresa valores válidos para el triángulo")
        }

        btnPerimetroTri.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                presentador.calcularPerimetroTriangulo(l1, l2, l3)
            } else mostrarError("Ingresa valores válidos para el triángulo")
        }

        btnTipoTri.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                presentador.calcularTipoTriangulo(l1, l2, l3)
            } else mostrarError("Ingresa valores válidos para el triángulo")
        }

        // Rectángulo
        btnRectangulo.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull()
            val altura = edtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null) {
                presentador.calcularAreaRectangulo(base, altura)
                presentador.calcularPerimetroRectangulo(base, altura)
            } else mostrarError("Ingresa base y altura válidas")
        }

        // Círculo
        btnCirculo.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) {
                presentador.calcularAreaCirculo(radio)
                presentador.calcularPerimetroCirculo(radio)
            } else mostrarError("Ingresa un radio válido")
        }
    }

    private fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}


override fun showPerimetro(perimetro: Float) {
        txvResultado.text="El perimetro es ${perimetro}"
    }

    override fun showTipo(tipo: String) {
        txvResultado.text="El tipo es ${tipo}"
    }

    override fun showError(msg: String) {
        txvResultado.text=msg
    }

}