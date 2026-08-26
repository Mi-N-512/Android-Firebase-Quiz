package com.world.quizgame

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.world.quizgame.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var firebaseRef: DatabaseReference
    var quizAnswerA = ""
    var questionNumber = 1
    var questionCount = 0
    var userAnswer= ""
    var userCorrect=0
    var userWorng=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        setContentView(binding.root)
        firebaseRef = FirebaseDatabase.getInstance().getReference().child("Questions")

        quizGame()
        binding.btnNext.setOnClickListener() {
            quizGame()
        }
        binding.btnFinish.setOnClickListener() {

        }
    }

    private fun quizGame() {
        var quizQuestion = binding.tvQuestion.text.toString()
        var quizAnswerA = binding.tvAnswerA.text.toString()
        var quizAnswerB = binding.tvAnswerB.text.toString()
        var quizAnswerC = binding.tvAnswerC.text.toString()
        var quizAnswerD = binding.tvAnswerD.text.toString()

        firebaseRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                quizQuestion = snapshot.child(questionNumber.toString())
                    .child("q").value.toString()
                quizAnswerA = snapshot.child(questionNumber.toString())
                    .child("a").value.toString()
                quizAnswerB = snapshot.child(questionNumber.toString())
                    .child("b").value.toString()
                quizAnswerC = snapshot.child(questionNumber.toString())
                    .child("c").value.toString()
                quizAnswerD = snapshot.child(questionNumber.toString())
                    .child("d").value.toString()
                binding.tvQuestion.setText(quizQuestion)
                binding.tvAnswerA.setText(quizAnswerA)
                binding.tvAnswerB.setText(quizAnswerB)
                binding.tvAnswerC.setText(quizAnswerC)
                binding.tvAnswerD.setText(quizAnswerD)
                questionCount = snapshot.childrenCount.toInt()
                if (questionNumber < questionCount) {
                    questionNumber++
                }else {
                    Toast.makeText(this@MainActivity, "You have completed all questions",
                        Toast.LENGTH_SHORT).show()
                }

            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@MainActivity, "No data available",
                    Toast.LENGTH_SHORT).show()
            }


        })
    }


}
