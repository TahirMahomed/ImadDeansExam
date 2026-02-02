package com.example.bookreviewapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.bookreview.DetailedViewActivity

class MainActivity : AppCompatActivity() {

    // ============================================================
    // FOUR PARALLEL ARRAYS as required by the assignment criteria
    // ============================================================
    private val bookTitles = mutableListOf<String>()
    private val bookAuthors = mutableListOf<String>()
    private val bookRatings = mutableListOf<Int>()
    private val bookComments = mutableListOf<String>()

    // UI Components
    private lateinit var titleEditText: EditText
    private lateinit var authorEditText: EditText
    private lateinit var ratingEditText: EditText
    private lateinit var commentEditText: EditText

    // Buttons
    private lateinit var addButton: Button
    private lateinit var viewDetailsButton: Button
    private lateinit var exitButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize all UI components
        initializeViews()

        // Load example data as specified in the assignment
        initializeExampleData()

        // Set up button click listeners
        setupButtonListeners()
    }

    private fun initializeViews() {
        // Initialize EditText fields
        titleEditText = findViewById(R.id.etBookTitle)
        authorEditText = findViewById(R.id.etAuthor)
        ratingEditText = findViewById(R.id.etRating)
        commentEditText = findViewById(R.id.etComment)

        // Initialize Buttons
        addButton = findViewById(R.id.btnAddBook)
        viewDetailsButton = findViewById(R.id.btnViewDetails)
        exitButton = findViewById(R.id.btnExit)
    }

    // ============================================================
    // Initialize with example data from the assignment
    // ============================================================
    private fun initializeExampleData() {
        // Clear any existing data
        clearAllArrays()

        // Add example books from the assignment criteria
        addBookToArrays("You Get Better with Love", "Duduzile Ngwenya", 3, "Poetry")
        addBookToArrays("Onion Tears", "Shubnum Khan", 1, "Fiction")
        addBookToArrays("The Hitchhiker's Guide to AI", "Arthur Goldstuck", 2, "Academic")
        addBookToArrays("The Whistleblowers", "Mandy Weiner", 2, "Exposes the danger of being a whistleblower.")

        // Show confirmation
        Toast.makeText(this, "Loaded ${bookTitles.size} example books", Toast.LENGTH_SHORT).show()
    }

    // Helper method to add data to all four parallel arrays
    private fun addBookToArrays(title: String, author: String, rating: Int, comment: String) {
        bookTitles.add(title)
        bookAuthors.add(author)
        bookRatings.add(rating)
        bookComments.add(comment)
    }

    private fun setupButtonListeners() {
        // ============================================================
        // BUTTON 1: "Add to Book Review" - Add new book
        // ============================================================
        addButton.setOnClickListener {
            addNewBook()
        }

        // ============================================================
        // BUTTON 2: "View Details" - Navigate to Detailed View Screen
        // ============================================================
        viewDetailsButton.setOnClickListener {
            navigateToDetailedView()
        }

        // ============================================================
        // BUTTON 3: "Exit App" - Close the application
        // ============================================================
        exitButton.setOnClickListener {
            exitApplication()
        }
    }

    // ============================================================
    // Method to add a new book review (with comprehensive error handling)
    // ============================================================
    private fun addNewBook() {
        try {
            // Get user input
            val title = titleEditText.text.toString().trim()
            val author = authorEditText.text.toString().trim()
            val ratingText = ratingEditText.text.toString().trim()
            val comment = commentEditText.text.toString().trim()

            // ============================================================
            // ERROR HANDLING: Check for empty required fields
            // ============================================================
            if (title.isEmpty()) {
                showErrorToast("Please enter a book title")
                titleEditText.requestFocus()
                return
            }

            if (author.isEmpty()) {
                showErrorToast("Please enter the author's name")
                authorEditText.requestFocus()
                return
            }

            if (ratingText.isEmpty()) {
                showErrorToast("Please enter a rating (1-5)")
                ratingEditText.requestFocus()
                return
            }

            // ============================================================
            // ERROR HANDLING: Validate rating is a number and in range 1-5
            // ============================================================
            val rating: Int
            try {
                rating = ratingText.toInt()
            } catch (e: NumberFormatException) {
                showErrorToast("Rating must be a number between 1 and 5")
                ratingEditText.requestFocus()
                return
            }

            if (rating < 1 || rating > 5) {
                showErrorToast("Rating must be between 1 and 5")
                ratingEditText.requestFocus()
                return
            }

            // ============================================================
            // Add the book to arrays
            // ============================================================
            addBookToArrays(title, author, rating, comment)

            // Clear input fields
            clearInputFields()

            // Show success message
            showSuccessToast("Book added successfully! Total books: ${bookTitles.size}")

        } catch (e: Exception) {
            // ============================================================
            // GENERAL ERROR HANDLING: Catch any unexpected errors
            // ============================================================
            showErrorToast("An unexpected error occurred: ${e.message}")
        }
    }

    // ============================================================
    // Method to navigate to DetailedViewActivity
    // ============================================================
    private fun navigateToDetailedView() {
        // Check if there are books to display
        if (bookTitles.isEmpty()) {
            showErrorToast("No books available. Please add books first.")
            return
        }

        // Create intent to start DetailedViewActivity
        val intent = Intent(this, DetailedViewActivity::class.java)

        // Pass data using Intent extras
        intent.putStringArrayListExtra("BOOK_TITLES", ArrayList(bookTitles))
        intent.putStringArrayListExtra("BOOK_AUTHORS", ArrayList(bookAuthors))
        intent.putIntegerArrayListExtra("BOOK_RATINGS", ArrayList(bookRatings))
        intent.putStringArrayListExtra("BOOK_COMMENTS", ArrayList(bookComments))

        // Start the activity
        startActivity(intent)
    }

    // ============================================================
    // Method to exit the application with confirmation dialog
    // ============================================================
    private fun exitApplication() {
        AlertDialog.Builder(this)
            .setTitle("Exit Application")
            .setMessage("Are you sure you want to exit the Book Review App?")
            .setPositiveButton("Yes") { _, _ ->
                // Close the application
                finishAffinity()
            }
            .setNegativeButton("No", null)
            .setIcon(R.drawable.ic_launcher_foreground)
            .show()
    }

    // ============================================================
    // Helper Methods
    // ============================================================
    private fun clearInputFields() {
        titleEditText.text.clear()
        authorEditText.text.clear()
        ratingEditText.text.clear()
        commentEditText.text.clear()
        titleEditText.requestFocus()
    }

    private fun clearAllArrays() {
        bookTitles.clear()
        bookAuthors.clear()
        bookRatings.clear()
        bookComments.clear()
    }

    private fun showErrorToast(message: String) {
        Toast.makeText(this, "Error: $message", Toast.LENGTH_LONG).show()
    }

    private fun showSuccessToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}

annotation class setContentView(val value: Int)


