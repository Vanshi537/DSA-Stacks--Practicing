/*
Problem: Daily Temperatures
Link: https://leetcode.com/problems/daily-temperatures/

Problem Statement:
Given an array of daily temperatures, return an array such that 
for each day, we tell how many days you would have to wait until 
a warmer temperature. If there is no future warmer day, return 0.

Approach (Monotonic Stack):

We use a stack to store indices of temperatures.
The stack will store indices in decreasing temperature order.

Why indices?
Because we need to calculate the number of days between temperatures.

Algorithm:
1. Traverse the array from left to right.
2. While the stack is not empty AND current temperature 
   is greater than temperature at stack.peek():
      - Pop the index from stack.
      - Calculate difference (currentIndex - poppedIndex).
      - Store it in result array.
3. Push current index into stack.
4. Remaining indices in stack will have 0 (no warmer future day).

Time Complexity: O(n)
Each element is pushed and popped at most once.

Space Complexity: O(n)
Stack can hold up to n indices.
*/
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] answers=new int[n];
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<n;i++){
            while(!st.isEmpty() && temperatures[st.peek()]<temperatures[i]){
                int index=st.pop();
                answers[index]=i-index;
            }
            st.push(i);
        }
        return answers;
    }
}
