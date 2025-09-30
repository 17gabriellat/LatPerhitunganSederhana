package gabby.paba.latperhitungansederhana

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val _etAngka1 = findViewById<EditText>(R.id.etAngka1)
        val _etAngka2 = findViewById<EditText>(R.id.etAngka2)
        val _btnTambah = findViewById<Button>(R.id.btnTambah)

        if (savedInstanceState == null) {
            val angka1 = _etAngka1.text.toString().toIntOrNull() ?: 0
            val angka2 = _etAngka2.text.toString().toIntOrNull() ?: 0

            val frag = fSatu().apply {
                arguments = Bundle().apply {
                    putInt("angka1", angka1)
                    putInt("angka2", angka2)
                }
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, frag)
                .commit()
        }

        _btnTambah.setOnClickListener {
            val angka1 = _etAngka1.text.toString().toIntOrNull() ?: 0
            val angka2 = _etAngka2.text.toString().toIntOrNull() ?: 0
            val hasil = angka1 + angka2

            val fragmentSatu = fDua().apply {
                arguments = Bundle().apply {
                    putInt("angka1", angka1)
                    putInt("angka2", angka2)
                    putString("op", "+")
                    putInt("hasil", hasil)
                    putBoolean("fromMain", true)
                }
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragmentSatu)
                .addToBackStack(null)
                .commit()
        }
    }

//    private fun replaceFragment(fragment: Fragment){
//        supportFragmentManager.beginTransaction()
//            .replace(R.id.fragment_container, fragment)
//            .addToBackStack(null)
//            .commit()
//    }
}