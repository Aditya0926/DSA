package Advance_Dsa_Questions;

import java.util.*;

class TimeMap {
    class Pairs{
        int timeStamp;
        String value;

        Pairs(int timeStamp,String value){
            this.timeStamp=timeStamp;
            this.value=value;
        }
    }
    Map<String,List<Pairs>> map = new HashMap<>();

    public void set(String key,String value,int timeStamp){
        map.computeIfAbsent(key,k -> new ArrayList<>())
        .add(new Pairs(timeStamp, value));
    }
    public String get(String key,int timeStamp){
        if(!map.containsKey(key)){
            return "";
        }
        List<Pairs> list = map.get(key);

        int low = 0 ;
        int high = list.size()-1;
        int ans = -1;

        while (low<=high) {
            int mid = low + (high-low)/2;
            if(list.get(mid).timeStamp <= timeStamp){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        if(ans == -1){
            return "";
        }
        return list.get(ans).value;
    }  
    public static void main(String[] args) {
        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);

        System.out.println(timeMap.get("foo", 1));
        System.out.println(timeMap.get("foo", 3));

        timeMap.set("foo", "bar2", 4);

        System.out.println(timeMap.get("foo", 4));
        System.out.println(timeMap.get("foo", 5));
        System.out.println(timeMap.get("foo", 0));
    } 
}
