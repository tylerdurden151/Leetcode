import java.util.*;

class AuthenticationManager {
    private final int ttl;
    private final LinkedHashMap<String, Integer> sessionsMap = new LinkedHashMap<>();

    public AuthenticationManager(int timeToLive) {
        ttl = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        removeExpiredTokens(currentTime);
        // .put() method adds a key-value pair to the map or updates an existing key's value.
        // same as sessionsMap[tokenId] = currentTime + ttl;
        sessionsMap.put(tokenId, currentTime + ttl);
    }

    public void renew(String tokenId, int currentTime) {
        removeExpiredTokens(currentTime);

        // attempts to remove the specific token we want to renew from the sessionsMap. 
        // If that token doesn't exist, exit the function.
        if (sessionsMap.remove(tokenId) == null)
            return;
        // same as sessionsMap[tokenId] = currentTime + ttl;
        sessionsMap.put(tokenId, currentTime + ttl);
    }

    public int countUnexpiredTokens(int currentTime) {
        removeExpiredTokens(currentTime);
        // Same as return sessionsMap.Count;
        return sessionsMap.size();
    }

    private void removeExpiredTokens(int currentTime) {

        // Interface for traversing a collection
        // Big O (1) for hasNext() and next() methods
        Iterator<Integer> iterator = sessionsMap.values().iterator();

        // hasNext() Checks if another element exits
        // next() Returns the next element in the iteration
        // we want to traverse the collection and remove expired tokens while traversing it.
        while (iterator.hasNext() && iterator.next() <= currentTime)
            // removes the entire key-value pair from sessionsMap
            iterator.remove();
    }
}