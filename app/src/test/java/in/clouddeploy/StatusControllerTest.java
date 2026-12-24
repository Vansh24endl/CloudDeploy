package in.clouddeploy;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StatusControllerTest {
  private final StatusController controller = new StatusController();

  @Test void healthEndpointReturnsUp() {
    Map<String, String> result = controller.health();
    assertEquals("UP", result.get("status"));
  }

  @Test void homeEndpointIdentifiesService() {
    Map<String, Object> result = controller.home();
    assertEquals("CloudDeploy API", result.get("service"));
    assertEquals("running", result.get("status"));
  }
}
