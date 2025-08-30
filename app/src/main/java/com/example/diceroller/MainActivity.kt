package com.example.diceroller

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import kotlin.random.Random



class MainActivity : ComponentActivity() {

    lateinit var diceImage: ImageView   // Use lateinit to extract the image view variable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // connect the layouts with activity
        val rollButton: Button = findViewById(R.id.roll_button) // Initialize the button variable

        rollButton.setOnClickListener {    // Set the OnClickListener for the button
            rollDice()
        }
        diceImage = findViewById(R.id.dice_image)   // Initialize the image view variable
    }

    private fun rollDice() {

        val randomInt = Random.nextInt(1, 7)  // Generate random number between 1 and 6
        val drawableResource = when (randomInt) {  // Select the drawable resource based on the value of randomInt
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
        diceImage.setImageResource(drawableResource)  // Assign the drawableResource  to diceImage




    }
}




