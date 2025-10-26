package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class info {

    @Before
    public void before() {
        System.out.println("before scenario start");
    }

    @After
    public void after() {
        System.out.println("after scenario start");
    }

    @After("@regression")
    public void afterScenario() {
        System.out.println("after scenario complete");
    }
}
