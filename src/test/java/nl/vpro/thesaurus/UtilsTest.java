package nl.vpro.thesaurus;

import org.junit.jupiter.api.Test;

import tools.jackson.core.JacksonException;

import nl.vpro.domain.media.AVType;
import nl.vpro.test.util.jackson3.Jackson3TestUtil;


/**
 * @author Michiel Meeuwissen
 * @since 5.11
 */
public class UtilsTest {



    @Test
    public void buildJsonArray() throws JacksonException {
        Jackson3TestUtil.assertThatJson(
            Utils.buildJsonArray(AVType.class))
            .isSimilarTo(
                """
                    [
                    {"name":"AUDIO","label":"Audio"},
                    {"name":"VIDEO","label":"Video"},
                    {"name":"MIXED","label":"Afwisselend"}
                    ]
                    """);
    }
}
