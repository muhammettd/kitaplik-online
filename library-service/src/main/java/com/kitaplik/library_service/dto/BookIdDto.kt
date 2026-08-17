package com.kitaplik.library_service.dto

import java.util.UUID

data class BookIdDto @JvmOverloads constructor(
    val bookId: UUID? = null,
    val isbn: String? = ""
) {

    companion object {
        @JvmStatic
        fun convert(id: UUID, isbn: String?): BookIdDto {
            return BookIdDto(id, isbn)
        }
    }
}
