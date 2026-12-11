class MyHashMap {
    ArrayList<ArrayList<Integer>> list;
    public MyHashMap() {
        list = new ArrayList<>();
    }
    
    public void put(int key, int value) {
        for(ArrayList<Integer> pair: list){
            if(pair.get(0)==key){
                pair.set(1,value);
                return;
            }
        }
        list.add(new ArrayList<Integer>(Arrays.asList(key, value)));
    }
    
    public int get(int key) {
        for(ArrayList<Integer> pair: list){
            if(pair.get(0)==key){
                return pair.get(1);
            }
        }
        return -1;
    }
    
    public void remove(int key) {
        for(int i=0;i<list.size();i++){
            if(list.get(i).get(0)==key){
                list.remove(i);
                //return;
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */