package Stack;

import java.util.Deque;
import java.util.LinkedList;

public class HitCounter {

    // this is simple for LeetCode
    Deque<Integer> dq;
    HitCounter(){
        dq = new LinkedList<>();
    }
    public void hit(int timestamp){
        dq.offer(timestamp);
    }
    public int getHits(int timestamp ){
        while (dq.size() > 0 && timestamp - dq.peek() >=300){
            dq.remove();
        }
        System.out.println(dq.size());
        return dq.size();
    }
//    Must handle follow-up: "What if we get 1M requests per second?"

    private int[] times;
    private long[] hits;

//    HitCounter(){
//        times = new int[300];
//        hits = new long[300];
//    }
//    public void hit(int timestamp){
//        int index = timestamp % 300;
//        if(times[index] != timestamp){
//            times[index] = timestamp;
//            hits[index] = 1;
//        } else {
//            hits[index]++;
//        }
//    }
//
//    public int getHits(int timestamps){
//        int total=0;
//        for( int i=0;i<300;i++){
//            if(timestamps - times[i] < 300){
//                total += hits[i];
//            }
//        }
//        System.out.println(total);
//        return total;
//    }

    public static void main(String[] args) {
        HitCounter counter = new HitCounter();

        counter.hit(1);
        counter.hit(2);
        counter.hit(3);

        counter.getHits(4);    // returns 3
        counter.hit(300);
        counter.hit(300);counter.hit(300);counter.hit(300);counter.hit(300);counter.hit(300);counter.hit(300);counter.hit(300);counter.hit(300);



        counter.getHits(300);  // returns 4
        counter.getHits(301);  // returns 3

    }
}
