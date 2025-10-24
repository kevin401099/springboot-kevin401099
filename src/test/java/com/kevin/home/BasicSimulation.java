package com.kevin.home;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;
import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class BasicSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080") // Base URL for the Spring Boot application
            .acceptHeader("application/json");

    ScenarioBuilder scn = scenario("BasicSimulation")
            .exec(http("Get Books")
                    .get("/books") // Replace with your Spring Boot endpoint
                    .check(status().is(200))
            )
            .pause(5); // Pause for 5 seconds

    {
        setUp(
                scn.injectOpen(atOnceUsers(10)) // Inject 10 users at once
        ).protocols(httpProtocol);
    }
}
