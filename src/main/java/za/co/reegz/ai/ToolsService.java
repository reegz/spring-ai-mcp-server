package za.co.reegz.ai;

import org.springframework.ai.tool.annotation.Tool; // Spring AI tool annotation
import org.springframework.stereotype.Service;

@Service
public class ToolsService {

    private final UserRepository repo;

    public ToolsService(UserRepository repo) {
        this.repo = repo;
    }

    @Tool(name = "checkUsername",
            description = "Check if a username exists in the in-memory database. Returns a sentence with the result.")
    public String checkUsername(String username) {
        boolean exists = repo.exists(username);
        return exists
                ? "✅ Username '" + username + "' exists."
                : "❌ Username '" + username + "' does not exist.";
    }

    @Tool(name = "getUserStats",
            description = "Return dummy statistics for the given username as JSON (lastLogin, profileAgeDays, loginCount, exists).")
    public Object getUserStats(String username) {
        return repo.dummyStats(username); // Spring will serialize Map->JSON
    }
}
