import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    private KiemTraTuoi KiemTraTuoi;
    @BeforeEach
    public void SetUp(){
        KiemTraTuoi = new KiemTraTuoi();
    }
    @Test
    public void HL_bien0(){
        String thucTe = KiemTraTuoi.KiemTraTrangThai(0);
        String mongMuon = "di hoc";
        assertEquals(mongMuon,thucTe);

    }
    @Test
    public void HL_bien18(){
        String thucTe = KiemTraTuoi.KiemTraTrangThai(18);
        String mongMuon = "di lam";
        assertEquals(mongMuon,thucTe);

    }

}