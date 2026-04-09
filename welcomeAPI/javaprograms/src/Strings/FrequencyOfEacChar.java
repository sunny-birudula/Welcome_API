package Strings;
import java.util.Arrays;
public class FrequencyOfEacChar {
    public static void main(String[] args) {
        String s = "misicippi";
        int count = 0;
        char ch[] = s.toCharArray();
        Arrays.sort(ch);
        for (int i = 0; i < ch.length - 1; i++) {
            if (ch[i] == ch[i + 1]) {
                count++;
            }

            System.out.println(ch[i] + count);
        }
    }
}
