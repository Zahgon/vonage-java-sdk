/*
 *   Copyright 2025 Vonage
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 */
package com.vonage.client;

import com.vonage.client.auth.*;
import org.apache.http.Header;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Abstract class to assist in implementing a call against a REST endpoint.
 * <p>
 * Concrete implementations must implement {@link #makeRequest(Object)} to construct a {@link RequestBuilder} from the
 * provided parameterised request object, and {@link #parseResponse(HttpResponse)} to construct the parameterized
 * {@link HttpResponse} object.
 * <p>
 * The REST call is executed by calling {@link #execute(Object)}.
 *
 * @param <REQ> The request object type that will be used to construct the HTTP request body.
 * @param <RES>  The response object type which will be constructed from the returned HTTP response body.
 *
 * @see DynamicEndpoint for a flexible implementation which handles the most common use cases.
 */
public abstract class AbstractMethod<REQ, RES> implements RestEndpoint<REQ, RES> {

    private static final Logger LOGGER = Logger.getLogger(AbstractMethod.class.getName());

    private static final Level LOG_LEVEL = Level.FINE;

    private static boolean shouldLog() {
        return LOGGER.isLoggable(LOG_LEVEL);
    }

    /**
     * HTTP client and configuration used by this endpoint.
     */
    private final HttpWrapper httpWrapper;

    /**
     * Construct a new AbstractMethod instance with the given HTTP client.
     *
     * @param httpWrapper The wrapper containing the HTTP client and configuration.
     */
    protected AbstractMethod(HttpWrapper httpWrapper) {
        this.httpWrapper = httpWrapper;
    }

    /**
     * Gets the underlying HTTP client wrapper.
     *
     * @return The {@link HttpWrapper} used by this endpoint.
     */
    public HttpWrapper getHttpWrapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method which allows further modification of the response object after it has been parsed.
     *
     * @param response The unmarshalled response object.
     *
     * @return The final result object to return; usually the same object that was passed in.
     */
    protected RES postProcessParsedResponse(RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    HttpUriRequest createFullHttpRequest(REQ request) throws VonageClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Executes the REST call represented by this endpoint.
     *
     * @param request The request object representing input to the REST call to be made.
     *
     * @return The result object representing the response from the executed REST call.
     *
     * @throws VonageResponseParseException if there was a problem parsing the HTTP response.
     * @throws VonageMethodFailedException if there was a problem executing the HTTP request.
     */
    @Override
    public RES execute(REQ request) throws VonageApiResponseException, VonageResponseParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply an appropriate authentication method (specified by {@link #getAcceptableAuthMethods()}) to the
     * provided {@link RequestBuilder}, and return the result.
     *
     * @param request A RequestBuilder which has not yet had authentication information applied.
     *
     * @return A RequestBuilder with appropriate authentication information applied
     * (may or not be the same instance as <pre>request</pre>).
     *
     * @throws VonageClientException If no appropriate {@link AuthMethod} is available.
     */
    final RequestBuilder applyAuth(RequestBuilder request) throws VonageClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RequestQueryParams normalRequestParams(RequestBuilder request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the highest priority available authentication method according to its sort key.
     *
     * @return An AuthMethod created from the accepted auth methods.
     * @throws VonageUnexpectedException If no AuthMethod is available.
     */
    protected AuthMethod getAuthMethod() throws VonageUnexpectedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets applicable authentication methods for this endpoint.
     *
     * @return The set of acceptable authentication method classes (at least one must be provided).
     */
    protected abstract Set<Class<? extends AuthMethod>> getAcceptableAuthMethods();

    /**
     * Construct and return a RequestBuilder instance from the provided request.
     *
     * @param request A request object representing input to the REST call to be made.
     *
     * @return A RequestBuilder instance representing the HTTP request to be made.
     */
    protected abstract RequestBuilder makeRequest(REQ request);

    /**
     * Construct a response object representing the contents of the HTTP response returned from the Vonage API.
     *
     * @param response An HttpResponse returned from the Vonage API.
     *
     * @return The unmarshalled result of the REST call.
     *
     * @throws IOException if a problem occurs parsing the response.
     */
    protected abstract RES parseResponse(HttpResponse response) throws IOException;
}
