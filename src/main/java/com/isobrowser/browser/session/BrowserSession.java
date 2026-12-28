

package com.isobrowser.browser.session;

import com.microsoft.playwright.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.UUID;

public class BrowserSession {

    // Unique identifier for this browser session
    private final String sessionId = UUID.randomUUID().toString();

    // Playwright browser components
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    // Return the session ID
    public String getSessionId() {
        return sessionId;
    }

    // Start the browser session
    public void start() {

        System.out.println("Starting IsoBrowser...");
        System.out.println("Session ID: " + sessionId);

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions()
                .setHeadless(false)
        );

        context = browser.newContext();
        page = context.newPage();

        System.out.println("Browser session started successfully.");
    }

    // Validate and normalize a website address
    private String validateUrl(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                "Website address cannot be empty."
            );
        }

        String url = input.trim();

        // Add HTTPS when the user does not specify a scheme
        if (!url.contains("://")) {
            url = "https://" + url;
        }

        try {

            URI uri = new URI(url);

            String scheme = uri.getScheme();

            // Only HTTP and HTTPS are allowed
            if (scheme == null ||
                (!scheme.equalsIgnoreCase("http") &&
                 !scheme.equalsIgnoreCase("https"))) {

                throw new IllegalArgumentException(
                    "Only HTTP and HTTPS websites are supported."
                );
            }

            if (uri.getHost() == null || uri.getHost().isBlank()) {
                throw new IllegalArgumentException(
                    "Invalid website address."
                );
            }

            return uri.toASCIIString();

        } catch (URISyntaxException e) {

            throw new IllegalArgumentException(
                "The website address is malformed.",
                e
            );
        }
    }

    // Navigate to a website
    public void navigate(String input) {

        if (page == null) {
            throw new IllegalStateException(
                "Browser session has not been started."
            );
        }

        String url = validateUrl(input);

        try {

            page.navigate(url);

            System.out.println("Navigated to: " + page.url());

        } catch (PlaywrightException e) {

            throw new RuntimeException(
                "Unable to load website: " + url,
                e
            );
        }
    }

    // Close the browser session
    public void close() {

        System.out.println("Closing IsoBrowser session...");

        if (context != null) {
            context.close();
            context = null;
        }

        if (browser != null) {
            browser.close();
            browser = null;
        }

        if (playwright != null) {
            playwright.close();
            playwright = null;
        }

        page = null;

        System.out.println("Session closed: " + sessionId);
    }
}
