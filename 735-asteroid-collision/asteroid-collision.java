class Solution {
    public int[] asteroidCollision(int[] arr) {
        Stack<Integer> s = new Stack<>();
        s.push(arr[0]);
        int i = 1;
        while (i < arr.length) {
            if(s.isEmpty()){
                s.push(arr[i++]);
                continue;
            }
            int curr = arr[i], a = s.peek();
            System.out.print(a+"*"+curr);
            if (curr < 0 && a > 0) {
                if (Math.abs(curr) > a) {
                    s.pop();
                    if (s.isEmpty())
                        s.push(curr);
                    else
                        continue;
                } else if ((Math.abs(curr) == a)) {
                    s.pop();
                }
            }
            else{
                s.push(curr);
            }
            i++;
        }
        int ans[] = new int[s.size()];
        for (int j = s.size() - 1; j >= 0; j--) {
            ans[j] = s.pop();
        }
        return ans;
    }
}