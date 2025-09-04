package com.example.lab_

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Deklare variable pou view yo
        val tvQuestion: TextView = findViewById(R.id.tvQuestion)
        val rgOptions: RadioGroup = findViewById(R.id.rgOptions)
        val rb1: RadioButton = findViewById(R.id.rb1)
        val rb2: RadioButton = findViewById(R.id.rb2)
        val rb3: RadioButton = findViewById(R.id.rb3)
        val rb4: RadioButton = findViewById(R.id.rb4)
        val btnValidate: Button = findViewById(R.id.btnValidate)
        val tvFeedback: TextView = findViewById(R.id.tvFeedback)

        // Lis kesyon yo
        val questions = listOf(
            Question("Ki moun ki te fondateur nasyon ayisyen an ?",
                listOf("Toussaint Louverture", "Jean-Jacques Dessalines", "Henri Christophe", "Alexandre Pétion"), 1),
            Question("An ki ane Ayiti te pwoklame endepandans li ?",
                listOf("1791", "1802", "1804", "1825"), 2),
            Question("Ki te kapital Ayiti lè endepandans te pwoklame an 1804 ?",
                listOf("Port-au-Prince", "Cap-Haïtien", "Jacmel", "Gonaïves"), 1),
            Question("Ki anperè ki te fè konstwi Sitadèl Lafèriyè ?",
                listOf("Jean-Jacques Dessalines", "Henri Christophe", "Faustin Soulouque", "Alexandre Pétion"), 1),
            Question("Ki moun ki te dirije premye revolte esklav yo nan 1791 ?",
                listOf("Boukman Dutty", "Toussaint Louverture", "Jean-Jacques Dessalines", "Capois-La-Mort"), 0),
            Question("Ki peyi ki te premye rekonèt endepandans Ayiti ?",
                listOf("Etazini", "Lafrans", "Wayòm Ini", "Espay"), 2),
            Question("Kilès ki te premye prezidan Ayiti ?",
                listOf("Alexandre Pétion", "Toussaint Louverture", "Henri Christophe", "Faustin Soulouque"), 0),
            Question("Kilès yo te rele 'Capois-La-Mort' pou kouraj li nan batay Vètyè ?",
                listOf("Henri Christophe", "Charles Belair", "Capois-La-Mort", "André Rigaud"), 2),
            Question("Ki dat batay Vètyè yo te fèt ?",
                listOf("18 novanm 1803", "1 janvye 1804", "22 out 1791", "12 oktòb 1802"), 0),
            Question("Kilès ki te negosye avèk Lafrans sou endanmnite 1825 la ?",
                listOf("Jean-Pierre Boyer", "Henri Christophe", "Faustin Soulouque", "Florvil Hyppolite"), 0)
        )

        var currentIndex = 0

        // Fonksyon pou montre kesyon
        fun displayQuestion(index: Int) {
            val q = questions.getOrNull(index)
            if (q == null) {
                tvQuestion.text = "Quiz fini! Bravo 🎉"
                rgOptions.visibility = View.GONE
                btnValidate.visibility = View.GONE
                tvFeedback.text = ""
                return
            }

            tvQuestion.text = q.text
            val radios = listOf(rb1, rb2, rb3, rb4)
            radios.forEachIndexed { i, rb ->
                rb.text = q.options[i]
                rb.isChecked = false
                rb.isEnabled = true
            }
            rgOptions.clearCheck()
            tvFeedback.text = ""
            btnValidate.isEnabled = false
        }

        // Premye kesyon
        displayQuestion(currentIndex)

        // Active bouton lè yo chwazi yon opsyon
        rgOptions.setOnCheckedChangeListener { _, _ ->
            btnValidate.isEnabled = true
        }

        // Lè yo klike sou bouton Valide
        btnValidate.setOnClickListener {
            val selectedId = rgOptions.checkedRadioButtonId
            val selectedIndex = when (selectedId) {
                R.id.rb1 -> 0
                R.id.rb2 -> 1
                R.id.rb3 -> 2
                R.id.rb4 -> 3
                else -> -1
            }

            val question = questions[currentIndex]

            if (selectedIndex == question.correctIndex) {
                tvFeedback.text = "Bravo! Repons lan kòrèk ✅"
                currentIndex++
                displayQuestion(currentIndex)
            } else {
                tvFeedback.text = "Mwen regrèt 😢 Repons lan pa bon."
            }
        }
    }
}
