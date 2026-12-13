import java.util.Arrays;

public class ValidAnagram {

    public static void main(String[] args) {
       boolean test = isAnagram("racecar","carrace");
        System.out.println(test);
    }

    public static boolean isAnagram(String s, String t) {
        char[] firstString = s.toCharArray();
        char[] secondString = t.toCharArray();

        Arrays.sort(firstString);
        Arrays.sort(secondString);

        if (Arrays.equals(firstString, secondString)){
            return true;
        }else {
            return false;
        }
    }

}