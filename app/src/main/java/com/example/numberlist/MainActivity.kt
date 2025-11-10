package com.example.numberlist

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNumber: EditText
    private lateinit var lvNumbers: ListView
    private lateinit var tvEmpty: TextView

    private lateinit var rbEven: RadioButton
    private lateinit var rbOdd: RadioButton
    private lateinit var rbPrime: RadioButton
    private lateinit var rbSquare: RadioButton
    private lateinit var rbPerfect: RadioButton
    private lateinit var rbFibonacci: RadioButton

    private var numberList = mutableListOf<Int>()
    private lateinit var adapter: ArrayAdapter<Int>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListView()
        setupRadioButtons()
        setupEditText()
    }

    private fun initViews() {
        etNumber = findViewById(R.id.etNumber)
        lvNumbers = findViewById(R.id.lvNumbers)
        tvEmpty = findViewById(R.id.tvEmpty)

        rbEven = findViewById(R.id.rbEven)
        rbOdd = findViewById(R.id.rbOdd)
        rbPrime = findViewById(R.id.rbPrime)
        rbSquare = findViewById(R.id.rbSquare)
        rbPerfect = findViewById(R.id.rbPerfect)
        rbFibonacci = findViewById(R.id.rbFibonacci)
    }

    private fun setupListView() {
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, numberList)
        lvNumbers.adapter = adapter
        lvNumbers.emptyView = tvEmpty
    }

    private fun setupEditText() {
        etNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateNumberList()
            }
        })
    }

    private fun setupRadioButtons() {
        val allRadios = listOf(rbEven, rbOdd, rbPrime, rbSquare, rbPerfect, rbFibonacci)

        for (rb in allRadios) {
            rb.setOnClickListener {
                allRadios.forEach { it.isChecked = false }
                rb.isChecked = true
                try {
                    val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(etNumber.windowToken, 0)
                } catch (_: Exception) { }

                updateNumberList()
            }
        }

        rbEven.isChecked = true
    }

    private fun updateNumberList() {
        val inputText = etNumber.text.toString().trim()
        if (inputText.isEmpty()) {
            numberList.clear()
            adapter.notifyDataSetChanged()
            return
        }

        val maxNumber = inputText.toIntOrNull() ?: return
        if (maxNumber <= 0) {
            numberList.clear()
            adapter.notifyDataSetChanged()
            return
        }

        numberList.clear()

        when {
            rbEven.isChecked -> numberList.addAll(getEvenNumbers(maxNumber))
            rbOdd.isChecked -> numberList.addAll(getOddNumbers(maxNumber))
            rbPrime.isChecked -> numberList.addAll(getPrimeNumbers(maxNumber))
            rbSquare.isChecked -> numberList.addAll(getSquareNumbers(maxNumber))
            rbPerfect.isChecked -> numberList.addAll(getPerfectNumbers(maxNumber))
            rbFibonacci.isChecked -> numberList.addAll(getFibonacciNumbers(maxNumber))
        }

        adapter.notifyDataSetChanged()
    }

    private fun getEvenNumbers(max: Int): List<Int> {
        return (2..max).filter { it % 2 == 0 }
    }

    private fun getOddNumbers(max: Int): List<Int> {
        return (1..max).filter { it % 2 != 0 }
    }

    private fun getPrimeNumbers(max: Int): List<Int> {
        if (max < 2) return emptyList()
        val list = mutableListOf<Int>()
        for (n in 2..max) if (isPrime(n)) list.add(n)
        return list
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        if (n == 2) return true
        if (n % 2 == 0) return false
        for (i in 3..Math.sqrt(n.toDouble()).toInt() step 2)
            if (n % i == 0) return false
        return true
    }

    private fun getSquareNumbers(max: Int): List<Int> {
        val list = mutableListOf<Int>()
        var i = 1
        while (i * i <= max) {
            list.add(i * i)
            i++
        }
        return list
    }

    private fun getPerfectNumbers(max: Int): List<Int> {
        val list = mutableListOf<Int>()
        for (n in 2..max) if (isPerfect(n)) list.add(n)
        return list
    }

    private fun isPerfect(n: Int): Boolean {
        if (n < 2) return false
        var sum = 1
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) {
                sum += i
                val other = n / i
                if (other != i) sum += other
            }
        }
        return sum == n
    }

    private fun getFibonacciNumbers(max: Int): List<Int> {
        val list = mutableListOf<Int>()
        var a = 1
        var b = 1
        while (a <= max) {
            list.add(a)
            val temp = a + b
            a = b
            b = temp
        }
        return list
    }
}
