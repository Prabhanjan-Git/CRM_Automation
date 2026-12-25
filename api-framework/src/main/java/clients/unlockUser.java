package clients;

import config.ConfigManager;
import core.RequestBuilder;
import core.ResponseBuilder;
import io.restassured.response.Response;
import utils.FileUtils;

public class unlockUser {

	public static void unlockUserApi(String payloadFile) {

		String requestBody = FileUtils.readFile("payloads/" + payloadFile);

		RequestBuilder.initRequest(ConfigManager.getRequired("crmBaseUrl"),
				ConfigManager.getRequired("unlockUserServiceName"), null,
				ConfigManager.getRequired("unlockUserChannelId"), null);

		String endpoints = ConfigManager.getRequired("unlockUserChannelId");

		if (endpoints.isEmpty()) {
			endpoints = "/api/v1/cmn/users/resetpwd";

		}

		Response response = RequestBuilder.getRequest().body(requestBody).when().post(endpoints).then().extract()
				.response();

		ResponseBuilder.setResponse(response);
	}
}
