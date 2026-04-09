package InterviewPointPrograms;

public class CharactersCount {
    public static void main(String[] args) {
        String s="programming";
        int count=0;
        for(int i=1;i<s.length()-1;i++){

                count++;
        }
        System.out.println(count);
    }
}
