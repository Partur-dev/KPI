package dev.partur.task5;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TagCounterTest {
    private static final String HTML = """
            <!DOCTYPE html>
            <html><head><title>t</title></head>
            <!-- <ignored> -->
            <script type="x">if (a<b && c<d) {}</script>
            <body>
              <DIV class="a"><p>1</p><p>2</p></div>
              <div><a href="#">x</a><br/><p>3</p></div>
            </body></html>
            """;

    @Test
    void countsOpeningTagsCaseInsensitivelyInLexicographicOrder() {
        Map<String, Integer> counts = TagCounter.count(HTML);

        assertEquals(List.of("a", "body", "br", "div", "head", "html", "p", "script", "title"),
                List.copyOf(counts.keySet()));
        assertEquals(3, counts.get("p"));
        assertEquals(2, counts.get("div"));
        assertEquals(1, counts.get("html"));
    }

    @Test
    void sortsByAscendingFrequencyThenName() {
        List<Map.Entry<String, Integer>> sorted = TagCounter.byFrequency(Map.of("p", 3, "div", 2, "b", 2, "a", 1));

        assertEquals(List.of(Map.entry("a", 1), Map.entry("b", 2), Map.entry("div", 2), Map.entry("p", 3)), sorted);
    }

    @Test
    void emptyPageHasNoTags() {
        assertTrue(TagCounter.count("plain text").isEmpty());
    }
}
