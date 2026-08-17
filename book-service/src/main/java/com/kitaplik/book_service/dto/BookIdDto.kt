package com.kitaplik.book_service.dto

import java.util.UUID

data class BookIdDto @JvmOverloads constructor(
    val id: UUID? = null,
    val isbn: String
) {
    companion object {
        @JvmStatic
        fun convertToDto(id: UUID, isbn: String): BookIdDto {
            return BookIdDto(id, isbn)
        }
    }
}
