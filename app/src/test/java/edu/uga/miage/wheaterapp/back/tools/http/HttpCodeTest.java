package edu.uga.miage.wheaterapp.back.tools.http;

import android.util.Pair;

import org.junit.Before;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.lang.reflect.Field;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 08/04/2021
 * @version 1.0
 * @see HttpCode
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class HttpCodeTest {
    static ArrayList<Pair<String, Boolean>> fields;

    static boolean isValidField(Field field){
        boolean result = false;
        String name = field.getName();
        boolean isAccessible = field.isAccessible();
        for(Pair<String, Boolean> value: fields){
            if(name.equals(value.first)){
               if(isAccessible == value.second){
                   result = true;
               }
            }
        }
        return result;
    }

    @BeforeAll
    void initArrayList(){
        fields = new ArrayList<Pair<String, Boolean>>();
        fields.add(new Pair("code", false));
        fields.add(new Pair("codeNumber", false));
        fields.add(new Pair("label", false));
    }

    @Test
    @Order(1) @Timeout(1)
    @DisplayName("Test du constructeur et de l'objet")
    void testObject(){
        initArrayList();
        Class<? extends HttpCode> testClass = HttpCode.ACCEPTED.getClass();
        for(Field field: testClass.getDeclaredFields()){
            assertTrue(isValidField(field));
        }
    }

    @Test
    @Order(2) @Timeout(1)
    @DisplayName("Test de la methode equals")
    void testEquals(){
        HttpCode test1 = HttpCode.ACCEPTED;
        HttpCode test2 = HttpCode.BADGATEWAY;
        assertTrue(test1.equals(test1)); assertTrue(test2.equals(test2));
        assertFalse(test1.equals(test2)); assertFalse(test2.equals(test1));
    }

    @Order(3)
    @Tag("Getter") @Timeout(1)
    @DisplayName("Test de getters de l'enumeration HttpCode")
    @ParameterizedTest
    @EnumSource(HttpCode.class)
    void testGetter(HttpCode httpCode){
        assertTrue(httpCode.getCode().getClass() == String.class);
        assertTrue(httpCode.getLabel().getClass() == String.class);
    }
}
