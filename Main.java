public class Main {

    public static void main(String[] args) {

        RateLimiter limiter =
                new RateLimiter();

        AbuseDetector detector =
                new AbuseDetector();

        DistributedAttackDetector
                attackDetector =
                new DistributedAttackDetector();

        String ip = "192.168.1.1";
        String endpoint = "/login";

        for (int i = 1; i <= 15; i++) {

            boolean allowed =
                    limiter.allowRequest(ip);

            attackDetector
                    .trackRequest(endpoint);

            if (!allowed) {

                detector.addScore(ip, 20);

                System.out.println(
                        "Blocked request: "
                                + i
                );
            }
            else {

                System.out.println(
                        "Allowed request: "
                                + i
                );
            }
        }

        System.out.println(
                "Abuse Score: "
                        + detector
                        .getScore(ip)
        );

        if (detector.isBlocked(ip)) {

            System.out.println(
                    "User blocked!"
            );
        }

        if (attackDetector
                .isUnderAttack(endpoint)) {

            System.out.println(
                    "Distributed attack detected!"
            );
        }
    }
}