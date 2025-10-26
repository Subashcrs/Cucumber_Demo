package testRunner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import org.testng.annotations.Test;

@RunWith(Cucumber.class)
@CucumberOptions( features=".//Features/Login.feature",
        glue="stepDefination",
        dryRun=false,
        monochrome = true,
        plugin={"pretty","html:test-output.html"
        },tags= "@regression"
)
@Test
public class TestRun {


}


