package com.example.generatorenumeri

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // Lista per salvare gli ultimi 5 numeri generati
    private val lastFiveNumbers = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- NUOVA MODIFICA: Cambia lo sfondo a verde ---
        // Ottieni la vista radice del layout e imposta il colore di sfondo
        findViewById<View>(android.R.id.content).setBackgroundColor(Color.parseColor("#A5D6A7")) // Un verde chiaro

        // 1. Ottieni i riferimenti ai componenti del layout
        val numberTextView: TextView = findViewById(R.id.number_text_view)
        val generateButton: Button = findViewById(R.id.generate_button)
        // --- NUOVA MODIFICA: Ottieni il riferimento per la cronologia ---
        val historyTextView: TextView = findViewById(R.id.history_text_view)


        // 2. Imposta un listener di click per il pulsante
        generateButton.setOnClickListener {
            // Passiamo anche il TextView della cronologia alla funzione
            generateRandomNumber(numberTextView, historyTextView)
        }
    }

    /**
     * Genera un numero casuale, aggiorna il TextView principale,
     * salva il numero e aggiorna la cronologia.
     */
    private fun generateRandomNumber(textView: TextView, historyView: TextView) {
        val min = 1
        val max = 91 // Esclusivo, quindi genera numeri da 1 a 100

        val randomNumber = Random.nextInt(min, max)
        textView.text = randomNumber.toString()

        // --- NUOVA MODIFICA: Salva il numero e aggiorna la cronologia ---
        // Aggiungi il nuovo numero all'inizio della lista
        lastFiveNumbers.add(0, randomNumber)

        // Se la lista ha più di 5 numeri, rimuovi l'ultimo (il più vecchio)
        if (lastFiveNumbers.size > 5) {
            lastFiveNumbers.removeAt(5)
        }

        // Aggiorna il TextView della cronologia
        // Il metodo .joinToString() crea una stringa separando gli elementi con una virgola
        historyView.text = "Ultimi numeri: ${lastFiveNumbers.joinToString(", ")}"
    }
}
