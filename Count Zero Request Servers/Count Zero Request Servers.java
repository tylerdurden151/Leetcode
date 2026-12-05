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
        logs[i][0] -> Server ID {serverID, requestTime}
        logs[i][1] -> Request timestamp {serverID, requestTime}
        x       ->    Time window length parameter
        queries ->    Times at which we check servers

        In plain English:
        - Server 1 received a request at second 3.
        - Server 2 received a request at second 6.
        - Server 1 received another request at second 5.
        Server 3 has never received a request.
       
        int x — How far back to look
       
        The formula for our time window is: [query - x, query]
        int[] queries — When to check : queries = {10, 11};
       
        This is essentially asking us two questions:

        Question 1: At second 10, how many servers received zero requests within the last five seconds?

        Question 2: At second 11, how many servers received zero requests within the last five seconds?

        We need to return an answer for each question.
        */
        /*  1. Sort the logs by request time.
            2. Sort the query indices by query time.
            3. Add requests entering the sliding window.
            4. Remove requests leaving the sliding window.
            5. Subtract active servers from total servers.
        */
       // sorting allows us to solve it much more efficiently without repeatedly searching through every log
       // This compares the rows not the columns, two are compared at a time.
        Arrays.sort(logs, (row1, row2) -> Integer.compare(row1[1], row2[1]));

        // Java does not allow custom comparators when sorting a primitive int[] array.
        Integer[] order = new Integer[queries.length];
        // copy the indices of the queries into the order array
        for (int i = 0; i < queries.length; i++)
            order[i] = i;

        Arrays.sort(order, (a, b) -> queries[a] - queries[b]);

        // Number of requests per server within the window
        int[] count = new int[n + 1];
        int[] result = new int[queries.length];

        // active = Number of servers with at least one request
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