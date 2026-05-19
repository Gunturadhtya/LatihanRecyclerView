package com.mobil.latihanrecyclerview

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.mobil.latihanrecyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }

        val numberWords = arrayOf(
            "Pertama", "Kedua", "Ketiga", "Keempat", "Kelima"
        )

        val examList = List(5) { i ->
            ItemData(
                title = "Item ${numberWords[i]}",
                description = "Deskripsi Item ${numberWords[i]}"
            )
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = ItemAdapter(
            examList = examList,
            onItemClicked = { item ->
                Toast.makeText(this, "Item telah ditekan untuk ${item.title}", Toast.LENGTH_SHORT).show()
            },
            onSwitchToggled = { item, isChecked ->
                Toast.makeText(this, "Switch ${if (isChecked) "Hidup" else "Mati"} pada ${item.title}", Toast.LENGTH_SHORT).show()
            },
            onButtonClicked = { item ->
                Toast.makeText(this, "Tombol telah ditekan untuk ${item.title}", Toast.LENGTH_SHORT).show()
            }
        )
        binding.recyclerView.adapter = adapter
    }
}