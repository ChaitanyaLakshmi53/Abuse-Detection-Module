import java.util.HashMap;
import java.util.Map;

public class AbuseDetector {

    private Map<String, Integer> scores =
            new HashMap<>();

    public void addScore(
            String ip,
            int points
    ) {

        scores.put(
                ip,
                scores.getOrDefault(ip, 0)
                        + points
        );
    }

    public int getScore(String ip) {

        return scores.getOrDefault(ip, 0);
    }

    public boolean isBlocked(String ip) {

        return getScore(ip) >= 100;
    }
}