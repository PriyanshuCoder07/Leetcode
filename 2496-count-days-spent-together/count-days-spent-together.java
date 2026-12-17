class Solution {
    public int findTotaldays(String date, int cdaymonth[]){
        int month=Integer.parseInt(date.substring(0,2));
        int day=Integer.parseInt(date.substring(3));
        return cdaymonth[month-1]+day;

    }
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int month[]={31,28,31,30,31,30,31,31,30,31,30,31};
        int cdaymonth[]=new int[13];
        cdaymonth[1]=31;
        for(int i=2; i<13; i++){
            cdaymonth[i]=cdaymonth[i-1]+month[i-1];
        }

        int aliceArrival=findTotaldays(arriveAlice,cdaymonth);
        int aliceLeave=findTotaldays(leaveAlice,cdaymonth);
        int bobArrival=findTotaldays(arriveBob,cdaymonth);
        int bobLeave=findTotaldays(leaveBob,cdaymonth);
        
        int daySpend= Math.min(aliceLeave,bobLeave)-Math.max(aliceArrival,bobArrival)+1;
        return daySpend<0?0:daySpend;
    }
}