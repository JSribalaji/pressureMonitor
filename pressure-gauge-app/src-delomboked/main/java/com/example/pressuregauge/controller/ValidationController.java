package com.example.pressuregauge.controller;

import com.example.pressuregauge.service.PdfGenerationService;
import com.example.pressuregauge.service.ValidationService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

@Controller
public class ValidationController {

    private final ValidationService validationService;
    private final PdfGenerationService pdfGenerationService;

    public ValidationController(ValidationService validationService, PdfGenerationService pdfGenerationService) {
        this.validationService = validationService;
        this.pdfGenerationService = pdfGenerationService;
    }

    @GetMapping("/validation")
    public String showValidationPage(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("isAdmin", "admin".equals(session.getAttribute("user")));
        return "validation";
    }

    @PostMapping("/validation/start")
    public String startValidation(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        validationService.start();
        return "redirect:/validation";
    }

    @PostMapping("/validation/stop")
    public String stopValidation(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        validationService.stop();
        return "redirect:/validation";
    }

    @PostMapping("/validation/reset")
    public String resetValidation(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        validationService.reset();
        return "redirect:/validation";
    }

    @GetMapping("/validation/status")
    @ResponseBody
    public Map<String, Object> getStatus() {
        return Map.of(
                "state", validationService.getState(),
                "timer", validationService.getTimerCountdown(),
                "currentPressure", validationService.getCurrentPressure(),
                "setPressure", validationService.getSetPressure(),
                "result", validationService.getLastResult() != null ?
                          (validationService.getLastResult().isSuccess() ? "Success" : "Failure") : ""
        );
    }

    @GetMapping("/validation/report")
    public ResponseEntity<byte[]> getReport(HttpSession session) throws IOException {
        if (session.getAttribute("user") == null) {
            return ResponseEntity.status(401).build();
        }

        byte[] pdfContents = pdfGenerationService.generatePdfReport(validationService.getLastResult());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "validation-report.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfContents);
    }
}
