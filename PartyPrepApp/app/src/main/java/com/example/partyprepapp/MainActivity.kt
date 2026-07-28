package com.example.partyprepapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    //Creating Parallel Arrays
    val itemNames = ArrayList<String>()
    val categories = ArrayList<String>()
    val quantities = ArrayList<Int>()
    val comments = ArrayList<String>()


    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComment = findViewById<EditText>(R.id.edtComments)


        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val  btnView = findViewById<Button>(R.id.btnView)

        //Sample data
        itemNames.add("paper cups")
        categories.add("Supplies")
        quantities.add(50)
        comments.add("Red Ones")

        itemNames.add("Soda Bottles")
        categories.add("Beverages")
        quantities.add(10)
        comments.add("Cola and Orange")

        itemNames.add("Potato Chips")
        categories.add("Snacks")
        quantities.add(5)
        comments.add("Large bags")

        calculateTotal(txtTotal)

        btnAdd.setOnClickListener {

            if (edtItem.text.isEmpty() ||
                edtCategory.text.isEmpty() ||
                edtQuantity.text.isEmpty() ||
                edtComment.text.isEmpty()) {
                Toast.makeText(this,"Please fill in the details.",
                    Toast.LENGTH_SHORT).show()
            }else{

                itemNames.add(edtItem.text.toString())
                categories.add(edtCategory.text.toString())
                quantities.add(edtQuantity.text.toString().toInt())
                comments.add(edtComment.text.toString())

                calculateTotal(txtTotal)

                Toast.makeText(this,"Item Added!.",
                    Toast.LENGTH_SHORT).show()

                edtItem.text.clear()
                edtCategory.text.clear()
                edtQuantity.text.clear()
                edtComment.text.clear()
            }
        }

        btnView.setOnClickListener {

            val intent = Intent(this, DetailedActivity::class.java)

            intent.putStringArrayListExtra("names", itemNames)
            intent.putStringArrayListExtra("categories", categories)
            intent.putIntegerArrayListExtra("quantities", quantities)
            intent.putStringArrayListExtra("comments", comments)

            startActivity(intent)
        }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    private fun calculateTotal(textView: TextView){
        var total =0

        for (i in quantities){

            total += i

        }
        textView.text = "Total Items: $total"
    }

}