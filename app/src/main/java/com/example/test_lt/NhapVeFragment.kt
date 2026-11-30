package com.example.test_lt
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import android.widget.EditText

class NhapVeFragment:Fragment(R.layout.fragment_nhap_ve) {
    private var soThuTu_2326 = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        soThuTu_2326 = savedInstanceState?.getInt("stt") ?: 0
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<Button>(R.id.btnXemVe)
            .setOnClickListener { xemVe_2326() }
    }
    fun xemVe_2326(){
        val oTen=requireView().findViewById<EditText>(R.id.edtHoTen)
        val oSL=requireView().findViewById<EditText>(R.id.edtSoLuong)
        oTen.error=null
        oSL.error=null
        val ten =oTen.text.toString().chuanHoaTen_2326()
        val sl =oSL.text.toString().trim().toIntOrNull()
        if (ten.length!in 2..40){
            oTen.error="ten phai tu 2 den 40 ky tu"
            oTen.requestFocus()
            return
        }
        if (sl==null||sl !in 1..9){
            oSL.error="so luong phai la so nguyen tu 1 den 9"
            oSL.requestFocus()
            return
        }

        soThuTu_2326++
        val ve = PhieuVe(
            QuyTacPhieu_2326.taoMaPhieu_2326(soThuTu_2326),ten,sl
        )
        parentFragmentManager.setFragmentResult(
            "ve_tao", Bundle().apply {
                putString("maVe", ve.maVe_2326)
                putString("hoTen", ve.hoTen_2326)
                putInt("soLuong", ve.soLuong_2326)
            }
        )
    }
}




