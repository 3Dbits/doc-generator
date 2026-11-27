package com.matijacvetan.docgenerator.service

import org.springframework.http.ResponseEntity

interface ResumeDocumentationService {
    fun generateResumeDocument(language: String): ResponseEntity<ByteArray>

    fun generateResumeDocumentV2(language: String): ResponseEntity<ByteArray>
}
