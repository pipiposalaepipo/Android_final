package com.example.finalproject

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.finalproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // เปลี่ยนชื่อฟังก์ชันให้ตรงกับสิ่งที่เราทำ
        setupDogClickListener()
    }

    private fun setupDogClickListener() {
        // 1. เปลี่ยนจาก btnSubmit เป็น ivDog
        binding.ivDog.setOnClickListener {
            // 2. ดึงข้อความจาก EditText สองช่อง
            // (ต้องมั่นใจว่า layout ของคุณมี ID: et_search_top และ et_search_bottom)
            val input1 = binding.etSearchTop.text.toString()
            val input2 = binding.etSearchBottom.text.toString()

            // 3. ตรวจสอบว่ากรอกครบทั้งสองช่อง
            if (input1.isNotEmpty() && input2.isNotEmpty()) {
                // 4. ถ้าครบ ให้เปิดหน้า 2 พร้อมส่งค่าไป 2 ค่า
                openSecondActivity(input1, input2)
            } else {
                // 5. ถ้าไม่ครบ ให้แจ้งเตือน
                Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบทั้ง 2 ช่อง", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 6. แก้ไขฟังก์ชันให้รับ 2 ค่า (String)
    private fun openSecondActivity(data1: String, data2: String) {
        val intent = Intent(this, SecondActivity::class.java)

        // 7. "แนบ" ข้อมูลไป 2 ชิ้น
        // เราต้องไปสร้าง EXTRA_INPUT_1 และ EXTRA_INPUT_2 ใน SecondActivity
        intent.putExtra(SecondActivity.EXTRA_INPUT_1, data1)
        intent.putExtra(SecondActivity.EXTRA_INPUT_2, data2)

        startActivity(intent)
    }
}