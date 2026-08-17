package com.kitaplik.library_service.dto

import java.util.UUID

data class AddBookRequest(

    val id: UUID,
    val isbn: String
)
