package InterviewPointPrograms;
import java.util.Arrays;
public class FrequencyOfEachCharacter {
    public static void main(String[]  args){
        String s="ApPppllLE";
        String s1=s.toUpperCase();
        char ch[]= s1.toCharArray();
        Arrays.sort(ch);
      for(int i=0;i<ch.length;i++) {
          int count = 0;
          for (int j = i; j < ch.length; j++) {
              if (ch[i] == ch[j]) {
                  count++;
                  i = j;
              } else {
                  break;
              }
          }

          System.out.println(ch[i] + "-" + count);

      }

    }
}
