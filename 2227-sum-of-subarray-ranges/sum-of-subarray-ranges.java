class Solution {
     public int[] nextLargestLeft(int[] arr){
        int n = arr.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0;i<n;i++){
            while(!st.isEmpty() && arr[i] > arr[st.peek()]){
                st.pop();
            }

            res[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }
        return res;
    }
    public int[] nextLargestRight(int[] arr){
        int n = arr.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && arr[i] >= arr[st.peek()]){
                st.pop();
            }

            res[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }
        return res;
    }




    public int[] nextSmallestLeft(int[] arr){
        int n = arr.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0;i<n;i++){
            while(!st.isEmpty() && arr[i] < arr[st.peek()]){
                st.pop();
            }

            res[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }
        return res;
    }
    public int[] nextSmallestRight(int[] arr){
        int n = arr.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && arr[i] <= arr[st.peek()]){
                st.pop();
            }

            res[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }
        return res;
    }

   // sum of all subarray min element .. leetcode 907
    public long sumSubarrayMins(int[] arr){
        int n = arr.length;
        long sum = 0;

        int[] NSL = nextSmallestLeft(arr);
        int[] NSR = nextSmallestRight(arr);

        long M = 1000000007;

        for(int i = 0 ;i<n;i++){
            long ls = (long)(i - NSL[i]);
            long rs = (long)(NSR[i] - i);

            long totalways = ls * rs;
            long totalsum = totalways * arr[i];

            sum += totalsum;
        }

        return sum;

    }

    //  sum of all subarray max element...
    public long sumSubarrayMaxs(int[] arr){
        int n = arr.length;
        long sum = 0;

        int[] NLL = nextLargestLeft(arr);
        int[] NLR = nextLargestRight(arr);

        for(int i = 0 ;i<n;i++){
            long ls = (long)(i - NLL[i]);
            long rs = (long)(NLR[i] - i);

            long totalways = ls * rs;
            long totalsum = totalways * arr[i];

            sum += totalsum;
        }

        return sum;

    }

    public long subArrayRanges(int[] nums) {
        return sumSubarrayMaxs(nums) - sumSubarrayMins(nums);
    }
}