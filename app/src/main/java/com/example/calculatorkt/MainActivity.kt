package com.example.calculatorkt

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import java.lang.ArithmeticException

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private var operand1: Double? = null
    private var pendingOperation: String? = null
    private var isNewNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)

        val button0: Button = findViewById(R.id.button0)
        val button1: Button = findViewById(R.id.button1)
        val button2: Button = findViewById(R.id.button2)
        val button3: Button = findViewById(R.id.button3)
        val button4: Button = findViewById(R.id.button4)
        val button5: Button = findViewById(R.id.button5)
        val button6: Button = findViewById(R.id.button6)
        val button7: Button = findViewById(R.id.button7)
        val button8: Button = findViewById(R.id.button8)
        val button9: Button = findViewById(R.id.button9)
        val buttonDot: Button = findViewById(R.id.buttonDot)

        val buttonAdd: Button = findViewById(R.id.buttonAdd)
        val buttonSubtract: Button = findViewById(R.id.buttonSubtract)
        val buttonMultiply: Button = findViewById(R.id.buttonMultiply)
        val buttonDivide: Button = findViewById(R.id.buttonDivide)
        val buttonEquals: Button = findViewById(R.id.buttonEquals)
        val buttonClear: Button = findViewById(R.id.buttonClear)

        val numberClickListener = View.OnClickListener { v ->
            val button = v as Button
            val buttonText = button.text.toString()
            val currentText = resultTextView.text.toString()

            if (isNewNumber) {
                resultTextView.text = buttonText
                isNewNumber = false
            } else {
                if (currentText == "0") {
                    resultTextView.text = buttonText
                } else {
                    resultTextView.append(buttonText)
                }
            }
        }

        button0.setOnClickListener(numberClickListener)
        button1.setOnClickListener(numberClickListener)
        button2.setOnClickListener(numberClickListener)
        button3.setOnClickListener(numberClickListener)
        button4.setOnClickListener(numberClickListener)
        button5.setOnClickListener(numberClickListener)
        button6.setOnClickListener(numberClickListener)
        button7.setOnClickListener(numberClickListener)
        button8.setOnClickListener(numberClickListener)
        button9.setOnClickListener(numberClickListener)

        buttonDot.setOnClickListener {
            val currentText = resultTextView.text.toString()
            if (isNewNumber) {
                resultTextView.text = "0."
                isNewNumber = false
            } else if (!currentText.contains(".")) {
                resultTextView.append(".")
            }
        }

        val operationClickListener = View.OnClickListener { v ->
            val button = v as Button
            val operation = button.text.toString()
            val currentValue = resultTextView.text.toString().toDoubleOrNull()

            if (currentValue != null) {
                performOperation(currentValue)
                pendingOperation = operation
                isNewNumber = true
            }
        }

        buttonAdd.setOnClickListener(operationClickListener)
        buttonSubtract.setOnClickListener(operationClickListener)
        buttonMultiply.setOnClickListener(operationClickListener)
        buttonDivide.setOnClickListener(operationClickListener)

        buttonEquals.setOnClickListener {
            val currentValue = resultTextView.text.toString().toDoubleOrNull()
            if (currentValue != null) {
                performOperation(currentValue)
                pendingOperation = null
                isNewNumber = true
            }
        }

        buttonClear.setOnClickListener {
            resetCalculator()
        }
    }

    private fun resetCalculator() {
        resultTextView.text = "0"
        operand1 = null
        pendingOperation = null
        isNewNumber = true
    }


    private fun performOperation(currentValue: Double) {
        if (operand1 == null) {
            operand1 = currentValue
        } else {
            val op1 = operand1 ?: 0.0

            if (pendingOperation == null) {
                operand1 = currentValue
                return
            }

            val result = try {
                when (pendingOperation) {
                    "+" -> op1 + currentValue
                    "-" -> op1 - currentValue
                    "*" -> op1 * currentValue
                    "/" -> {
                        if (currentValue == 0.0) {
                            throw ArithmeticException("Division by zero")
                        } else {
                            op1 / currentValue
                        }
                    }
                    else -> currentValue
                }
            } catch (e: ArithmeticException) {
                "Error"
            }

            if (result == "Error") {
                resultTextView.text = result as CharSequence?
                operand1 = null
            } else {
                val resultDouble = result as Double
                if (resultDouble % 1 == 0.0) {
                    resultTextView.text = resultDouble.toLong().toString()
                } else {
                    resultTextView.text = resultDouble.toString()
                }
                operand1 = resultDouble
            }
        }
    }
}