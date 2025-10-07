package com.milsondev.quote.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.milsondev.quote.db.model.QuoteEntity
import com.milsondev.quote.db.repository.QuoteRepository
import com.milsondev.quote.dto.QuoteDTO
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.math.BigInteger
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

@Service
class QuoteService(
    private val quoteRepository: QuoteRepository,
    private val objectMapper: ObjectMapper,
    @Value("\${quote.api.url}") private val quoteApiUrl: String
) {

    private val logger = LoggerFactory.getLogger(QuoteService::class.java)

    fun getQuote(): QuoteDTO? {
        try {
            val url = URL(quoteApiUrl)
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)")

            if (connection.responseCode == 200) {
                connection.inputStream.use { input ->
                    return objectMapper.readValue<QuoteDTO>(input)
                }
            } else {
                logger.error("Failed to fetch quote from API. HTTP status: ${connection.responseCode}")
            }
        } catch (e: Exception) {
            logger.error("Failed to fetch quote from API", e)
        }
        return QuoteDTO("If you wish to make an apple pie from scratch, you must first invent the universe.", "Carl Sagan")
    }

    fun getSavedQuotes(): List<QuoteDTO> {
        return quoteRepository.findAll().map { entity ->
            QuoteDTO(quote = entity.quote, author = entity.author)
        }.reversed()
    }

    private fun generateHash(quote: String, author: String): String {
        val input = "$quote-$author"
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(input.toByteArray(Charsets.UTF_8))
        return String.format("%064x", BigInteger(1, digest))
    }

    @Transactional
    fun saveQuote(quoteDTO: QuoteDTO) {
        val hash = generateHash(quoteDTO.quote, quoteDTO.author)

        val existingQuote = quoteRepository.findByHash(hash)

        existingQuote?.let {
            quoteRepository.delete(it)
        }

        val newQuote = QuoteEntity(
            quote = quoteDTO.quote,
            author = quoteDTO.author,
            hash = hash
        )
        quoteRepository.save(newQuote)
    }

}