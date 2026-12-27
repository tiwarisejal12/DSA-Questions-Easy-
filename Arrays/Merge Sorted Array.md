# 88. Merge Sorted Array

**Problem:** Merge two sorted arrays into one sorted array in non-decreasing order.

### Algorithm

1. Initialize three pointers:
   - `i = m - 1` → Last actual element of nums1.
   - `j = n - 1` → Last element of nums2.
   - `k = m + n - 1` → Last index of nums1.

2. Compare the elements at `nums1[i]` and `nums2[j]`.

3. If `nums1[i]` is greater:
   - Place `nums1[i]` at `nums1[k]`.
   - Decrement `i`.

4. Otherwise:
   - Place `nums2[j]` at `nums1[k]`.
   - Decrement `j`.

5. Decrement `k` after every comparison.

6. Repeat until one array becomes empty.

7. Copy the remaining elements of nums2 into nums1.

8. The final array will be sorted in non-decreasing order.

### Example

**Input:**
```text
nums1 = [1,2,3,0,0,0]
nums2 = [1,2,3]
m = 3
n = 3
```

**Output:**
```text
[1,1,2,2,3,3]
```

### Approach
- Two Pointers
- In-place Modification
- Comparison

### Complexity Analysis

- Time Complexity: O(m + n)
- Space Complexity: O(1)
