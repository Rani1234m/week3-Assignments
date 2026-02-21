package week3.day2;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateWords {

	public static void main(String[] args) {
				String sentence= "we learn java basics as part of java sessions in java week1";
				String[] words = sentence.split("\\s+"); 
				//storing the unique words
				Set<String> uniqueWords = new LinkedHashSet<>(Arrays.asList(words));
				//joining the unique words together
				String result = uniqueWords.stream().collect(Collectors.joining(" "));
            System.out.println(result);

	

	}
	}

