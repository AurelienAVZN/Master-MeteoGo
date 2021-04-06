package edu.uga.miage.wheaterapp.back.tools.support;

import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * This is a test class for the static helper JsonHelper
 * @implSpec This test class use the framework Junit 5
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 01/04/2021
 * @version 1.0
 * @see JsonHelper
 */
public class JsonHelperTest {

    @ParameterizedTest
    @Tag("Parser") @Timeout(1)
    @DisplayName("Test du parser StringToJson")
    @ValueSource(strings = {"{}", "{test: 'bonjour', test1: ''}", "{coord:{lon:5.8333,lat:45.0833},weather:[{id:800,main:'Clear',description:'clear sky',icon:'01d'}],base:'stations',main:{temp:287.09,feels_like:286.11,temp_min:'285.37',temp_max:'288.15',pressure:'1015',humidity:60},visibility:10000}"})
    void testParserJson(final String jsonString) {
        JsonObject testJson = JsonHelper.parseString(jsonString);
        assertFalse(testJson.isJsonNull());
    }

    @Tag("Parser") @Timeout(1)
    @DisplayName("Test des exceptions du parser StringToJson")
    @ParameterizedTest @NullAndEmptySource
    @ValueSource(strings = {"{test: 'bonjour, test1: ''}", "{coord:{lon:5.8333,lat:45.0833},weather:[{id:800,main:'Clear',description:'clear sky',icon:'01d'}],base:'stations',main:{temp:287.09,feels_like:286.11,temp_min:'285.37',temp_max:'288.15',pressure:'1015',humidity:60,visibility:10000}"})
    void testParserJsonException(final String jsonString) throws IllegalStateException, NullPointerException, JsonSyntaxException{
        if(jsonString == null){
            assertThrows(NullPointerException.class, () -> { JsonObject testThrow = JsonHelper.parseString(jsonString); });
        }
        else if(jsonString.isEmpty()){
                assertThrows(IllegalStateException.class, () -> { JsonObject testThrow = JsonHelper.parseString(jsonString); });
        }
        else{
            assertThrows(JsonSyntaxException.class, () -> { JsonObject testThrow = JsonHelper.parseString(jsonString); });
        }
    }
}
