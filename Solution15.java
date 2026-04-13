public class Solution15 {

    int val  = 2;
    public int removeElement(int[] nums, int val) {
        int ptr = 0;
        for(int i = 0; i <nums.length; i++) {
            if(nums[i] != val) {nums[ptr] = nums[i];
                ptr++;
            }
        }
        return ptr;
    }
    public static void main(String[] args) {
        int nums[] = {0, 1, 2, 2, 3, 0, 4, 2};
        Solution15 obj = new Solution15();
        int k = obj.removeElement(nums, 2);
        System.out.println(k);
    }
}
    