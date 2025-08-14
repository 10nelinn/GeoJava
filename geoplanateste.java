import org.junit.Test;

import static org.junit.Assert.*;

public class geoplanateste {
    @Test
    public void testAreaCirculo() {
        assertEquals(Math.PI * 4, geoplana.areaCirculo(2), 0.01);
    }

    @Test
    public void testPerimetroRetangulo() {
        assertEquals(14, geoplana.perimetroRetangulo(3, 4), 0.01);
    }

    @Test
    public void testAreaPoligonoRegular() {
        assertEquals(10.825, geoplana.areaPoligonoRegular(3, 5), 0.01);
    }
}