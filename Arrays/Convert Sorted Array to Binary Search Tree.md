## Algorithm: Convert Sorted Array to Binary Search Tree

**Problem:** Convert a sorted array into a Height-Balanced Binary Search Tree (BST).

### Steps:

1. Initialize `start = 0` and `end = nums.length - 1`.
2. Find the middle index using `mid = (start + end) / 2`.
3. Create a root node using `nums[mid]`.
4. Recursively construct the left subtree using elements from `start` to `mid - 1`.
5. Recursively construct the right subtree using elements from `mid + 1` to `end`.
6. If `start > end`, return `null` (base condition).
7. Return the root node.

### Example:

**Input:**
`nums = [0, 1, 2, 4, 5, 6, 8]`

**Output:**

```text
          4
        /   \
       1     6
      / \   / \
     0   2 5   8
```

### Explanation:

- The middle element `4` becomes the root.
- The left subtree is created from `[0, 1, 2]`.
- The right subtree is created from `[5, 6, 8]`.
- The same process is repeated recursively until all elements are added.

### Complexity Analysis:

- **Time Complexity:** O(n)
- **Space Complexity:** O(log n) for the recursion stack in a balanced tree.

**Concepts Used:** Recursion, Binary Search Tree, Divide and Conquer.
