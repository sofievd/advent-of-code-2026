package Day4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Part1Test {

    @Test
    public void part1_examples(){
        Assertions.assertEquals(3, Part1.part1("rgbrgbrgbr"));
        Assertions.assertEquals(10, Part1.part1("rgbrgbrgbv"));
        Assertions.assertEquals(3, Part1.part1("rgbrg"));
        Assertions.assertEquals(2, Part1.part1("vrv"));

        Assertions.assertEquals(2, Part1.part1("?rv"));
        Assertions.assertEquals(3, Part1.part1("r?brgbrgbr"));

    }

}