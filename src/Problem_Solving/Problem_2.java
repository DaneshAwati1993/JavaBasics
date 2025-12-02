package Problem_Solving;

import java.util.*;

public class Problem_2 {
	

	    public static String TreeConstructor(String[] strArr) {
	        // Map to track number of children for each parent
	        Map<Integer, Integer> parentCount = new HashMap<>();
	        // Set to track unique child nodes (to detect multiple parents)
	        Set<Integer> children = new HashSet<>();

	        for (String s : strArr) {
	            // Remove parentheses and split the pair
	            s = s.replaceAll("[()]", "");
	            String[] parts = s.split(",");
	            int child = Integer.parseInt(parts[0]);
	            int parent = Integer.parseInt(parts[1]);

	            // ✅ Rule 1: Each child must have exactly one parent
	            if (children.contains(child)) {
	                return "false"; // child already has a parent → invalid tree
	            }
	            children.add(child);

	            // ✅ Rule 2: Each parent can have at most two children
	            parentCount.put(parent, parentCount.getOrDefault(parent, 0) + 1);
	            if (parentCount.get(parent) > 2) {
	                return "false"; // parent has more than 2 children → invalid binary tree
	            }
	        }

	        // ✅ Rule 3 (optional validation): Ensure only one root (node that is never a child)
	        // Collect all unique nodes
	        Set<Integer> allNodes = new HashSet<>(children);
	        allNodes.addAll(parentCount.keySet());

	        // Find potential roots = nodes that are not children of anyone
	        int rootCount = 0;
	        for (int node : allNodes) {
	            if (!children.contains(node)) {
	                rootCount++;
	            }
	        }

	        // There must be exactly one root
	        if (rootCount != 1) {
	            return "false";
	        }

	        // All rules satisfied → valid binary tree
	        return "true";
	    }

	    // --- Test cases ---
	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the number of pairs:");
	        int n = sc.nextInt();
	        sc.nextLine(); // consume leftover newline

	        String[] strArr = new String[n];
	        System.out.println("Enter each pair in format (child,parent):");
	        for (int i = 0; i < n; i++) {
	            System.out.print("Pair " + (i + 1) + ": ");
	            strArr[i] = sc.nextLine().trim();
	        }

	        // Call the function and print result
	        String result = TreeConstructor(strArr);
	        System.out.println("\nOutput: " + result);
	    }

}
