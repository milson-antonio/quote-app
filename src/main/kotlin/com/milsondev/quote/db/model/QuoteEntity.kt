package com.milsondev.quote.db.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "quote", schema = "schema_quote")
data class QuoteEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", updatable = false, nullable = false)
    var id: UUID? = null,

    @Column(name = "quote", columnDefinition = "TEXT", nullable = false)
    val quote: String = "",

    @Column(name = "author", nullable = false)
    val author: String = "",

    @Column(name = "hash", nullable = false, unique = true)
    val hash: String = ""
)