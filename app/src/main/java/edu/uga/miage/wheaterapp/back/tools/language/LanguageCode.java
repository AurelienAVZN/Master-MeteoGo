package edu.uga.miage.wheaterapp.back.tools.language;

/**
 * This enumeration is here to get the list of all the
 * countries supported by the API when a call is made
 * with one of the routes
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 * @see edu.uga.miage.wheaterapp.back.weather.WeatherRoutes
 * @see <a href="https://openweathermap.org/current#multi">https://openweathermap.org/current#multi</a>
 */
public enum LanguageCode {
    ENGLISH("en", null, "English"),
    FRENCH("fr", null, "French"),
    GERMAN("de", null, "German"),
    SPANISH("sp", new String[]{"es"}, "Spanish");

    private String code;
    private String[] equivalent_code;
    private String label;

    LanguageCode(String code, String[] equivalent_code, String label){
        this.code = code; this.label = label;
        this.equivalent_code = equivalent_code;
    }

    public String getCode(){ return code; }

    public String[] getEquivalentCode(){ return equivalent_code; }

    public String getLabel(){ return label; }
}
