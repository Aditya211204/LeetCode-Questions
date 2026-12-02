class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> arr = new HashMap<>();
        int maxl=0;
        int i=0;

        for(int j=0; j<fruits.length; j++){

            if(arr.containsKey(fruits[j])){
                int count = arr.get(fruits[j]);
                arr.put(fruits[j], count +1);
            }
            else{
                arr.put(fruits[j], 1);
            }
            while(arr.size()>2){
                int count = arr.get(fruits[i]);
                arr.put(fruits[i], count -1);

                if(arr.get(fruits[i])==0){
                    arr.remove(fruits[i]);
                }

                i++;
            }
            maxl= Math.max(maxl, j-i+1);
        }
        return maxl;
    }
}