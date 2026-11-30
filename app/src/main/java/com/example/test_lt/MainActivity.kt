package com.example.test_lt

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
       supportFragmentManager.setFragmentResultListener(
           "ve_tao",this
       ){_,data -> val fragment = XacNhanVeFragment()
           fragment.arguments= Bundle(data)
           supportFragmentManager.beginTransaction()
               .replace(R.id.fragmentHost,fragment)
               .addToBackStack(null)
               .commit()
        }
        if(savedInstanceState==null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentHost, NhapVeFragment())
                .commit()
        }
        }
        }
    }
}