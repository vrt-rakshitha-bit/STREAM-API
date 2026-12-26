package STREAM;
import java.util.Arrays;
import java.util.List;

public class stream{
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,40,45);
		number.stream()
		.filter(n->n>25)
		.forEach(System.out::println); 
		
	}

}