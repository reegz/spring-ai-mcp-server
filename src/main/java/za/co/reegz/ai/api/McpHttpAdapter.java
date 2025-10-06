package za.co.reegz.ai.api;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.NotBlank;
import za.co.reegz.ai.tools.ToolsService;

@RestController
@RequestMapping("/mcp")
@Validated
public class McpHttpAdapter {

    private final ToolsService tools;

    public McpHttpAdapter(ToolsService tools) {
        this.tools = tools;
    }

    record CheckUserRequest(@NotBlank String username) {}

    @PostMapping("/user/check")
    public ResponseEntity<String> check(@RequestBody CheckUserRequest req) {
        return ResponseEntity.ok(tools.checkUsername(req.username()));
    }

    @GetMapping("/user/{username}/stats")
    public ResponseEntity<Object> stats(@PathVariable String username) {
        return ResponseEntity.ok(tools.getUserStats(username));
    }
}
