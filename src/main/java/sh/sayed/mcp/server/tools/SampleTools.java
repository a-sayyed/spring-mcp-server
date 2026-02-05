package sh.sayed.mcp.server.tools;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

/**
 * Sample MCP tools to demonstrate tool registration.
 * This resolves the "No tool methods found" warning.
 */
@Component
public class SampleTools {

  @McpTool(description = "Get a greeting message for a given name")
  public String greet(String name) {
    return "Hello, " + name + "!";
  }

  @McpTool(description = "Add two numbers together")
  public int add(int a, int b) {
    return a + b;
  }

  @McpTool(description = "Get the current server status")
  public ServerStatus getStatus() {
    return new ServerStatus("running", System.currentTimeMillis());
  }

  public record ServerStatus(String status, long timestamp) {}
}