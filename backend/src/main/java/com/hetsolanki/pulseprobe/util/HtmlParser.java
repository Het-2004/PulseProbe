package com.hetsolanki.pulseprobe.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public final class HtmlParser {

    private HtmlParser() {
    }

    public static String extractTitle(String html) {

        if (html == null || html.isBlank()) {
            return "N/A";
        }

        Document document = Jsoup.parse(html);

        String title = document.title();

        return title.isBlank() ? "N/A" : title;

    }

}