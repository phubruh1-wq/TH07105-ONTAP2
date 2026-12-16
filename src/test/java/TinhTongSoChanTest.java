import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoChanTest {
    private TinhTongSoChan tinhTongSoChan;
    @BeforeEach
    void setUp(){
        tinhTongSoChan = new TinhTongSoChan();
    }
    @Test
    public void HL_bien1(){
        int thucTe = tinhTongSoChan.TinhTong(1,2);
        int mongMuon = 2;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()-> tinhTongSoChan.TinhTong(0,2));
    }
}