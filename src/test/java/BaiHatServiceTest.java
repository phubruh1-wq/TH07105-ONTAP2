import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service = new BaiHatService();
    }
    // thoi luong 2.5, 3.5,
        @Test
        public void HL_bien25(){
        BaiHat bh = new BaiHat("BH001", "Hoa","TrangNT",2.50f,"pop");
        assertTrue(service.themBaiHat(bh));
        }
        @Test
        public void HL_bien26(){
        BaiHat bh = new BaiHat("BH002", "Hoa","TrangNT",2.60f,"pop");
        assertTrue(service.themBaiHat(bh));
        }
        @Test
        public void HL_bien69(){
        BaiHat bh = new BaiHat("BH003", "Hoa","TrangNT",6.90f,"pop");
        assertTrue(service.themBaiHat(bh));
        }
        @Test
        public void HL_bien700(){
        BaiHat bh = new BaiHat("BH004", "Hoa","TrangNT",7.00f,"pop");
        assertTrue(service.themBaiHat(bh));
        }
        @Test
        public void KHL_bien24(){
        BaiHat bh = new BaiHat("BH001", "Hoa","TrangNT",2.40f,"pop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBaiHat(bh));
        }
    }
