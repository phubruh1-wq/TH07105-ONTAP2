public class TinhTongSoChan {
    public int TinhTong(int a, int b){
        if( a < 1 || b > 100 || a > b){
            throw new IllegalArgumentException("Chi nhan so trong khoang tu 1 den 100");
        }
        int tong = 0;
        for(int i = a; i <= b ; i++){
            if(i % 2 == 0){
                tong+=i;
            }
        }
        return tong;
    }
}
