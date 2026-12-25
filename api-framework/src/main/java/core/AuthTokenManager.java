package core;

import config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.LoggerUtils;

import java.time.Instant;

public final class AuthTokenManager {

	/*
	 * Prevents multiple parallel test threads from generating a token at the same
	 * time.
	 */
	private static final Object TOKEN_LOCK = new Object();

	/*
	 * Cached access token.
	 */
	private static volatile String accessToken;

	/*
	 * Time until which the cached token can be used.
	 */
	private static volatile Instant tokenExpiry = Instant.EPOCH;

	/*
	 * Refresh token 30 seconds before actual expiration.
	 */
	private static final long EXPIRY_BUFFER_SECONDS = 30L;

	private AuthTokenManager() {
		// Prevent object creation
	}

	/**
	 * Returns a valid OAuth access token.
	 *
	 * If the cached token is valid, the cached value is returned. If the token is
	 * missing or expired, a new token is generated.
	 *
	 * @return access token without the "Bearer " prefix
	 */
	public static String getAccessToken() {

		if (isTokenValid()) {
			return accessToken;
		}

		synchronized (TOKEN_LOCK) {

			/*
			 * Check again after entering the synchronized block. Another thread may have
			 * already generated the token.
			 */
			if (!isTokenValid()) {
				generateAccessToken();
			}
		}

		if (accessToken == null || accessToken.trim().isEmpty()) {

			throw new IllegalStateException("Access token could not be generated");
		}

		return accessToken;
	}

	/**
	 * Determines whether the cached access token is still usable.
	 */
	private static boolean isTokenValid() {

		return accessToken != null && !accessToken.trim().isEmpty() && Instant.now().isBefore(tokenExpiry);
	}

	/**
	 * Generates a new access token using OAuth client credentials.
	 */
	private static void generateAccessToken() {

		String tokenUrl = ConfigManager.getRequired("tokenUrl");

		String clientId = ConfigManager.getRequired("clientId");

		String clientSecret = ConfigManager.getRequired("clientSecret");

		String tokenScope = ConfigManager.get("tokenScope");

		boolean relaxedSsl = ConfigManager.getBoolean("relaxedSsl", false);

		LoggerUtils.info("Generating OAuth access token");

		RestAssuredConfig tokenConfiguration = RestAssured.config();

		if (relaxedSsl) {

			tokenConfiguration = tokenConfiguration.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		}

		RequestSpecification tokenRequest = RestAssured.given().config(tokenConfiguration).auth().preemptive()
				.basic(clientId, clientSecret).contentType("application/x-www-form-urlencoded")
				.accept("application/json").formParam("grant_type", "client_credentials");

		/*
		 * Add scope only when configured.
		 */
		if (tokenScope != null && !tokenScope.trim().isEmpty()) {

			tokenRequest.formParam("scope", tokenScope.trim());
		}

		Response tokenResponse;

		try {
			tokenResponse = tokenRequest.when().post(tokenUrl).then().extract().response();

		} catch (Exception exception) {

			LoggerUtils.error("Unable to call OAuth token endpoint: " + exception.getMessage());

			throw new IllegalStateException("OAuth token API invocation failed", exception);
		}

		validateTokenResponse(tokenResponse);

		String generatedToken = tokenResponse.jsonPath().getString("access_token");

		Number expiresInValue = tokenResponse.jsonPath().get("expires_in");

		if (generatedToken == null || generatedToken.trim().isEmpty()) {

			throw new IllegalStateException("OAuth response does not contain " + "a valid access_token."
					+ "\nResponse: " + tokenResponse.asString());
		}

		long expiresInSeconds = expiresInValue == null ? 300L : expiresInValue.longValue();

		/*
		 * Prevent negative or zero expiry calculations.
		 */
		long usableTokenLifetime = Math.max(expiresInSeconds - EXPIRY_BUFFER_SECONDS, 1L);

		accessToken = removeBearerPrefix(generatedToken.trim());

		tokenExpiry = Instant.now().plusSeconds(usableTokenLifetime);

		LoggerUtils.info(
				"OAuth access token generated successfully. " + "Reported expiry: " + expiresInSeconds + " seconds.");
	}

	/**
	 * Validates the OAuth token endpoint response.
	 */
	private static void validateTokenResponse(Response tokenResponse) {

		if (tokenResponse == null) {

			throw new IllegalStateException("OAuth token response is null");
		}

		int statusCode = tokenResponse.getStatusCode();

		if (statusCode < 200 || statusCode >= 300) {

			String responseBody;

			try {
				responseBody = tokenResponse.asPrettyString();
			} catch (Exception exception) {
				responseBody = tokenResponse.asString();
			}

			LoggerUtils.error("OAuth token generation failed. " + "HTTP status: " + statusCode);

			throw new IllegalStateException(
					"OAuth token generation failed." + "\nHTTP status: " + statusCode + "\nResponse: " + responseBody);
		}
	}

	/**
	 * Removes the Bearer prefix if the token endpoint unexpectedly returns it with
	 * the token.
	 */
	private static String removeBearerPrefix(String token) {

		if (token.regionMatches(true, 0, "Bearer ", 0, "Bearer ".length())) {

			return token.substring("Bearer ".length()).trim();
		}

		return token;
	}

	/**
	 * Clears the cached token.
	 *
	 * The next getAccessToken() call will generate a new token.
	 */
	public static void clearToken() {

		synchronized (TOKEN_LOCK) {

			accessToken = null;
			tokenExpiry = Instant.EPOCH;
		}

		LoggerUtils.info("Cached OAuth access token cleared");
	}

	/**
	 * Returns true when a usable token is cached. Useful for debugging without
	 * exposing the token.
	 */
	public static boolean hasValidToken() {
		return isTokenValid();
	}
}
