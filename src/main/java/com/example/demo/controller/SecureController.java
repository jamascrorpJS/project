package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Enumeration;

@RestController
public class SecureController {

    @GetMapping
    public String secureController(HttpServletRequest request) {
        printRequest(request);
        return "SECURE";

    }

    private void printRequest(HttpServletRequest request) {
        System.out.println("========== REQUEST INFO ==========");

        System.out.println("Method: " + request.getMethod());
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("URL: " + request.getRequestURL());
        System.out.println("Query: " + request.getQueryString());
        System.out.println("Remote addr: " + request.getRemoteAddr());
        System.out.println("Content type: " + request.getContentType());

        System.out.println("---------- HEADERS ----------");
        Enumeration<String> headerNames = request.getHeaderNames();

        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            System.out.println(headerName + ": " + request.getHeader(headerName));
        }

        System.out.println("---------- PARAMS ----------");
        request.getParameterMap().forEach((key, values) -> {
            System.out.println(key + " = " + Arrays.toString(values));
        });

        System.out.println("---------- ATTRIBUTES ----------");
        Enumeration<String> attributeNames = request.getAttributeNames();

        while (attributeNames.hasMoreElements()) {
            String attributeName = attributeNames.nextElement();
            System.out.println(attributeName + " = " + request.getAttribute(attributeName));
        }

        System.out.println("==================================");
    }
}
