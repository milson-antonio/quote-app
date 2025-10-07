package com.milsondev.quote.controller

import com.milsondev.quote.dto.QuoteDTO
import com.milsondev.quote.service.QuoteService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.http.ResponseEntity
import org.springframework.web.servlet.ModelAndView

@Controller
class QuoteController(private val quoteService: QuoteService) {

    @GetMapping("/") fun index(model: Model): String {
        val quote = quoteService.getQuote()
        model.addAttribute("quote", quote)
        return "index"
    }

    @GetMapping("/generate")
    fun generateQuote(): ModelAndView {
        val quote = quoteService.getQuote()
        return ModelAndView("quote").apply {
            addObject("quote", quote)
        }
    }

    @PostMapping("/save")
    fun saveQuote(quoteDTO: QuoteDTO): ResponseEntity<Unit> {
        quoteService.saveQuote(quoteDTO)
        return ResponseEntity.ok()
            .header("HX-Trigger", "quote-saved, show-alert")
            .build()
    }

    @GetMapping("/saved-quotes")
    fun getSavedQuotes(model: Model): String {
        model.addAttribute("savedQuotes", quoteService.getSavedQuotes())
        return "saved-quotes"
    }

    @GetMapping("/show-alert")
    fun showAlert(model: Model): String {
        model.addAttribute("showAlert", true)
        return "alert"
    }

}