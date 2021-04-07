package edu.uga.miage.wheaterapp.back.tools.support;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * This is a test class for the static helper StringHelper
 * @implSpec This test class use the framework Junit 5
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 02/04/2021
 * @version 1.0
 * @see StringHelper
 */
public class StringHelperTest {

    @ParameterizedTest
    @NullAndEmptySource
    @Tag("Conditional") @Timeout(1)
    @DisplayName("Test de la fonction isNullOrEmpty sur null and empty string")
    @ValueSource(strings = {" ", "       ", "                    "})
    void testIsNullOrWhiteSpaceTrue(final String text){ assertTrue(StringHelper.isNullOrWhiteSpace(text)); }

    @ParameterizedTest
    @Tag("Conditional") @Timeout(1)
    @DisplayName("Test de la fonction isNullOrEmpty sur non null et empty String")
    @ValueSource(strings = {"bonjour", "zzzzzzzzzzz ", "fabuleuxsuperbe", "                   f            "})
    void testIsNullOrWhiteSpaceFalse(final String text){ assertFalse(StringHelper.isNullOrEmpty(text)); }

    @ParameterizedTest
    @NullAndEmptySource
    @Tag("Conditional") @Timeout(1)
    @DisplayName("Test de la fonction isNullOrEmpty sur null and empty string")
    void testIsNullOrEmptyTrue(final String text){ assertTrue(StringHelper.isNullOrEmpty(text)); }

    @ParameterizedTest
    @Tag("Conditional") @Timeout(1)
    @DisplayName("Test de la fonction isNullOrEmpty sur non null et empty String")
    @ValueSource(strings = {"bonjour", "   fefef   fefefefe        ", "fjeoifeiofoiefhihfoehfoei"})
    void testIsNullOrEmptyFalse(final String text){ assertFalse(StringHelper.isNullOrEmpty(text)); }

    @EmptySource
    @ParameterizedTest
    @Tag("Reader") @Timeout(1)
    @DisplayName("Test récupération String dans un Stream")
    @ValueSource(strings = {"Bonjours à tous", "Ceci est un phrase test afin de tester la lecture de stream"})
    void testStreamToString(final String text) throws IOException {
        InputStream testStream = new ByteArrayInputStream(text.getBytes());
        String result = StringHelper.streamToString(testStream);
        assertEquals(text, result);
    }

    @Test
    @Tag("Reader") @Timeout(1)
    @DisplayName("Test Exception récupération String dans un Stream")
    void testStreamToStringException(){
        assertThrows(NullPointerException.class, () ->{ StringHelper.streamToString(null); });

        //TODO trouver un moyen de générer IOException du reader.readline()
        /*InputStream finalTestStream = new ByteArrayInputStream(new byte[]{});
        assertThrows(IOException.class, () ->{
            StringHelper.streamToString(finalTestStream);
        });*/
    }
}
