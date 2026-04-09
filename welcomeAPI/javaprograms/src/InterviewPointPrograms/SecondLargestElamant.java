package InterviewPointPrograms;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SecondLargestElamant {
    public static void main(String[] args) {
       int x=secMaxElmt();
       System.out.println(x);
    }
    public static int secMaxElmt(){
        List<Integer> numbers=Arrays.asList(1,2,3,4,5,612,343);
        return numbers.stream().sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();

    }
}
