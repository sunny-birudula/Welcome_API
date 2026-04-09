package Strings;

public class VCCount {
    public static void main(String[] args){
        String s="apple";
        int vcount=0;
        int ccount=0;
        char ch[]=s.toCharArray();
        for(int i=0;i<ch.length;i++){
            if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u'){
                vcount++;
            }
            else{
                ccount++;
            }
        }
        System.out.println("vcount="+vcount);
        System.out.println("ccount="+ccount);
    }
}
