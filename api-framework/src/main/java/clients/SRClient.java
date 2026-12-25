package clients;

import config.ConfigManager;
import core.RequestBuilder;
import core.ResponseBuilder;
import io.restassured.response.Response;
import utils.FileUtils;

public class SRClient {

    public void getSRDetails(
            String payloadFile,
            String srNumber) {



        String requestBody =
    		    FileUtils.readFile(
    		        "payloads/" + payloadFile
    		    );


        RequestBuilder.initRequest(
                ConfigManager.getRequired("crmBaseUrl"),
                ConfigManager.getRequired(
                        "getSRDetailsServiceName"
                ),
                null,
                ConfigManager.getRequired(
                        "getSRDetailsChannelId"
                ),
                null
        );


        String endpoints = ConfigManager.getRequired(
                "getSRDetailsEndpoint"
        );

        if (endpoints.isEmpty()) {
        	endpoints = "/api/v1/crm/sr/getSRDetails";

    	}

        Response response =
                RequestBuilder.getRequest()
                        .body(requestBody)
                        .when()
                        .post(endpoints)
                        .then()
                        .extract()
                        .response();

        ResponseBuilder.setResponse(response);
    }
}
