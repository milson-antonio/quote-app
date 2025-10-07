package com.milsondev.quote.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.io.ClassPathResource
import org.springframework.core.io.Resource
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping
import org.springframework.web.servlet.resource.ResourceHttpRequestHandler
import java.util.*

@Configuration
class FaviconConfig {

    @Bean
    fun customFaviconHandlerMapping(): SimpleUrlHandlerMapping {
        val mapping = SimpleUrlHandlerMapping()
        mapping.setOrder(Int.Companion.MIN_VALUE)
        mapping.setUrlMap(
            Collections.singletonMap<String?, ResourceHttpRequestHandler?>(
                "/static/favicon.ico", faviconRequestHandler()
            )
        )
        return mapping
    }

    @Bean
    protected fun faviconRequestHandler(): ResourceHttpRequestHandler {
        val requestHandler = ResourceHttpRequestHandler()
        requestHandler.setLocations(mutableListOf<Resource?>(ClassPathResource("/static/")))
        return requestHandler
    }

}