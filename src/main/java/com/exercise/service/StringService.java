package com.exercise.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class StringService {

    String reverse(String text){
        return new StringBuilder(text).reverse().toString();
    }

    public int countVowels(String text) {
        int count = 0;
        List<Character> chars = Arrays.asList(new Character[]{'a', 'e', 'i', 'o', 'u'});
        for (char c : text.toLowerCase().toCharArray()) {
            if (chars.contains(c)) {
                count++;
            }
        }
        return count;
    }


    public boolean isPalindrome(String text) {
        return text.equals(new StringBuilder(text).reverse().toString());
    }


}
