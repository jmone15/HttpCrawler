package gr.media24.httpcrawler.generators;

import com.sun.net.httpserver.HttpServer;
import gr.media24.httpcrawler.model.Link;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UrlCrawlerTest {

    private static HttpServer server;
    private static String articleUrl;

    @BeforeAll
    static void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        String html = """
                <!DOCTYPE html>
                <html>
                  <head>
                    <link rel="stylesheet" href="http://example.com/style.css">
                    <script>const asset = "http://example.com/app.js";</script>
                  </head>
                  <body>
                    <a href="http://example.com/about">About</a>
                    <img src="http://example.com/image.png" alt="">
                  </body>
                </html>
                """;
        byte[] response = html.getBytes(StandardCharsets.UTF_8);
        server.createContext("/article.123.html", exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();
        articleUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/article.123.html";
    }

    @AfterAll
    static void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void crawlArticlesExtractsAndSortsPageResources() {
        List<Link> links = new UrlCrawler().crawlArticles(articleUrl);

        assertNotNull(links);
        assertEquals(4, links.size());
        assertEquals(List.of(1, 2, 3, 3), links.stream().map(Link::getTypeId).toList());
        assertLink(links.get(0), "Links", "http://example.com/about");
        assertLink(links.get(1), "Media", "http://example.com/image.png");
        assertLink(links.get(2), "Imports", "http://example.com/style.css");
        assertEquals("Js", links.get(3).getTypeName());
        assertTrue(links.get(3).getUrl().startsWith("http://example.com/app.js"));
        assertTrue(links.stream().allMatch(link -> "123".equals(link.getArticleId())));
    }

    private static void assertLink(Link link, String typeName, String url) {
        assertEquals(typeName, link.getTypeName());
        assertEquals(url, link.getUrl());
    }
}
