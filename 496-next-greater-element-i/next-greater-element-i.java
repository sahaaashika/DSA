class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        int top = 1;
        for (int i = arr.length - 1; i >= 0; i--) {
            if (stack.isEmpty()) {
                map.put(arr[i], -1);
                stack.push(arr[i]);
            } 
            else {
                if (stack.peek() > arr[i]) {
                    map.put(arr[i], stack.peek());
                    stack.push(arr[i]);
                } 
                else {
                    while (!stack.isEmpty() && stack.peek() < arr[i]) {
                        stack.pop();
                        if (stack.isEmpty()) {
                            System.out.println(arr[i] + " " + -1);
                            map.put(arr[i], -1);
                        } else {
                            System.out.println(arr[i] + " " + stack.peek());
                            map.put(arr[i], stack.peek());
                            }
                        }

                    stack.push(arr[i]);
                    }
                }
            
        }
        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = map.getOrDefault(nums1[i], -1);

        }
        return nums1;
    }
}