package com.example.quizapp.utils

import com.example.quizapp.R
import com.example.quizapp.model.Question

object Constants {

    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val CORRECT_ANSWERS: String = "correct_answers"

    fun getQuestions(): MutableList<Question> {

        val questions = mutableListOf<Question>()

        val quest1 = Question(
            1,
            "What country does the flag belong?",
            R.drawable.ic_flag_italy,
            "Italy",
            "India",
            "Iran",
            "Ireland",
            1
        )
        questions.add(quest1)

        val quest2 = Question(
            2,
            "What country does the flag belong?",
            R.drawable.ic_flag_argentina,
            "Australia",
            "Argentina",
            "Austria",
            "Armenia",
            2
        )
        questions.add(quest2)

        val quest3 = Question(
            3,
            "What country does the flag belong?",
            R.drawable.ic_flag_brazil,
            "Belarus",
            "Belize",
            "Brunei",
            "Brazil",
            4
        )
        questions.add(quest3)

        val quest4 = Question(
            4,
            "What country does the flag belong?",
            R.drawable.ic_flag_spain,
            "Spain",
            "Suriname",
            "Sweden",
            "Syria",
            1
        )
        questions.add(quest4)

        val quest5 = Question(
            5,
            "What country does the flag belong?",
            R.drawable.ic_flag_finland,
            "France",
            "Fiji",
            "Finland",
            "Gabon",
            3
        )
        questions.add(quest5)

        val quest6 = Question(
            6,
            "What country does the flag belong?",
            R.drawable.ic_flag_germany,
            "Georgia",
            "Germany",
            "Greece",
            "Ghana",
            2
        )
        questions.add(quest6)

        val quest7 = Question(
            7,
            "What country does the flag belong?",
            R.drawable.ic_flag_france,
            "France",
            "Finland",
            "Fiji",
            "Gabon",
            1
        )
        questions.add(quest7)

        val quest8 = Question(
            8,
            "What country does the flag belong?",
            R.drawable.ic_flag_india,
            "Ireland",
            "Iran",
            "Hungary",
            "India",
            4
        )
        questions.add(quest8)

        val quest9 = Question(
            9,
            "What country does the flag belong?",
            R.drawable.ic_flag_nigeria,
            "Niger",
            "Nigeria",
            "Norway",
            "New Zealand",
            2
        )
        questions.add(quest9)

        val quest10 = Question(
            10,
            "What country does the flag belong?",
            R.drawable.ic_flag_romania,
            "Russia",
            "Rwanda",
            "Romania",
            "Reunion",
            3
        )
        questions.add(quest10)

        return questions
    }
}