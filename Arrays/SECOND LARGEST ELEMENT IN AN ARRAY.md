# SECOND LARGEST ELEMENT IN AN ARRAY

## 1. Algorithm

Step 1: Start.

Step 2: Declare an integer array.

Step 3: Initialize max = arr[0].

Step 4: Initialize second = Integer.MIN_VALUE.

Step 5: Start the loop from i = 1.

Step 6: Check whether arr[i] > max.

Step 7: If TRUE:
        second = max
        max = arr[i]

Step 8: Otherwise, check whether arr[i] > second AND arr[i] != max.

Step 9: If TRUE:
        second = arr[i]

Step 10: Repeat the loop until all array elements are checked.

Step 11: Return second.

Step 12: Stop.

## 2. Example

Array = {10, 20, 30, 50, 45}

Initially:
max = 10
second = Integer.MIN_VALUE

| Element | max | second |
|---------|-----|--------|
| 10      | 10  | -∞     |
| 20      | 20  | 10     |
| 30      | 30  | 20     |
| 50      | 50  | 30     |
| 45      | 50  | 45     |

Final Result:

Largest Element = 50

Second Largest Element = 45


## 3. Output

Second Largest Element: 45

## 4. Complexity Analysis

Time Complexity: O
