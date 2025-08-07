package com.example.pressuregauge.controller;

import com.example.pressuregauge.model.Configuration;
import com.example.pressuregauge.service.ConfigurationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @GetMapping("/configuration")
    public String showConfigurationPage(Model model, HttpSession session) {
        if (!"admin".equals(session.getAttribute("user"))) {
            return "redirect:/login";
        }
        model.addAttribute("configuration", configurationService.getConfiguration());
        return "configuration";
    }

    @PostMapping("/configuration/submit")
    public String submitConfiguration(@ModelAttribute Configuration configuration, HttpSession session, RedirectAttributes redirectAttributes) {
        if (!"admin".equals(session.getAttribute("user"))) {
            return "redirect:/login";
        }
        configurationService.updateConfiguration(configuration);
        redirectAttributes.addFlashAttribute("message", "Configuration submitted successfully!");
        return "redirect:/admin/configuration";
    }

    @PostMapping("/configuration/reset")
    public String resetConfiguration(HttpSession session) {
        if (!"admin".equals(session.getAttribute("user"))) {
            return "redirect:/login";
        }
        configurationService.resetConfiguration();
        return "redirect:/admin/configuration";
    }
}
