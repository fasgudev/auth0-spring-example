package com.example.auth0login.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/public")
    public String publicPage() {
        return "public";
    }

    @GetMapping("/")
    public String homePage(@AuthenticationPrincipal OidcUser oidcUser, Model model) {
        String name = Optional.ofNullable(oidcUser.getFullName())
                .filter(value -> !value.isBlank())
                .orElse(oidcUser.getGivenName());

        model.addAttribute("name", name);
        model.addAttribute("email", oidcUser.getEmail());
        model.addAttribute("claims", oidcUser.getClaims());
        return "home";
    }

    @GetMapping("/api/me")
    @ResponseBody
    public Map<String, Object> me(@AuthenticationPrincipal OidcUser oidcUser) {
        return oidcUser.getClaims();
    }
}
