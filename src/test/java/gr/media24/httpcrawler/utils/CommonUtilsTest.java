package gr.media24.httpcrawler.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommonUtilsTest {

    @Test
    void isContainedFindsWholeWord() {
        assertTrue(CommonUtils.isContained("Visit http://example.com", "http"));
        assertFalse(CommonUtils.isContained("Visit example.com", "http"));
    }

    @Test
    void getArticleIdExtractsNumericId() {
        assertEquals("5169033", CommonUtils.getArticleId(
                "https://example.com/article-title.5169033.html"));
        assertEquals("5272997", CommonUtils.getArticleId(
                "https://example.com/article-title.5272997.amp.html"));
    }

    @Test
    void getArticleIdReturnsZeroWhenIdIsMissing() {
        assertEquals("0", CommonUtils.getArticleId("https://example.com/articles"));
    }

    @Test
    void isValidAcceptsUrlAndRejectsInvalidInput() {
        assertTrue(CommonUtils.isValid("https://example.com/sitemap.xml"));
        assertFalse(CommonUtils.isValid("not a url"));
    }

    @Test
    void getOperatingSystemReturnsSystemProperty() {
        assertEquals(System.getProperty("os.name"), CommonUtils.getOperatingSystem());
    }
}
