package za.co.reegz.ai.tools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import za.co.reegz.ai.repo.UserRepository;

@Service
@Slf4j
public class ToolsService {

    private final UserRepository repo;

    public ToolsService(UserRepository repo) {
        this.repo = repo;
    }

    @Tool(name = "checkUsername",
            description = "Check if a username exists in the in-memory database. Returns a sentence with the result.")
    public String checkUsername(String username) {
        log.debug("checkUsername called with username {}", username);
        boolean exists = repo.exists(username);
        return exists
                ? "✅ Username '" + username + "' exists."
                : "❌ Username '" + username + "' does not exist.";
    }

    @Tool(name = "getUserStats",
            description = "Return dummy statistics for the given username as JSON (lastLogin, profileAgeDays, loginCount, exists).")
    public Object getUserStats(String username) {
        log.debug("getUserStats called with username {}", username);
        return repo.dummyStats(username); // Spring will serialize Map->JSON
    }
}
