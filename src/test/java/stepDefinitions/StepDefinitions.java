package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefinitions extends Utils {

	RequestSpecification req1;
	ResponseSpecification resspec;
	Response googlepostres;
	TestDataBuild data = new TestDataBuild();
	String googlepostresponse;
	String place_id;
	
@Given("Add Place Payload with {string} {string} {string}")
public void add_place_payload_with(String name, String language, String address) throws IOException {
    // Write code here that turns the phrase above into concrete actions
	try {
		req1 =given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}    
}

@When("user calls {string} with {string} http request")
public void user_calls_with_http_request(String resource, String method) {
    
    APIResources resourceAPI = APIResources.valueOf(resource);
    
    // Create a generic spec without the hardcoded status code check
    resspec = new ResponseSpecBuilder().expectContentType(ContentType.JSON).build();

    if(method.equalsIgnoreCase("POST")) {
        googlepostres = req1.when().post(resourceAPI.getResource());
    } else if(method.equalsIgnoreCase("GET")) {
        googlepostres = req1.when().get(resourceAPI.getResource());
    }
    
    // Extract response after the call
    googlepostres = googlepostres.then().spec(resspec).extract().response();
    
    System.out.println("Executed " + method + " for " + resource);
}



@Then("I should receive a response with status code {int}")
public void i_should_receive_a_response_with_status_code(Integer num) {
    // Write code here that turns the phrase above into concrete actions
	assertEquals(googlepostres.getStatusCode(), (int)num); 
    
}



@Then("{string} in response body is {string}")
public void in_response_body_is(String keyValue, String ExpectedValue) {
    googlepostresponse = googlepostres.asString();
     
        // Compare the ACTUAL value from JSON to the EXPECTED value from the Feature file
    assertEquals(getJsonPath(googlepostres, keyValue), ExpectedValue);
        System.out.println("Validated " + keyValue + " is: " + keyValue + " "
        		+ "in the response body and it matches the expected value: " + ExpectedValue);
}

@Then("verify place_id generated and maps to {string} using {string} response")
public void verify_place_id_generated_and_maps_to_using_response(String name, String resource) throws IOException {
    // Write code here that turns the phrase above into concrete actions
	// 1. Get ID from previous response
    place_id = getJsonPath(googlepostres, "place_id");
        // 2. USE req1 (matching your @Given step)
    req1 = given().spec(requestSpecification()).queryParam("place_id", place_id);
        // 3. This will now use the req1 we just built
    user_calls_with_http_request(resource, "GET");
        // 4. Validate
    String actualName = getJsonPath(googlepostres, "name");
    assertEquals(actualName, name);
}


@Then("delete place_id generated and delete the {string} using {string} response")
public void delete_place_id_generated_and_delete_the_using_response(String name, String resource) throws IOException {
    // Write code here that turns the phrase above into concrete actions
	req1 = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	user_calls_with_http_request(resource, "POST");
		 String deleteResponse = googlepostres.asString();
	 System.out.println("Delete response is: " + deleteResponse);
}




}
