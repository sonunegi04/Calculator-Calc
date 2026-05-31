package com.example.mycalc

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
class MainActivity : AppCompatActivity() {
    private lateinit var resultTextView: TextView
    private lateinit var previousCalculationTextView: TextView

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        previousCalculationTextView = findViewById(R.id.previousCalculationTextView)
        val button0:Button=findViewById(R.id.btn0)
        val button1:Button=findViewById(R.id.btn1)
        val button2:Button=findViewById(R.id.btn2)
        val button3:Button=findViewById(R.id.btn3)
        val button4:Button=findViewById(R.id.btn4)
        val button5:Button=findViewById(R.id.btn5)
        val button6:Button=findViewById(R.id.btn6)
        val button7:Button=findViewById(R.id.btn7)
        val button8:Button=findViewById(R.id.btn8)
        val button9:Button=findViewById(R.id.btn9)

        val add:Button=findViewById(R.id.btnPlus)
        val sub:Button=findViewById(R.id.btnSubtract)
        val mul:Button=findViewById(R.id.btnMultiply)
        val div:Button=findViewById(R.id.btnDivide)
        val percent:Button=findViewById(R.id.btnPercent)

        val equal:Button=findViewById(R.id.btnEqual)
        val clear:Button=findViewById(R.id.btnClear)
        val del:Button=findViewById(R.id.btnBackSpace)

        val dot:Button=findViewById(R.id.btnDecimal)

        button2.setOnClickListener{ appendNumber( "2" ) }
        button3.setOnClickListener{ appendNumber( "3" ) }
        button0.setOnClickListener{ appendNumber( "0" ) }
        button1.setOnClickListener{ appendNumber( "1" ) }
        button4.setOnClickListener{ appendNumber( "4" ) }
        button5.setOnClickListener{ appendNumber( "5" ) }
        button6.setOnClickListener{ appendNumber( "6" ) }
        button7.setOnClickListener{ appendNumber( "7" ) }
        button8.setOnClickListener{ appendNumber( "8" ) }
        button9.setOnClickListener{ appendNumber( "9" ) }
        dot.setOnClickListener{ appendNumber( "." ) }

        add.setOnClickListener{ setOperation( "+" ) }
        sub.setOnClickListener{ setOperation( "-" ) }
        mul.setOnClickListener{ setOperation( "*" ) }
        div.setOnClickListener{ setOperation( "/" ) }
        percent.setOnClickListener{ setOperation( "%" ) }
        equal.setOnClickListener{ calculateResult() }
        clear.setOnClickListener{ clearCalculator() }
        del.setOnClickListener{ deleteNumber() }
    }


    private fun deleteNumber() {

        val currentText = resultTextView.text.toString()

        if (currentText.isNotEmpty() && currentText != "0") {
            val newText = currentText.dropLast(1)

            resultTextView.text = newText.ifEmpty {
                "0"
            }
        }
    }

    private fun clearCalculator(){
        firstNumber = 0.0
        operation = ""
        isNewOperation = true

        resultTextView.text="0.0"
        previousCalculationTextView.text=""

    }


    private fun calculateResult() {
        try {
            val secondNumber = resultTextView.text.toString().toDouble()

            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> {
                    if (secondNumber == 0.0) {
                        resultTextView.text = "Cannot divide by 0"
                        return
                    }
                    firstNumber / secondNumber
                }
                "%" -> firstNumber % secondNumber
                else -> secondNumber
            }

            previousCalculationTextView.text =
                "$firstNumber $operation $secondNumber ="

            resultTextView.text = result.toString()

            // Save result for next operation
            firstNumber = result

            // Reset operator
            operation = ""

            isNewOperation = true

        } catch (e: Exception) {
            resultTextView.text = "Error"
        }
    }

    private fun setOperation(operator: String) {
        val currentNumber = resultTextView.text.toString().toDouble()

        if (operation.isNotEmpty() && !isNewOperation) {
            firstNumber = when (operation) {
                "+" -> firstNumber + currentNumber
                "-" -> firstNumber - currentNumber
                "*" -> firstNumber * currentNumber
                "/" -> firstNumber / currentNumber
                "%" -> firstNumber % currentNumber
                else -> currentNumber
            }

            resultTextView.text = firstNumber.toString()
        } else {
            firstNumber = currentNumber
        }

        operation = operator
        isNewOperation = true

        previousCalculationTextView.text = "$firstNumber $operation"
    }
    private fun appendNumber(number: String){
        if(isNewOperation){
            resultTextView.text=number
            isNewOperation=false

        }else{
            resultTextView.text="${resultTextView.text}$number"
        }

    }


}
