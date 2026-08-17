package com.kitaplik.book_service.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "book")
data class Book @JvmOverloads constructor(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    val title: String = "",
    val bookYear: Int = 0,
    val author: String = "",
    val pressName: String = "",
    val isbn: String = "",


)
