//347
//use hashmap and sort

//Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.



//Example 1:

//Input: nums = [1,1,1,2,2,3], k = 2

//Output: [1,2]

// my own solution using java:

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        TreeMap<Integer, Integer> hashMap = new TreeMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!hashMap.containsKey(nums[i])) {
                hashMap.put(nums[i], 1);
            }
            else {
                int value = hashMap.get(nums[i]);
                hashMap.put(nums[i], value + 1);
            }
        }
        ArrayList<List<Integer>> arrayList = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: hashMap.entrySet()) {
            arrayList.add(List.of(entry.getValue(), entry.getKey()));
        }
        System.out.println(arrayList);
        arrayList.sort((a, b) -> Integer.compare(b.get(0), a.get(0)));
        System.out.println(arrayList);
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = arrayList.get(i).get(1);
        }
        
        return arr;
    }
}
