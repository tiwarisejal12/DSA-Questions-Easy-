**Algorithm:**

1. Create an empty HashSet to store unique elements.
2. Traverse the given array using a for-each loop.
3. Check whether the current element already exists in the HashSet using `set.contains(num)`.
4. If the element already exists, return `true`.
5. Otherwise, add the element to the HashSet using `set.add(num)`.
6. Repeat the process until all elements are checked.
7. If no duplicate is found, return `false`.

**Explanation:**

The solution uses a HashSet to find duplicate elements in an array. A HashSet stores only unique elements.

For each element, the program checks whether it is already present in the HashSet. If the element exists, it means a duplicate is found, and the method returns `true`. Otherwise, the element is added to the HashSet.

If all elements are checked without finding any duplicate, the method returns `false`.

**Example:**

Input: `nums = [1, 3, 5, 1, 9]`

Output: `true`

Explanation: The number 1 appears twice in the array.

**Complexity Analysis:**

- Time Complexity: O(n) average
- Space Complexity: O(n)
