package com.example.test_lt
import android.os.Bundle
import  android.view.View
import  android.widget.*
import androidx.fragment.app.Fragment

class XacNhanVeFragment: Fragment(R.layout.fragment_xac_nhan_ve) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b= requireArguments()
        val ma = b.getString("maVe")
        val ten= b.getString("hoTen")
        val sl=b.getInt("soLuong")
         view.findViewById<TextView>(R.id.txtMaVe).text="Ma :$ma"
        view.findViewById<TextView>(R.id.txtHoTen).text="Ten :$ten"
        view.findViewById<TextView>(R.id.txtSoLuong).text="So luong :$sl"
        view.findViewById<TextView>(R.id.txtTienGoc).text="Tien goc :${sl*50000} d"
        view.findViewById<Button>(R.id.btnQuayLai).setOnClickListener { parentFragmentManager.popBackStack() }

    }
}