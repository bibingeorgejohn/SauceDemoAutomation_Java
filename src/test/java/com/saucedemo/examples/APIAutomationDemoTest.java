package com.saucedemo.examples;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class APIAutomationDemoTest {

    private HttpServer server;

    @BeforeClass
    public void setupAPI() throws IOException {
        // Start an embedded HTTP server on a random free port for offline-capable, hermetic testing
        server = HttpServer.create(new InetSocketAddress(0), 0);

        // Handler for GET /api/users/2
        server.createContext("/api/users/2", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                    String responseBody = "{"
                            + "\"data\": {"
                            + "\"id\": 2,"
                            + "\"email\": \"janet.weaver@reqres.in\","
                            + "\"first_name\": \"Janet\","
                            + "\"last_name\": \"Weaver\","
                            + "\"avatar\": \"https://reqres.in/img/faces/2-image.jpg\""
                            + "}"
                            + "}";
                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.sendResponseHeaders(200, responseBody.getBytes().length);
                    OutputStream os = exchange.getResponseBody();
                    os.write(responseBody.getBytes());
                    os.close();
                } else {
                    exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                }
            }
        });

        // Handler for POST /api/users
        server.createContext("/api/users", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                    String responseBody = "{"
                            + "\"name\": \"John Doe\","
                            + "\"job\": \"Automation Lead\","
                            + "\"id\": \"123\","
                            + "\"createdAt\": \"2026-06-04T00:00:00Z\""
                            + "}";
                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.sendResponseHeaders(201, responseBody.getBytes().length);
                    OutputStream os = exchange.getResponseBody();
                    os.write(responseBody.getBytes());
                    os.close();
                } else {
                    exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                }
            }
        });

        server.start();
        int localPort = server.getAddress().getPort();
        
        // Point REST Assured to the local mock server
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = localPort;
    }

    @AfterClass(alwaysRun = true)
    public void teardownAPI() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test(description = "Verify GET request to retrieve user profile")
    public void testGetUserProfile() {
        given()
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("data.id", equalTo(2))
            .body("data.email", equalTo("janet.weaver@reqres.in"))
            .body("data.first_name", equalTo("Janet"))
            .body("data.last_name", equalTo("Weaver"))
            .body("data.avatar", notNullValue());
    }

    @Test(description = "Verify POST request to create a new user profile")
    public void testCreateUserProfile() {
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("name", "John Doe");
        requestParams.put("job", "Automation Lead");

        given()
            .contentType(ContentType.JSON)
            .body(requestParams)
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .contentType(ContentType.JSON)
            .body("name", equalTo("John Doe"))
            .body("job", equalTo("Automation Lead"))
            .body("id", notNullValue())
            .body("createdAt", notNullValue());
    }
}
