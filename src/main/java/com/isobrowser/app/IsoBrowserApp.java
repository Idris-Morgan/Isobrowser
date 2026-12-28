
package com.isobrowser.app;

import com.isobrowser.browser.session.BrowserSession;

public class IsoBrowserApp {

    public static void main(String[] args) {

        BrowserSession session = new BrowserSession();

        try {

            session.start();

            

            System.out.println(
                "Active session: " + session.getSessionId()
            );

            // Keep the browser open until the user presses Enter
            System.out.println("Press Enter to close IsoBrowser.");

            System.in.read();

        } catch (Exception e) {

            System.err.println("IsoBrowser encountered an error:");
            e.printStackTrace();

        } finally {

            session.close();
        }
    }
}

