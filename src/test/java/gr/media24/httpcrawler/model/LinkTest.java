package gr.media24.httpcrawler.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LinkTest {

    @Test
    void constructorInitializesAllFields() {
        Link link = new Link(1, "Links", "http://example.com", "123");

        assertEquals(1, link.getTypeId());
        assertEquals("Links", link.getTypeName());
        assertEquals("http://example.com", link.getUrl());
        assertEquals("123", link.getArticleId());
    }

    @Test
    void settersUpdateAllFields() {
        Link link = new Link(1, "Links", "http://example.com", "123");

        link.setTypeId(2);
        link.setTypeName("Media");
        link.setUrl("http://example.com/image.png");
        link.setArticleId("456");

        assertEquals(2, link.getTypeId());
        assertEquals("Media", link.getTypeName());
        assertEquals("http://example.com/image.png", link.getUrl());
        assertEquals("456", link.getArticleId());
    }
}
