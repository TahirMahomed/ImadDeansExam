package com.example.bookreview

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.example.bookreviewapp.MainActivity
import com.example.bookreviewapp.R
import java.text.DecimalFormat

class DetailedViewActivity : AppCompatActivity() {

    // Parallel arrays to hold book data
    private lateinit var titles: ArrayList<String>
    private lateinit var authors: ArrayList<String>
    private lateinit var ratings: ArrayList<Int>
    private lateinit var comments: ArrayList<String>

    // UI Components
    private lateinit var bookListTextView: TextView
    private lateinit var averageRatingTextView: TextView

    // Buttons
    private lateinit var displayBooksButton: Button
    private lateinit var calculateAverageButton: Button
    private lateinit var returnButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed_view)

        // Initialize UI components
        initializeViews()

        // Get data from MainActivity
        receiveDataFromIntent()

        // Set up button listeners
        setupButtonListeners()
    }

    private fun initializeViews() {
        bookListTextView = findViewById(R.id.tvBookList)
        averageRatingTextView = findViewById(R.id.tvAverageRating)

        displayBooksButton = findViewById(R.id.btnDisplayBooks)
        calculateAverageButton = findViewById(R.id.btnCalculateAverage)
        returnButton = findViewById(R.id.btnReturn)
    }

    private fun receiveDataFromIntent() {
        try {
            // Get data passed from MainActivity
            titles = intent.getStringArrayListExtra("BOOK_TITLES") ?: ArrayList()
            authors = intent.getStringArrayListExtra("BOOK_AUTHORS") ?: ArrayList()
            ratings = intent.getIntegerArrayListExtra("BOOK_RATINGS") ?: ArrayList()
            comments = intent.getStringArrayListExtra("BOOK_COMMENTS") ?: ArrayList()

            // Validate data consistency
            if (titles.size != authors.size || titles.size != ratings.size) {
                throw IllegalStateException("Data arrays are inconsistent")
            }

        } catch (e: Exception) {
            showToast("Error loading book data: ${e.message}")
            // Initialize empty arrays to prevent crashes
            titles = ArrayList()
            authors = ArrayList()
            ratings = ArrayList()
            comments = ArrayList()
        }
    }

    private fun setupButtonListeners() {
        // ============================================================
        // BUTTON 1: "Display Books" - Show all books using a LOOP
        // ============================================================
        displayBooksButton.setOnClickListener {
            displayAllBooks()
        }

        // ============================================================
        // BUTTON 2: "Calculate Average" - Calculate average rating using a LOOP
        // ============================================================
        calculateAverageButton.setOnClickListener {
            calculateAverageRating()
        }

        // ============================================================
        // BUTTON 3: "Return" - Go back to Main Screen
        // ============================================================
        returnButton.setOnClickListener {
            returnToMainScreen()
        }
    }

    // ============================================================
    // Method to display all books using a LOOP
    // ============================================================
    private fun displayAllBooks() {
        try {
            // Check if there are books to display
            if (titles.isEmpty()) {
                bookListTextView.text = "No books available.\nPlease add books from the main screen."
                return
            }

            val stringBuilder = StringBuilder()
            stringBuilder.append("📚 BOOK REVIEW LIST\n")
            stringBuilder.append("=".repeat(50))
            stringBuilder.append("\n\n")

            // ============================================================
            // USING A LOOP to iterate through all books
            // This meets the "loops" requirement
            // ============================================================
            for (index in titles.indices) {
                val bookNumber = index + 1
                stringBuilder.append("BOOK #$bookNumber\n")
                stringBuilder.append("Title: ${titles[index]}\n")
                stringBuilder.append("Author: ${authors[index]}\n")
                stringBuilder.append("Rating: ${ratings[index]}/5\n")
                stringBuilder.append("Comment: ${comments[index]}\n")
                stringBuilder.append("-".repeat(30))
                stringBuilder.append("\n\n")
            }

            stringBuilder.append("Total Books: ${titles.size}")
            bookListTextView.text = stringBuilder.toString()

        } catch (e: Exception) {
            showToast("Error displaying books: ${e.message}")
        }
    }

    // ============================================================
    // Method to calculate average rating using a LOOP
    // ============================================================
    private fun calculateAverageRating() {
        try {
            // Check if there are ratings to calculate
            if (ratings.isEmpty()) {
                averageRatingTextView.text = "No ratings available.\nPlease add books first."
                return
            }

            var totalRating = 0

            // ============================================================
            // USING A LOOP to calculate total of all ratings
            // This meets the "loops" requirement
            // ============================================================
            for (rating in ratings) {
                totalRating += rating
            }

            // Calculate average
            val averageRating = totalRating.toDouble() / ratings.size

            // Format to 2 decimal places
            val decimalFormat = DecimalFormat("#.##")
            val formattedAverage = decimalFormat.format(averageRating)

            // Display result
            val resultText = """
                📊 AVERAGE RATING ANALYSIS
                ============================
                Total Books: ${ratings.size}
                Sum of Ratings: $totalRating
                Average Rating: $formattedAverage/5
                
                Rating Summary:
                ${getRatingSummary()}
            """.trimIndent()

            averageRatingTextView.text = resultText

        } catch (e: Exception) {
            showToast("Error calculating average: ${e.message}")
        }
    }

    // Helper method to create rating summary
    @SuppressLint("DefaultLocale")
    private fun getRatingSummary(): String {
        val ratingCount = IntArray(5) { 0 }

        // Count each rating (1-5)
        for (rating in ratings) {
            if (rating in 1..5) {
                ratingCount[rating - 1]++
            }
        }

        val summary = StringBuilder()
        for (i in 1..5) {
            val count = ratingCount[i - 1]
            val percentage = if (ratings.isNotEmpty()) {
                String.format("%.1f", (count.toDouble() / ratings.size) * 100)
            } else {
                "0.0"
            }
            summary.append("$i star: $count books ($percentage%)\n")
        }

        return summary.toString()
    }

    // ============================================================
    // Method to return to main screen
    // ============================================================
    private fun returnToMainScreen() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Close this activity
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}