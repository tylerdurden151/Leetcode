import java.util.*;

class AuthenticationManager {
    private final int ttl;
    private final Map<String, Integer> sessionsMap = new LinkedHashMap<>();

    public AuthenticationManager(int timeToLive) {
        ttl = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        removeExpiredTokens(currentTime);
        sessionsMap.put(tokenId, currentTime + ttl);
    }

    public void renew(String tokenId, int currentTime) {
        removeExpiredTokens(currentTime);

        if (sessionsMap.remove(tokenId) == null)
            return;

        sessionsMap.put(tokenId, currentTime + ttl);
    }

    public int countUnexpiredTokens(int currentTime) {
        removeExpiredTokens(currentTime);
        return sessionsMap.size();
    }

    private void removeExpiredTokens(int currentTime) {
        Iterator<Integer> iterator = sessionsMap.values().iterator();

        while (iterator.hasNext() && iterator.next() <= currentTime)
            iterator.remove();
    }
}