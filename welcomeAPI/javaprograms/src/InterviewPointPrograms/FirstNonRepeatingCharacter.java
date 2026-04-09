package InterviewPointPrograms;
import java.util.Arrays;
public class FirstNonRepeatingCharacter {
    public static void main(String[] args){
        String s="programming";
        char[] ch=s.toCharArray();

        Arrays.sort(ch);
        for(int i=0;i<ch.length;i++){
            int count=0;
            for(int j=i;j<ch.length;j++){
                if(ch[i]==ch[j]){
                    count++;
                    i=j;
                }

            }
            if(count==1){
                System.out.print(ch[i]);
                break;
            }
        }
    }
}
