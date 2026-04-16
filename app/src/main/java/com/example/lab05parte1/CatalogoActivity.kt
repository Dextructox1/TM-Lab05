package com.example.lab05parte1
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CatalogoActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogo)

        prefs = getSharedPreferences(
            "productos_prefs",
            MODE_PRIVATE
        )

        guardarProductos()

        val productos = leerProductos()

        val recycler = findViewById<RecyclerView>(R.id.recyclerProductos)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = ProductoAdapter(productos)
    }

    private fun guardarProductos() {

        prefs.edit()
            .putString("p1", "Laptop,2,3500")
            .putString("p2", "Mouse,5,50")
            .putString("p3", "Teclado,3,120")
            .apply()
    }

    private fun leerProductos(): List<Producto> {

        val lista = mutableListOf<Producto>()

        for (i in 1..3) {

            val data = prefs.getString("p$i", null)

            data?.let {
                val partes = it.split(",")
                lista.add(
                    Producto(
                        partes[0],
                        partes[1].toInt(),
                        partes[2].toDouble()
                    )
                )
            }
        }
        return lista
    }
}