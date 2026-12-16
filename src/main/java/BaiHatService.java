import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat = new ArrayList<>();
    public boolean themBaiHat(BaiHat bh){
        if(bh == null){
            throw new IllegalArgumentException("Khong duoc de trong truong them bai hat");
        }
        if(bh.getMa() == null || bh.getMa().trim().isEmpty() ||
        bh.getTen() == null || bh.getTen().trim().isEmpty()||
        bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()||
        bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong cac truong");
        }
        if(bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f){
            throw new IllegalArgumentException("Thoi luong phai nam trong khoang 2.5 den 7 phut");
        }
        dsBaiHat.add(bh);
        return true;

    }
}
