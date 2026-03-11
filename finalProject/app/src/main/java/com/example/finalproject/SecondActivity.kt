package com.example.finalproject

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope //
import com.example.finalproject.databinding.ActivitySecondBinding
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding


    companion object {
        const val EXTRA_INPUT_1 = "EXTRA_INPUT_1"
        const val EXTRA_INPUT_2 = "EXTRA_INPUT_2"
    }

    // !! สำคัญมาก: ห้ามใส่ API Key ไว้ในโค้ดตรงๆ !!
    // ให้เก็บใน local.properties แล้วอ่านค่ามา (ดูวิธีด้านล่าง)
    // แต่เพื่อการทดสอบด่วนๆ (และอันตราย) คุณสามารถใส่ตรงนี้ก่อนได้
    private val API_KEY = "AIzaSyBjq4uDBzfJm3C1zoHVIL2VSUoW5DPwNRg"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. ดึงข้อมูลที่ส่งมาจาก MainActivity
        val receivedInput1 = intent.getStringExtra(EXTRA_INPUT_1) ?: "ข้อมูลหาย"
        val receivedInput2 = intent.getStringExtra(EXTRA_INPUT_2) ?: "ข้อมูลหาย"

        // 2. แสดงข้อความ "กำลังโหลด..."
        binding.tvOutput1.text = "กำลังประมวลผล..."
        binding.tvOutput2.visibility = View.GONE // ซ่อน textview ที่ 2 ไปก่อน

        // 3. เรียก AI
        callGeminiApi(receivedInput1, receivedInput2)
    }

    private fun callGeminiApi(input1: String, input2: String) {
        // 1. ตั้งค่า Model
        val generativeModel = GenerativeModel(
            modelName = "gemini-2.5-flash", // รุ่นที่เร็วและเก่ง
            apiKey = API_KEY
        )

        // 2. สร้าง "Prompt" (คำสั่ง) นี่คือส่วนที่ "คม" ครับ
        // เราสั่งให้ AI เอาสองคำนี้มายำรวมกัน
        val prompt = "ช่วยแต่งเรื่องสั้นๆ หรือสร้างไอเดียเจ๋งๆ 1 ย่อหน้า " +
                "โดยใช้คำหลักสองคำนี้: '$input1' และ '$input2'"

        // 3. สั่งให้ AI ทำงาน (ต้องทำใน Coroutine)
        lifecycleScope.launch {
            try {
                // 4. ส่งคำสั่งไป
                val response = generativeModel.generateContent(prompt)

                // 5. นำผลลัพธ์มาแสดงผล!
                binding.tvOutput1.text = response.text // เอาข้อความจาก AI มาโชว์
                // (ถ้า layout ของคุณยังมี tvOutput2 ก็ใช้แสดงอย่างอื่นได้)
                // binding.tvOutput2.text = "สร้างจาก: $input1 และ $input2"
                // binding.tvOutput2.visibility = View.VISIBLE

            } catch (e: Exception) {
                // 6. กรณี Error (เช่น เน็ตล่ม, API Key ผิด)
                binding.tvOutput1.text = "เกิดข้อผิดพลาด: ${e.message}"
                Toast.makeText(this@SecondActivity, "เรียก AI ไม่สำเร็จ", Toast.LENGTH_SHORT).show()
            }
        }
    }
}