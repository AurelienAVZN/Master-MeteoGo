package edu.uga.miage.wheaterapp.back.Interfaces;

/**
 * This interface gives the principal function of a <code>Query</code> object
 * A Query is an object used by the routes of the application in order to give
 * the correct information when calling the API
 * @implSpec This interface was created to create query that work with the basic
 * libraries of java (java.net.http)
 * @author Avanzino Aurélien - Stéphanie Gourdon
 * @since 09/04/2021
 * @version 1.0
 * @see IFormat
 * @see java.net.HttpURLConnection
 */
public interface IQuery extends IFormat {

    /**
     * Return the URL used to call the API (intern ou external)
     * @return the base url to call the API without query and connection Id
     */
    String getUrlBase();

    /**
     * Create and return the final URL that will be used to call the API and the
     * function that we want.
     * @implSpec This final url doesn't contain the connection Id because it will be
     * the Route class that contain
     * @return the final url without the connection Id
     */
    String toStringQuery();

    /**
     * Say if the query is empty or not
     * @implSpec Test if the query is empty only for the main parameters
     * The secondary parameters aren't take in count
     * @return True if the query is empty false if not
     */
    boolean isEmpty();

    boolean haveId();

    String toStringIdQuery();
}
