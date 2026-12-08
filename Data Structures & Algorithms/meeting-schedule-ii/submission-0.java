/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        List<Integer>start = new ArrayList<>();
        List<Integer>end = new ArrayList<>();
        int c=0, maxC = 0, n = intervals.size();
        for(Interval i : intervals){
            start.add(i.start);
            end.add(i.end);
        }

        start.sort(null);
        end.sort(null);

        int i=0, j=0;
        while( i<n && j<n){
            if( start.get(i) < end.get(j)){
                c++;
                i++;
            }else{ 
                c--;
                j++;
            }
            maxC = Math.max(c, maxC);
        }
        return maxC;
    }
}
