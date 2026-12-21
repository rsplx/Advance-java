package com.rays.bundle;

import java.util.Scanner;
import java.util.ResourceBundle;
import java.util.Locale;

public class TestMultiLanguage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Language");
        String locale = sc.next();

        ResourceBundle rb = ResourceBundle.getBundle(
            "com.rays.bundle.app",
            new Locale(locale)
        );

        System.out.println(rb.getString("greetings"));

        sc.close();
    }
}