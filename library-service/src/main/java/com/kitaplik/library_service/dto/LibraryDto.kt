package com.kitaplik.library_service.dto

import java.util.UUID

data class LibraryDto @JvmOverloads constructor (
    val id: UUID,
    val userBookList: List<BookDto>? = ArrayList()
)
