
package api.clients;

import io.restassured.filter.cookie.CookieFilter;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

// Import EmployeeRequest from your actual model package

public class PimApiClient {

    // Create Employee through API
    public static String createEmployeeViaApi(
            EmployeeRequest empPayload,
            CookieFilter sessionFilter) {

        return given()

            .baseUri(
                "https://opensource-demo.orangehrmlive.com"
            )

            .basePath(
                "/web/index.php/api/v2/pim/employees"
            )

            .filter(sessionFilter)

            .contentType(ContentType.JSON)

            .body(empPayload)

        .when()

            .post()

        .then()

            .statusCode(200)

            .extract()

            .jsonPath()
            .getString("data.empNumber");
    }
}
