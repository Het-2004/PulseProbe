package com.hetsolanki.pulseprobe.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HtmlParserTest {

    @Test
    void shouldExtractTitle() {

        String html = """
                <html>
                    <head>
                        <title>PulseProbe Test</title>
                    </head>
                    <body>
                        Hello World
                    </body>
                </html>
                """;

        String title = HtmlParser.extractTitle(html);

        assertEquals("PulseProbe Test", title);

    }

    @Test
    void shouldReturnEmptyTitleWhenMissing() {

        String html = """
                <html>
                    <body>No title available</body>
                </html>
                """;

        String title = HtmlParser.extractTitle(html);

        assertNotNull(title);
        assertEquals("", title);

    }

    @Test
    void shouldHandleEmptyHtml() {

        String title = HtmlParser.extractTitle("");

        assertNotNull(title);
        assertEquals("", title);

    }

    @Test
    void shouldHandleNullHtml() {

        String title = HtmlParser.extractTitle(null);

        assertNotNull(title);
        assertEquals("", title);

    }

    @Test
    void shouldTrimTitle() {

        String html = """
                <html>
                    <head>
                        <title>
                            Example Domain
                        </title>
                    </head>
                </html>
                """;

        String title = HtmlParser.extractTitle(html);

        assertEquals("Example Domain", title.trim());

    }

}
