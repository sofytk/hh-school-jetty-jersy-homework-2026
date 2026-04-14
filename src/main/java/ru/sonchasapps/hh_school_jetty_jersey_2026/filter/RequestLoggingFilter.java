package ru.sonchasapps.hh_school_jetty_jersey_2026.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(httpRequest, 256);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(httpResponse);

        try {
            chain.doFilter(wrappedRequest, wrappedResponse);
        } finally {
            logRequest(wrappedRequest);
            logResponse(wrappedResponse);
            wrappedResponse.copyBodyToResponse();
        }
    }

    private void logRequest(ContentCachingRequestWrapper request) {
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();
        String body = new String(request.getContentAsByteArray(), StandardCharsets.UTF_8);

        System.out.println("\n==== REQUEST ======");
        System.out.println("Method: " + method);
        System.out.println("URI: " + uri);
        if (queryString != null) {
            System.out.println("Query: " + queryString);
        }
        if (!body.isEmpty()) {
            System.out.println("Body: " + body);
        }
        System.out.println("=====================\n");
    }

    private void logResponse(ContentCachingResponseWrapper response) {
        String body = new String(response.getContentAsByteArray(), StandardCharsets.UTF_8);

        System.out.println("\n===== RESPONSE ======");
        System.out.println("Status: " + response.getStatus());
        if (!body.isEmpty()) {
            System.out.println("Body: " + body);
        }
        System.out.println("=======================\n");
    }
}
