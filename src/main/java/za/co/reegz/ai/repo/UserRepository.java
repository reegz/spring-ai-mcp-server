package za.co.reegz.ai.repo;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class UserRepository {

    private final Set<String> users = new HashSet<>();

    @PostConstruct
    void loadFromFile() {
        try (var in = getClass().getResourceAsStream("/users.txt")) {
            if (in == null) return;
            try (var br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                br.lines()
                        .map(String::trim)
                        .filter(s -> !s.isBlank() && !s.startsWith("#"))
                        .forEach(users::add);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load users.txt", e);
        }
    }

    public boolean exists(String username) {
        return users.contains(username.toLowerCase(Locale.ROOT));
    }

    public Map<String, Object> dummyStats(String username) {
        var now = Instant.now();
        var days = ThreadLocalRandom.current().nextInt(1, 800);
        var loginCount = ThreadLocalRandom.current().nextInt(1, 200);

        Map<String, Object> m = new LinkedHashMap<>();
        m.put("username", username);
        m.put("exists", exists(username));
        m.put("lastLogin", now.minusSeconds(ThreadLocalRandom.current().nextLong(3600, 3600L * 24 * 14)).toString());
        m.put("profileAgeDays", days);
        m.put("loginCount", loginCount);
        return m;
    }
}
