package com.exercise.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/string")
public class StringController {

    @Autowired
    private StringService stringService;

    @GetMapping("/reverse")
    public String reverse(@RequestParam String text) {
        return "Stringa invertita :: "+stringService.reverse(text);
    }

    @GetMapping("/countVowels")
    public String countVowels(@RequestParam String text) {
        return "La stringa "+ text+ " ha " + stringService.countVowels(text)+ " vocale/i";
    }

    @GetMapping("/isPalindrome")
    public String isPalindrome(@RequestParam String text) {
        return stringService.isPalindrome(text) ? "La stringa " + text+ " e' palindroma" : "La stringa " + text+ " non e' palindroma" ;
    }
}

