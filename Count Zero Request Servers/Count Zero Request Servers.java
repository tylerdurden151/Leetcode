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
        //////////
        /*
        n       ->    Total number of servers
        logs[i][0] -> Server ID
        logs[i][1] -> Request timestamp
        x       ->    Time window length parameter
        queries ->    Times at which we check servers
        */
        /*  1. Sort the logs by request time.
            2. Sort the query indices by query time.
            3. Add requests entering the sliding window.
            4. Remove requests leaving the sliding window.
            5. Subtract active servers from total servers.
        */
        Arrays.sort(logs, (row1, row2) -> Integer.compare(row1[1], row2[1]));

        Integer[] order = new Integer[queries.length];

        for (int i = 0; i < queries.length; i++)
            order[i] = i;

        Arrays.sort(order, (a, b) -> queries[a] - queries[b]);

        int[] count = new int[n + 1];
        int[] result = new int[queries.length];

        int left = 0, right = 0, active = 0;

        for (int i : order) {
            int time = queries[i];

            // Add requests
            while (right < logs.length && logs[right][1] <= time) {
                int server = logs[right][0];

                count[server]++;
                if (count[server] == 1)
                    active++;

                right++;
            }

            // Remove expired requests
            while (left < right && logs[left][1] < time - x) {
                int server = logs[left][0];

                count[server]--;
                if (count[server] == 0)
                    active--;

                left++;
            }

            result[i] = n - active;
        }

        return result;
    }
}