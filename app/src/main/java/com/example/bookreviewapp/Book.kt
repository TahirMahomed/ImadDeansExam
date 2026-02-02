package com.example.bookreviewapp

// Data class to store book information
// This implements proper encapsulation as per programming standards
data class Book(
    var title: String,
    var author: String,
    var rating: Int,
    var comment: String
) {
    // Validate rating is between 1-5 (Error Handling)
    fun isValidRating(): Boolean {
        return rating in 1..5
    }

    // String representation for display
    override fun toString(): String {
        return "Title: $title\nAuthor: $author\nRating: $rating/5\nComment: $comment"
    }
}
