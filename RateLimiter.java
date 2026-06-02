import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private static final int LIMIT = 10;
    private static final long TIME_WINDOW = 60000;

    private Map<String, RequestData> requestMap =
            new HashMap<>();

    public boolean allowRequest(String ip) {

        long currentTime =
                System.currentTimeMillis();

        RequestData data =
                requestMap.getOrDefault(
                        ip,
                        new RequestData()
                );

        if (currentTime - data.startTime
                > TIME_WINDOW) {

            data.requestCount = 0;
            data.startTime = currentTime;
        }

        if (data.requestCount >= LIMIT) {
            return false;
        }

        data.requestCount++;
        requestMap.put(ip, data);

        return true;
    }
}