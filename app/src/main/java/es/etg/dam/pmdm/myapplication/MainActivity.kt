package es.etg.dam.pmdm.myapplication

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.etg.dam.pmdm.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val KEY_NOMBRE = "nombre"
        const val KEY_TELEFONO = "telefono"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNavegar.setOnClickListener {
            enviarDatos()
        }
    }

    private fun enviarDatos() {
        val nombre = binding.etNombre.text.toString()
        val telefono = binding.etTelefono.text.toString()

        val intent = Intent(this, Segunda::class.java).apply {
            putExtra(KEY_NOMBRE, nombre)
            putExtra(KEY_TELEFONO, telefono)
        }

        startActivity(intent)
    }
}
