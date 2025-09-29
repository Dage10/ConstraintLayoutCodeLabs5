package com.daviddam.constraintlayoutcodelabs5

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.daviddam.constraintlayoutcodelabs5.databinding.ActivityMainBinding
import java.text.NumberFormat
import kotlin.math.cos

class MainActivity : AppCompatActivity() {
    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            calculateTip()
        }
    }

    private fun calculateTip(){
        val stringCostText = binding.editTextText.text.toString()
        val cost = stringCostText.toDouble()

        val selectedId = binding.tipOptions.checkedRadioButtonId;

        val tipPercentage = when (selectedId) {
            R.id.percent20 -> 0.20
            R.id.percent18 -> 0.18
            else -> 0.15
        }

        var tip = tipPercentage * cost

        val roundUp = binding.switch1.isChecked

        if (roundUp) {
            tip = kotlin.math.ceil(tip)
        }

        NumberFormat.getCurrencyInstance()

        val formattedTip = NumberFormat.getCurrencyInstance().format(tip)

        binding.tipresult.text = getString(R.string.tip_amount, formattedTip)

    }
}