public class KiemTraTuoi {
    public String KiemTraTrangThai(int tuoi){
        if(tuoi < 0 || tuoi > 110)
            throw new IllegalArgumentException("tuoi khong hop le");
        if(tuoi >= 50){
            return "nghi huu";
        }else if(tuoi >= 18){
            return "di lam";
        }else{
            return "di hoc";
        }
    }

}