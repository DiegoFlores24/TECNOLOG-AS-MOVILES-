package com.example.seguimiento2
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.seguimiento2.databinding.ActivityMainBinding
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import android.view.View

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val TAG = "Ciclo de Vida"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d(TAG, "En el evento onCreate()")
        val progressBar = binding.progressBarMain

        binding.btnMostrar.setOnClickListener {

            progressBar.visibility = View.VISIBLE

            Handler(Looper.getMainLooper()).postDelayed({

                progressBar.visibility = View.GONE

                Toast.makeText(this, "Carga completa", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, SegundaActividad::class.java))

            }, 3000)
        }

        binding.btnConversion.setOnClickListener {

            progressBar.visibility = View.VISIBLE

            Handler(Looper.getMainLooper()).postDelayed({

                progressBar.visibility = View.GONE

                Toast.makeText(this, "Carga completa", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, ConversionActivity::class.java))

            }, 3000)
        }

        binding.btnDrawer.setOnClickListener {

            progressBar.visibility = View.VISIBLE

            Handler(Looper.getMainLooper()).postDelayed({

                progressBar.visibility = View.GONE

                Toast.makeText(this, "Carga completa", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, DrawerActivity::class.java))

            }, 3000)
        }
    }

    override fun onStart()   { super.onStart();   Log.d(TAG, "En el evento onStart()") }
    override fun onRestart(){ super.onRestart(); Log.d(TAG, "En el evento onRestart()") }
    override fun onResume() { super.onResume();  Log.d(TAG, "En el evento onResume()") }
    override fun onPause()  { super.onPause();   Log.d(TAG, "En el evento onPause()") }
    override fun onStop()   { super.onStop();    Log.d(TAG, "En el evento onStop()") }
    override fun onDestroy(){ super.onDestroy(); Log.d(TAG, "En el evento onDestroy()") }
}