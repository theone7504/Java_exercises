1-Explain the sorting algorithms Insertionsort and Selectionsort presented in the lecture and state the differences!

selection sort's main idea is to find the samllest element of the unsorted subset remaining from the sorted set, and keeps repeating itself n-1 times (n being the number of elemetns of the array)

insertion sort's procedure is different as it takes the next unsorted element and inserts it into the part in the array that could be already sorted, so all larger elements must be shifted to make space for the newly sorted element, this process continuies till the whole set is sorted, a key advantage for it is that if the array or the set of data is somewaht sorted this alorithm would be faster meaning it is adabitive to the degree of unsortedness in the data set it is not fixed just like the n-1 in the selection sort...

and it has big O of n



2-Which of the two sorting methods is stable? Give a brief explanation of your answer!


insertion sort is the more stable option here as the the elements are shifted once in its correct place in correspondance to similar valued elemetns, so the relative order is more stable

selection sort couldn't really be considered as stable as the distance each element travels is large and the relatvie order is completely changed.




3-Considerations about InsertionSort: How does the effort of sorting change if the position at which the element is to be inserted is no longer determined using a linear search but using a binary search?

implelementing the binary search in the insertion sort..

this would drop the number of comparisons as instead of big linear complexite it would be log n base 2.

however, after finding the insertion point you still need to shift all larger elements to make space, so the effort is still the same.

so this variant is only usefull if for very large data sets when the searching part would be the bottle neck