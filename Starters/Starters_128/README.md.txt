### Deleting_array

**Concept used** : greedy+prefix minimum

**Idea:**
As mentioned in the question we will delete the elements of Ai with Ci values and after deletion we will reindex Ai elements for it .An element at index i can be deleted by any position of 1 to i.so,we calculate the **minn** here and we will get the minimum cost

**Approach**:
Traverse from left to right and get the prefix minimum element from C and delete element from A.
Time Comp:O(N)
Space Comp:O(1)