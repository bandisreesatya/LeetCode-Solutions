class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int n = bulbs.size();
        for (int i = 0; i < n; i++){
            map.put(bulbs.get(i), 1 + map.getOrDefault(bulbs.get(i), 0));
        }
        List<Integer> list = new ArrayList<>();
        for(int key : map.keySet()){
            if(map.get(key) % 2 != 0){
                list.add(key);
            }
        }
        return list;
    }
}