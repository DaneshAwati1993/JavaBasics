package Problem_Solving;

import java.util.*;

public class Problem_1 {

	
	    public static String MinWindowSubstring(String[] strArr) {
	        
	    	// N = main string, K = characters to find
	        String N = strArr[0];
	        String K = strArr[1];

	        // Map to store required characters and their counts
	        Map<Character, Integer> need = new HashMap<>();
	        for (char c : K.toCharArray()) {
	            need.put(c, need.getOrDefault(c, 0) + 1);
	        }

	        // Map to store characters in the current window
	        Map<Character, Integer> have = new HashMap<>();

	        // Number of characters that meet the required frequency
	        int haveCount = 0;
	        int required = need.size(); // Total unique characters to match

	        int left = 0;               // Left boundary of the window
	        int minLen = Integer.MAX_VALUE; // Track minimum window length
	        int start = 0;              // Start index of the smallest valid window

	        // Expand the right side of the window
	        for (int right = 0; right < N.length(); right++) {
	            char c = N.charAt(right);

	            // If the current char is one we need, count it
	            if (need.containsKey(c)) {
	                have.put(c, have.getOrDefault(c, 0) + 1);

	                // When count matches required frequency, increment haveCount
	                if (have.get(c).intValue() == need.get(c).intValue()) {
	                    haveCount++;
	                }
	            }

	            // Try to shrink window from the left while it's valid
	            while (haveCount == required) {
	                // Update result if we found a smaller valid window
	                if (right - left + 1 < minLen) {
	                    minLen = right - left + 1;
	                    start = left;
	                }

	                // Try removing the leftmost character
	                char leftChar = N.charAt(left);
	                if (need.containsKey(leftChar)) {
	                    have.put(leftChar, have.get(leftChar) - 1);

	                    // If a required char frequency falls below needed count
	                    if (have.get(leftChar) < need.get(leftChar)) {
	                        haveCount--;
	                    }
	                }

	                // Move left pointer forward to shrink window
	                left++;
	            }
	        }

	        // If minLen was never updated, return empty string
	        return minLen == Integer.MAX_VALUE ? "" : N.substring(start, start + minLen);
	    }

	    // --- Example test cases ---
	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);

	        // --- Take full manual input from user ---
	        System.out.println("Enter main string (N): ");
	        String mainString = sc.nextLine().trim();

	        System.out.println("Enter characters string (K): ");
	        String charString = sc.nextLine().trim();

	        String[] strArr = {mainString, charString};

	        // --- Compute and display result ---
	        String result = MinWindowSubstring(strArr);
	        System.out.println("\nSmallest substring that contains all characters: " + result);
	}

}
