package com.milsondev.quote.db.repository

import com.milsondev.quote.db.model.QuoteEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID
@Repository
interface QuoteRepository: JpaRepository<QuoteEntity, UUID> {
    fun findByHash(hash: String): QuoteEntity?
}