package com.trotdevs.bmicalc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.trotdevs.bmicalc.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            weightPicker.minValue = 30
            weightPicker.maxValue = 150

            heightPicker.minValue = 100
            heightPicker.maxValue = 250

            weightPicker.setOnValueChangedListener { _, _, _ -> calculateBMI() }
            heightPicker.setOnValueChangedListener { _, _, _ -> calculateBMI() }
        }

        // Run once to show an initial result
        calculateBMI()
    }

    private fun calculateBMI() {
        val heightCm = binding.heightPicker.value
        val heightM = heightCm / 100.0
        val weightKg = binding.weightPicker.value.toDouble()
        val bmi = weightKg / (heightM * heightM)

        binding.resultsTV.text =
            String.format(Locale.getDefault(), "Your BMI is: %.2f", bmi)
        binding.healthyTV.text = "Considered ${healthyMessage(bmi)}"
    }

    private fun healthyMessage(bmi: Double): String = when {
        bmi < 18.5 -> "Underweight"
        bmi < 25.0 -> "Healthy"
        bmi < 30.0 -> "Overweight"
        else -> "Obese"
    }
}
