package com.example.quizapp.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.R
import com.example.quizapp.model.Question
import com.example.quizapp.utils.Constants

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var flagImage: ImageView

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView

    private lateinit var checkButton: Button

    private var currentPosition: Int = 1
    private lateinit var questionList: MutableList<Question>

    private var selectedOptionPosition: Int = 0
    private var isAnswered: Boolean = false

    private var mUserName: String? = null
    private var mCorrectAnswers: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        progressBar = findViewById(R.id.progressBar)
        textViewProgress = findViewById(R.id.tv_progress)
        textViewQuestion = findViewById(R.id.question_text_view)
        flagImage = findViewById(R.id.image_flag)

        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_three)
        textViewOptionFour = findViewById(R.id.text_view_option_four)
        checkButton = findViewById(R.id.button_check)

        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        checkButton.setOnClickListener(this)

        mUserName = intent.getStringExtra(Constants.USER_NAME)

        questionList = Constants.getQuestions()
        progressBar.max = questionList.size

        setQuestion()
    }

    private fun setQuestion() {
        val question = questionList[currentPosition - 1]

        resetOptions()

        progressBar.progress = currentPosition
        textViewProgress.text = "$currentPosition/${progressBar.max}"

        textViewQuestion.text = question.question
        flagImage.setImageResource(question.Image)

        textViewOptionOne.text = question.optionOne
        textViewOptionTwo.text = question.optionTwo
        textViewOptionThree.text = question.optionThree
        textViewOptionFour.text = question.optionFour

        if (currentPosition == questionList.size) {
            checkButton.text = "FINISH"
        } else {
            checkButton.text = "CHECK"
        }
        
        isAnswered = false
        selectedOptionPosition = 0
    }

    private fun resetOptions() {
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for (option in options) {
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(this, R.drawable.default_option_border_bg)
            option.isClickable = true
        }
    }

    private fun selectedOptionView(tv: TextView, selectedOptionNum: Int) {
        if (!isAnswered) {
            resetOptions()
            selectedOptionPosition = selectedOptionNum

            tv.setTextColor(Color.parseColor("#363A43"))
            tv.setTypeface(tv.typeface, Typeface.BOLD)
            tv.background = ContextCompat.getDrawable(this, R.drawable.selected_option_border_bg)
        }
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.text_view_option_one -> {
                selectedOptionView(textViewOptionOne, 1)
            }

            R.id.text_view_option_two -> {
                selectedOptionView(textViewOptionTwo, 2)
            }

            R.id.text_view_option_three -> {
                selectedOptionView(textViewOptionThree, 3)
            }

            R.id.text_view_option_four -> {
                selectedOptionView(textViewOptionFour, 4)
            }

            R.id.button_check -> {
                if (isAnswered) {
                    currentPosition++

                    when {
                        currentPosition <= questionList.size -> {
                            setQuestion()
                        }
                        else -> {
                            val intent = Intent(this, ResultActivity::class.java)
                            intent.putExtra(Constants.USER_NAME, mUserName)
                            intent.putExtra(Constants.CORRECT_ANSWERS, mCorrectAnswers)
                            intent.putExtra(Constants.TOTAL_QUESTIONS, questionList.size)
                            startActivity(intent)
                            finish()
                        }
                    }
                } else {
                    if (selectedOptionPosition == 0) {
                        Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
                    } else {
                        val question = questionList[currentPosition - 1]
                        if (question.correctAnswer != selectedOptionPosition) {
                            answerView(selectedOptionPosition, R.drawable.wrong_option_border_bg)
                        } else {
                            mCorrectAnswers++
                        }
                        answerView(question.correctAnswer, R.drawable.correct_option_border_bg)

                        if (currentPosition == questionList.size) {
                            checkButton.text = "FINISH"
                        } else {
                            checkButton.text = "GO TO NEXT QUESTION"
                        }
                        isAnswered = true
                        
                        // Disable clicking options after answering
                        textViewOptionOne.isClickable = false
                        textViewOptionTwo.isClickable = false
                        textViewOptionThree.isClickable = false
                        textViewOptionFour.isClickable = false
                    }
                }
            }
        }
    }

    private fun answerView(answer: Int, drawableView: Int) {
        when (answer) {
            1 -> {
                textViewOptionOne.background = ContextCompat.getDrawable(this, drawableView)
            }
            2 -> {
                textViewOptionTwo.background = ContextCompat.getDrawable(this, drawableView)
            }
            3 -> {
                textViewOptionThree.background = ContextCompat.getDrawable(this, drawableView)
            }
            4 -> {
                textViewOptionFour.background = ContextCompat.getDrawable(this, drawableView)
            }
        }
    }
}
