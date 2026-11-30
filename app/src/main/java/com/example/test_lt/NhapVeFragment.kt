package com.example.test_lt
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import android.widget.EditText

class NhapVeFragment:Fragment(R.layout.fragment_nhap_ve) {
    private var soThuTu_2326=0
    override fun onCreate(savedInstance: Bundle?){
        super.onCreate(savedInstance)
        soThuTu_2326=savedInstanceState?.getIn("stt")?:0
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<Button>(R.id.btnXemVe)
            .setOnClickListener { xemVe_2326() }
    }
    fun xemVe_2326(){
 val ten=requireView()
     .findViewById<EditText>(R.id.edtHoTen)
     .text.toString().chuanHoaTen_2326()
        val sl=requireView()
            .findViewById<EditText>(R.id.edtSoLuong)
            .text.toString().trim().toIntOrNull()?:return
        soThuTu_2326++
        val ve = PhieuVe(
            QuyTacPhieu_2326.taoMaPhieu_2326(soThuTu_2326),ten,sl
        )
        parentFragmentManager.setFragmentResult(
            "ve_tao", Bundle().apply {
                putString("maVe",ve.maVe_2326)
                putString("hoTen",ve.hoTen_2326)
                putString("soLuong",ve.soLuong_2326)
            }
        )
    }

