package gr.media24.httpcrawler.utils;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CSVUtilTest {

    @Test
    void writeLineUsesDefaultSeparator() throws IOException {
        StringWriter writer = new StringWriter();

        CSVUtil.writeLine(writer, List.of("Type", "URL", "Article Id"));

        assertEquals("Type,URL,Article Id\n", writer.toString());
    }

    @Test
    void writeLineEscapesDoubleQuotes() throws IOException {
        StringWriter writer = new StringWriter();

        CSVUtil.writeLine(writer, List.of("Links", "http://example.com/\"quoted\""));

        assertEquals("Links,http://example.com/\"\"quoted\"\"\n", writer.toString());
    }

    @Test
    void writeLineSupportsCustomSeparatorAndQuote() throws IOException {
        StringWriter writer = new StringWriter();

        CSVUtil.writeLine(writer, List.of("first", "second\"value"), ';', '"');

        assertEquals("\"first\";\"second\"\"value\"\n", writer.toString());
    }

    @Test
    void writeLineTreatsSpaceSeparatorAsDefault() throws IOException {
        StringWriter writer = new StringWriter();

        CSVUtil.writeLine(writer, List.of("first", "second"), ' ');

        assertEquals("first,second\n", writer.toString());
    }
}
