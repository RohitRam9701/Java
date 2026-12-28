# Arrays — Quick Reference Notes

## Declare & use
```java
int[] arr = {1, 2, 3};
int[] arr2 = new int[5];        // initialized to 0
arr.length                      // size (not a method, it's a field)
arr[0]                          // first element
arr[arr.length - 1]             // last element
```

## java.util.Arrays utility
```java
Arrays.sort(arr)                // sort in place
Arrays.toString(arr)            // "[1, 2, 3]"
Arrays.copyOf(arr, arr.length)  // copy
Arrays.fill(arr, 0)             // fill with value
Arrays.binarySearch(arr, key)   // must be sorted first
Arrays.equals(arr1, arr2)       // compare contents
Arrays.deepToString(matrix)     // for 2D arrays
```

## 2D arrays
```java
int[][] matrix = {{1,2},{3,4}};
matrix.length        // rows
matrix[0].length     // columns
```

## Key things to remember
- Arrays have fixed size — use `ArrayList` for dynamic size
- `arr.length` is a field, not `arr.length()` (that's String)
- Array index starts at 0 — last index is `arr.length - 1`
- Accessing out-of-bounds throws `ArrayIndexOutOfBoundsException`
