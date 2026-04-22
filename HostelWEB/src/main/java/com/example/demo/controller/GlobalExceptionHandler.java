package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgument(IllegalArgumentException e,
                                        HttpServletRequest request,
                                        RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("greska", e.getMessage());
        return "redirect:" + povratnaPutanja(request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrity(DataIntegrityViolationException e,
                                      HttpServletRequest request,
                                      RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("greska",
                "Nije moguće obrisati zapis jer je u upotrebi.");
        return "redirect:" + povratnaPutanja(request);
    }

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntime(RuntimeException e,
                                HttpServletRequest request,
                                RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("greska", e.getMessage());
        return "redirect:" + povratnaPutanja(request);
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneral(Exception e, Model model) {
        model.addAttribute("poruka", e.getMessage());
        return "greska";
    }

    private String povratnaPutanja(HttpServletRequest request) {
        String referer = request.getHeader("Referer");
        return (referer != null && !referer.isBlank()) ? referer : "/";
    }
}
