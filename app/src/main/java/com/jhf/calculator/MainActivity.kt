package com.jhf.calculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var views: TextView
    lateinit var btnsubmit: Button
    lateinit var btn0: Button
    lateinit var btn1: Button
    lateinit var btn2: Button
    lateinit var btn3: Button
    lateinit var btn4: Button
    lateinit var btn5: Button
    lateinit var btn6: Button
    lateinit var btn7: Button
    lateinit var btn8: Button
    lateinit var btn9: Button
    lateinit var btnsub: Button
    lateinit var btnmul: Button
    lateinit var btndiv: Button
    lateinit var btnsum: Button
    lateinit var btndt: Button
    lateinit var btnclear: Button

    var isOperatorPressed = false
    var number1=""
    var number2=""
    var operator=""
    var isReesultshow=false


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnsubmit=findViewById(R.id.btnequal)
        btn0=findViewById(R.id.btn0)
        btn1=findViewById(R.id.btn1)
        btn2=findViewById(R.id.btn2)
        btn3=findViewById(R.id.btn3)
        btn4=findViewById(R.id.btn4)
        btn5=findViewById(R.id.btn5)
        btn6=findViewById(R.id.btn6)
        btn7=findViewById(R.id.btn7)
        btn8=findViewById(R.id.btn8)
        btn9=findViewById(R.id.btn9)
        btnsub=findViewById(R.id.btnsub)
        btnmul=findViewById(R.id.btnmul)
        btndiv=findViewById(R.id.btndiv)
        btnsum=findViewById(R.id.btnsum)
        btndt=findViewById(R.id.btndt)
        views=findViewById(R.id.shw)
        btnclear=findViewById(R.id.clear)


        btn0.setOnClickListener {
            numberClicked("0")
        }
        btn1.setOnClickListener {
            numberClicked("1")
        }
        btn2.setOnClickListener {
            numberClicked("2")
        }
        btn3.setOnClickListener {
            numberClicked("3")
        }
        btn4.setOnClickListener {
            numberClicked("4")
        }
        btn5.setOnClickListener {
            numberClicked("5")
        }
        btn6.setOnClickListener {
            numberClicked("6")
        }
        btn7.setOnClickListener {
            numberClicked("7")
        }
        btn8.setOnClickListener {
            numberClicked("8")
        }
        btn9.setOnClickListener {
            numberClicked("9")
        }
        btndt.setOnClickListener {
            numberClicked(".")
        }

        btnsum.setOnClickListener {
            operatorClicked("+")
        }
        btnsub.setOnClickListener {
            operatorClicked("-")
        }
        btnmul.setOnClickListener {
            operatorClicked("*")
        }
        btndiv.setOnClickListener {
            operatorClicked("/")
        }


        btnclear.setOnClickListener {
            clear()
        }
        btnsubmit.setOnClickListener {
            if (number1.isNotEmpty() && number2.isNotEmpty() && operator.isNotEmpty()) {
                val result = calculate(number1, number2, operator)
                views.setText(result)
                number1 = result
                number2 = ""
                operator = ""
                isOperatorPressed = false
                isReesultshow=true
            }
        }

    }

    private fun numberClicked(value: String) {
        if (isReesultshow){
            clear()
        }
        if (!isOperatorPressed){
            isReesultshow=false
            number1+=value
            views.setText(number1)
        }else{
            number2+=value
            views.setText(number1 + operator + number2)
        }
    }
    private fun operatorClicked(op: String) {
        if (number1.isNotEmpty()) {
            operator=op
            isOperatorPressed=true
            views.setText(number1 + operator)
        }
    }
    private fun calculate(n1:String,n2:String,op:String):String {
        val num1=n1.toDouble()
        val num2=n2.toDouble()
        var result=0.0

        if (op=="+") {
            result=num1+num2
        } else if (op=="-") {
            result=num1-num2
        } else if (op=="*") {
            result=num1*num2
        } else if (op == "/") {
            result=if(num2!=0.0){
                num1/num2
            } else {
                0.0
            }
        }
        return result.toString()
    }
    fun clear(){
        number1=""
        number2=""
        isOperatorPressed = false
        views.setText("")
    }

}