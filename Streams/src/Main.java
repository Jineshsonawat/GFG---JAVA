import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> number = List.of(1,21,33,4, 9, 8,11,19,10,20);
        List<Integer> result = new ArrayList<>();
        List<Integer> streamResult = new ArrayList<>();

//        If we need only numbers in result that are greater than 10
        for(int n : number){
            if (n > 10){
                result.add(n);
            }
        }
//        If we want to sort
        result.sort((a,b) -> a -b);
        System.out.println("Without Stream " + result);

//        This all can be done by stream in less code.
//        Every element will go to all stage then second element will come and sorted will happen at last
       streamResult =  result.stream()
               .filter(n -> n > 10)  // Stage 1
               .map(n -> n + 1)      // Stage 2
               .sorted()                    // Stage 3
               .toList(); // toList is a function to terminate the Pipeline.

        System.out.println("Stream " + streamResult);


        IntStream addition = IntStream.of(1,2,3,4);
        System.out.println(addition.sum());
//        It is an error as a stream once consumed never use again
//        System.out.println(addition.count());

        IntSummaryStatistics stats = IntStream.of(5,2,45,2,35,3,22).summaryStatistics();
        System.out.println(stats);

    }
}