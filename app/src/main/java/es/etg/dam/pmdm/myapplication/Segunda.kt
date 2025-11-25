package es.etg.dam.pmdm.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.etg.dam.pmdm.myapplication.databinding.ActivitySegundaBinding

class Segunda : AppCompatActivity() {

    private lateinit var binding: ActivitySegundaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySegundaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra(MainActivity.KEY_NOMBRE) ?: ""
        val telefono = intent.getStringExtra(MainActivity.KEY_TELEFONO) ?: ""

        binding.etNombre.setText(nombre)
        binding.etTelefono.setText(telefono)

        binding.btnNavegar.setOnClickListener {
            finish()
            Toast.makeText(this, "Volviendo a MainActivity", Toast.LENGTH_SHORT).show()
        }
    }
}

