
package api.clients;

import java.util.Map;

import api.models.EmployeeRequest;
import api.specs.ApiSpecifications;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PimApiClient {

    public static Response createEmployeeViaApi(
            EmployeeRequest empPayload,
            Map<String, String> sessionCookies) {

        return given()
                .spec(ApiSpecifications.getRequestSpec())
                .cookies(sessionCookies)
                .body(empPayload)
        .when()
                .post()
        .then()
                .extract()
                .response();
    }

public static Response getEmployee(
        int empNumber,
        String accessToken) {

    return given()
            .spec(ApiSpecifications.getRequestSpec())
            .auth()
            .oauth2(accessToken)
    .when()
            .get("/" + empNumber)
    .then()
            .extract()
            .response();
}

}
