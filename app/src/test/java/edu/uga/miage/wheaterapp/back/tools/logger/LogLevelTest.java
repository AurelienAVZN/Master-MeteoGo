package edu.uga.miage.wheaterapp.back.tools.logger;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import java.util.stream.Stream;

/**
 * This is a test class for the enumeration LogLevel
 * @implSpec This test class use the framework Junit 5
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 02/04/2021
 * @version 1.0
 * @see LogLevel
 */
public class LogLevelTest {

    private static Stream<Arguments> provideParameters(){
        Arguments[] list = new Arguments[LogLevel.values().length];
        for(int i = 0; i < list.length; i++){
            list[i] = Arguments.of(LogLevel.values()[i], LogLevel.values()[i].getCode());
        }
        return Stream.of(list);
    }

    @ParameterizedTest
    @Tag("Getter") @Timeout(1)
    @EnumSource(LogLevel.class)
    @DisplayName("Test getLogLevel")
    void testGetLogLevel(LogLevel level){

    }

    @ParameterizedTest
    @Tag("Conditional") @Timeout(1)
    @EnumSource(LogLevel.class)
    @DisplayName("Test equals de l'énumeration LogLevel")
    void testEquals(LogLevel level){

    }
}
