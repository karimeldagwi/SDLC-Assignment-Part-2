package helpers;

/*
    Name: Karim Eldagwi
    Classname: CEN-3024C
    Date: Feb 9th, 2026
    This class contains helper functions that
    are used throughout the software at multiple
    instances.
*/
public class Helper {

    /*
        Name: isSevenDigitId()
        Arguments: id: int
        Explanation: validates the id being 7 digits
    */
    public static boolean isSevenDigitId(int id) {
        return id >= 1000000 && id <= 9999999;
    }

    /*
        Name: tryParseInt()
        Arguments: text: String
        Explanation: validates text integer format when reading
    */
    public static Integer tryParseInt(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /*
        Name: tryParseDouble()
        Arguments: text: String
        Explanation: validates text double format when reading
    */
    public static Double tryParseDouble(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

}
