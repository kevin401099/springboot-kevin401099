package com.kevin.home;

import io.gatling.app.Gatling;
import io.gatling.core.config.GatlingPropertiesBuilder;
import org.junit.jupiter.api.Test;

public class GatlingTest {

    @Test
    public void runGatlingSimulation() {
        GatlingPropertiesBuilder props = new GatlingPropertiesBuilder();
        props.simulationClass(BasicSimulation.class.getName());
        
        Gatling.fromMap(props.build());
    }
}