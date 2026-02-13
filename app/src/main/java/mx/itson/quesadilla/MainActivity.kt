package mx.itson.quesadilla

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.Toast.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var numberOne : EditText
    lateinit var numberTwo : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        numberOne = findViewById(R.id.number_one)
        numberTwo = findViewById(R.id.number_two)
        
        findViewById<Button>(R.id.btn_addition).setOnClickListener(this)
        findViewById<Button>(R.id.btn_subtraction).setOnClickListener(this)
        findViewById<Button>(R.id.btn_multiplication).setOnClickListener(this)
        findViewById<Button>(R.id.btn_division).setOnClickListener(this)
    }

    override fun onClick(view: View) {
        val value1 = numberOne.text.toString().toFloatOrNull()
        val value2 = numberTwo.text.toString().toFloatOrNull()

        if (value1 == null || value2 == null) {
            makeText(this, getString(R.string.enter_numbers_msg), LENGTH_SHORT).show()
            return
        }

        var result = 0f
        var operation = ""

        when(view.id){
            R.id.btn_addition -> {
                result = value1 + value2
                operation = getString(R.string.addition_msg)
            }
            R.id.btn_subtraction -> {
                result = value1 - value2
                operation = getString(R.string.subtraction_msg)
            }
            R.id.btn_multiplication -> {
                result = value1 * value2
                operation = getString(R.string.multiplication_msg)
            }
            R.id.btn_division -> {
                if (value2 == 0f) {
                    makeText(this, "Cannot divide by zero", LENGTH_SHORT).show()
                    return
                }
                result = value1 / value2
                operation = getString(R.string.division_msg)
            }
        }
        
        makeText(this, "$operation: $result", LENGTH_LONG).show()
    }
}