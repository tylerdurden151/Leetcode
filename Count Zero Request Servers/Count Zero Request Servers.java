import java.util.Arrays;
import java.util.*;
class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        // Sorting the logs based on the timestamp
        // Sliding window approach to count the number of requests in the last x seconds
        // Frequenvy map to store the number of requests for each server
        // For every query, we need to count how many 
        // Each log contains [serverId, requestTime]
        // servers received zero requests within the inclusive interval [query - x, query]

 Arrays.sort(logs, (a, b) -> a[1] - b[1]);

        int[] sorted = queries.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> active = new HashMap<>();
        HashMap<Integer, Integer> answers = new HashMap<>();

        int left = 0;
        int right = 0;

        for (int time : sorted) {

            // Add requests
            while (right < logs.length && logs[right][1] <= time) {

                int server = logs[right][0];

                active.put(server, active.getOrDefault(server, 0) + 1);

                right++;
            }

            // Remove expired requests
            while (left < right && logs[left][1] < time - x) {

                int server = logs[left][0];

                active.put(server, active.get(server) - 1);

                if (active.get(server) == 0)
                    active.remove(server);

                left++;
            }

            answers.put(time, n - active.size());
        }

        int[] result = new int[queries.length];

        for (int i = 0; i < queries.length; i++)
            result[i] = answers.get(queries[i]);

        return result;

    }
}