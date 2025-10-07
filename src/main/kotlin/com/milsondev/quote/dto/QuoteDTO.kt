package com.milsondev.quote.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty

@JsonIgnoreProperties(ignoreUnknown = true)
data class QuoteDTO(
    @JsonProperty("en") val quote: String,
    @JsonProperty("author") val author: String
)
