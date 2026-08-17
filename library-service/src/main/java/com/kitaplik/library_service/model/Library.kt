package com.kitaplik.library_service.model

import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import java.util.UUID

@Entity
data class Library @JvmOverloads constructor(
    @Id
    @Column(name = "library_id")
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @ElementCollection
    val userBook: List<String> = ArrayList()
)
