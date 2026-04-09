package InterviewPointPrograms;
import java.util.Arrays;
public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String s="BIRUDULASUNNY";
        char ch[]=s.toCharArray();
        Arrays.sort(ch);
        int i=0;
        for(int j=0;j<ch.length;j++){
            if(ch[i]==ch[j]){
                continue;
            }
            else{
                i++;
                ch[i]=ch[j];
            }
        }
        for(int k=0;k<=i;k++){
            System.out.print(ch[k]+" ");
        }
    }
}
