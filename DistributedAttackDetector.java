import java.util.HashMap;
import java.util.Map;

public class DistributedAttackDetector {

    private Map<String, Integer>
            endpointTraffic =
            new HashMap<>();

    public void trackRequest(
            String endpoint
    ) {

        endpointTraffic.put(
                endpoint,
                endpointTraffic.getOrDefault(
                        endpoint,
                        0
                ) + 1
        );
    }

    public boolean isUnderAttack(
            String endpoint
    ) {

        return endpointTraffic
                .getOrDefault(endpoint, 0)
                > 50;
    }
}