package util;

import com.sonar.PhoneShop.util.GeneralUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class GeneralUtilTest {

    @Test
    public void testToInteger(){
        //Given
        List<String> names = List.of("Sonar","Ro","Kimheng","Sonita");

        //When
        List<Integer> list = GeneralUtil.stringToInteger(names);
        //Then
        assertEquals(4,list.size());
        assertEquals(5,list.get(0));
        assertEquals(2,list.get(1));
        assertEquals(7,list.get(2));
        assertEquals(6, list.get(3));
    }

}

