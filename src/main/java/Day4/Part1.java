package Day4;

public class Part1 {

    //rgbrgbrgbr
    //?rv
    //o??v???y
    //??bg?v??
    //??b?????
    //???

    public static int part1(String inputLine) {

        for (int repitionLenght = 1; repitionLenght < inputLine.length(); repitionLenght++) {
            String pattern = inputLine.substring(0, repitionLenght);
            boolean isMatch = true;
            for (int startIndex = repitionLenght; startIndex < inputLine.length(); startIndex += repitionLenght) {


                int endIndex = startIndex + repitionLenght;
                if (endIndex >= inputLine.length()) {
                    endIndex = inputLine.length();
                }
                String expectedMatch = inputLine.substring(startIndex, endIndex);
                if (!pattern.startsWith(expectedMatch)) {
                    isMatch = false;
                }
            }
            if(isMatch){
                return repitionLenght;
            }

        }

        return inputLine.length();
    }

}
