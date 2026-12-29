### Algorithm

1. Start.
2. Take an integer array `nums`.
3. Traverse the array using an outer loop.
4. Initialize `count = 0` for each element.
5. Use an inner loop to compare the current element with all elements of the array.
6. If `nums[i] == nums[j]`, increment the count.
7. After completing the inner loop, check whether `count == 1`.
8. If the condition is true, return `nums[i]`.
9. Otherwise, continue checking the next element.
10. If no unique element is found, return -1.
11. Stop.

### Steps

1. First, select an element from the array using the outer loop.
2. Initialize the count variable to zero.
3. Compare the selected element with every element using the inner loop.
4. If both elements are equal, increase the count by one.
5. Check whether the count is equal to one.
6. If count is one, return that element because it appears only once.
7. Otherwise, repeat the process for the next element.

### Example

Input: nums = {5, 7, 8, 2, 3, 5}

Output: 7

Explanation:
- 5 appears 2 times.
- 7 appears 1 time.
- 8 appears 1 time.
- 2 appears 1 time.
- 3 appears 1 time.

The first element that appears only once is 7.

### Complexity Analysis

Time Complexity: O(n²)

Space Complexity: O(1)

Approach: Brute Force Approach.
