package step_definitions.hooks;

import browser.BrowserManager;
import io.cucumber.java.*;

public class Hooks {
    private final BrowserManager browserManager;

    public Hooks(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @BeforeAll
    public  static  void beforeAll() {
        System.out.println("\nExecuting test suite...");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("\nFinished executing the test suite!");
    }

    @Before
    public void setup() {
        browserManager.setUp();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()){
            byte[] screenshot = browserManager.takeScreenshot();
            scenario.attach(screenshot, "image/png", "screenshot");
        }
        browserManager.tearDown();
    }
}
