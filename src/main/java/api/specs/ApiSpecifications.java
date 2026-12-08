
package api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

public class ApiSpecifications {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri("https://opensource-demo.orangehrmlive.com")
                .setBasePath("/web/index.php/api/v2/pim/employees")
                .setContentType(ContentType.JSON)
                .build();
    }
}
