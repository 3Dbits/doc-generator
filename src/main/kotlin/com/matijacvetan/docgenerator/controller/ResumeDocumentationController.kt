package com.matijacvetan.docgenerator.controller

import com.matijacvetan.docgenerator.controller.specification.ResumeDocumentation
import com.matijacvetan.docgenerator.controller.specification.ResumeDocumentationV2
import com.matijacvetan.docgenerator.service.ResumeDocumentationService
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.RestController

@RestController
@Validated
class ResumeDocumentationController(
    var resumeDocumentationService: ResumeDocumentationService,
) : ResumeDocumentation,
    ResumeDocumentationV2 {
    override fun getResumeDocumentation(language: String): ResponseEntity<ByteArray> =
        resumeDocumentationService.generateResumeDocument(language)

    override fun getResumeDocumentationV2(language: String): ResponseEntity<ByteArray> =
        resumeDocumentationService.generateResumeDocumentV2(language)
}
