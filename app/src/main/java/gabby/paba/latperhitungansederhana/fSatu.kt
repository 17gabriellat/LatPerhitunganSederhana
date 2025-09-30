package gabby.paba.latperhitungansederhana

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [fSatu.newInstance] factory method to
 * create an instance of this fragment.
 */
class fSatu : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_f_satu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val _layoutTombol = view.findViewById<LinearLayout>(R.id.layoutTombol)
        val _tvOperasi = view.findViewById<TextView>(R.id.tvOperasi)
        val _btnKali = view.findViewById<Button>(R.id.btnKali)
        val _btnBagi = view.findViewById<Button>(R.id.btnBagi)

        val angka1 = arguments?.getInt("angka1") ?: 0
        val angka2 = arguments?.getInt("angka2") ?: 0
        val opAwal = arguments?.getString("op")
        val hasilAwal = arguments?.getInt("hasil")
        val fromMain = arguments?.getBoolean("fromMain") ?: false

        // kalau dipanggil dari MainActivity (tombol +)
        if (opAwal != null && hasilAwal != null) {
            _layoutTombol.visibility = View.GONE
            _tvOperasi.visibility = View.VISIBLE
            _tvOperasi.text = "Operasi Matematika: $angka1 $opAwal $angka2"
            if(!fromMain){
                bukaFragmentDua(opAwal, angka1, angka2, hasilAwal)
            }

        }

        _btnKali.setOnClickListener {
            val angka1 = (activity?.findViewById<EditText>(R.id.etAngka1)?.text?.toString()?.toIntOrNull()) ?: 0
            val angka2 = (activity?.findViewById<EditText>(R.id.etAngka2)?.text?.toString()?.toIntOrNull()) ?: 0

            val hasil = angka1 * angka2
            _layoutTombol.visibility = View.GONE
            _tvOperasi.visibility = View.VISIBLE
            _tvOperasi.text = "Operasi Matematika: $angka1 * $angka2"
            bukaFragmentDua("*", angka1, angka2, hasil)
        }

        _btnBagi.setOnClickListener {
            val angka1 = (activity?.findViewById<EditText>(R.id.etAngka1)?.text?.toString()?.toIntOrNull()) ?: 0
            val angka2 = (activity?.findViewById<EditText>(R.id.etAngka2)?.text?.toString()?.toIntOrNull()) ?: 0

            val hasil = if (angka2 != 0) angka1 / angka2 else 0
            _layoutTombol.visibility = View.GONE
            _tvOperasi.visibility = View.VISIBLE
            _tvOperasi.text = "Operasi Matematika: $angka1 / $angka2"
            bukaFragmentDua("/", angka1, angka2, hasil)
        }
    }

    private fun bukaFragmentDua(op: String, angka1: Int, angka2: Int, hasil: Int) {
        val fragmentDua = fDua().apply {
            arguments = Bundle().apply {
                putInt("angka1", angka1)
                putInt("angka2", angka2)
                putString("op", op)
                putInt("hasil", hasil)
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragmentDua)
            .addToBackStack(null)
            .commit()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment fSatu.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            fSatu().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}