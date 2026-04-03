// package com.example.productservice; // Make sure this matches your folder structure

// import static org.hamcrest.Matchers.is;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.boot.test.web.server.LocalServerPort;
// import org.springframework.http.HttpStatus;

// import com.example.productservice.dto.ProductRequestDTO; // IMPORTANT: Must be this exact import

// import io.restassured.RestAssured;
// import static io.restassured.RestAssured.given;
// import io.restassured.http.ContentType;

// // Use RANDOM_PORT to avoid port conflicts
// @SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
// public class ProductControllerTest {

//     @LocalServerPort
//     private int port;

//     @BeforeEach
//     public void setup() {
//         // Force RestAssured to use the dynamic port Spring just assigned
//         RestAssured.port = port;
//         RestAssured.baseURI = "http://localhost";
//     }

//     private ProductRequestDTO createValidRequest() {
//         ProductRequestDTO dto = new ProductRequestDTO();
//         dto.setName("Test Product");
//         dto.setDescription("Test Description");
//         dto.setPrice(100.0);
//         dto.setQuantity(10);
//         return dto;
//     }

//     @Test
//     public void testGetAllProducts() {
//         given()
//         .when()
//             .get("/api/products")
//         .then()
//             .statusCode(HttpStatus.OK.value());
//     }

//     @Test
//     public void testCreateProduct() {
//         given()
//             .contentType(ContentType.JSON)
//             .body(createValidRequest())
//         .when()
//             .post("/api/products")
//         .then()
//             .statusCode(HttpStatus.CREATED.value())
//             .body("name", is("Test Product"));
//     }

//     @Test
//     public void testPagination() {
//         given()
//             .queryParam("page", 0)
//             .queryParam("size", 5)
//         .when()
//             .get("/api/products/page")
//         .then()
//             .statusCode(HttpStatus.OK.value());
//     }
// }
