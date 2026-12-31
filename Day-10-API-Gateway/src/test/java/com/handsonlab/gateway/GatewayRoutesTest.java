package com.handsonlab.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class GatewayRoutesTest {

    @Autowired
    private RouteDefinitionLocator routeDefinitions;

    @Test
    void routesEachApiPrefixToItsDiscoveredService() {
        Map<String, RouteDefinition> routes = routeDefinitions.getRouteDefinitions().collectList().block()
                .stream().collect(Collectors.toMap(RouteDefinition::getId, Function.identity()));

        assertEquals("lb://student-service", routes.get("student-service").getUri().toString());
        assertEquals("lb://course-service", routes.get("course-service").getUri().toString());
        assertEquals("lb://marks-service", routes.get("marks-service").getUri().toString());
    }
}
