package com.example.thymeleaf.messages

import org.springframework.context.MessageSource
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.servlet.ModelAndView
import java.util.Locale

@Controller
class TestController(private val messageSource: MessageSource) {

    @GetMapping("/")
    fun index(model: ModelAndView): String {
        val flag: Boolean = messageSource.getMessage("code.flag", null, "false",Locale.getDefault()).toBoolean()
        model.addObject("flag", flag)
        return "index"
    }
}