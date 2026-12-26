package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> x = new HashMap<>();
		Map<Character, Map<String, Integer>> count = new HashMap<>();
		for (Map<Character, Set<String>> dic : mapsList) {
			for (Character c : dic.keySet()) {
				count.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> inner = count.get(c);
				for (String str : dic.get(c)) {
					inner.put(str, inner.getOrDefault(str, 0)+1);
				}

			}
		}
		for (Character c : count.keySet()) {
			int m = 0;
			for (int n : count.get(c).values()){
				if (n > m) {
					m = n;
				}
			}
			x.put(c, m);

		}
		return x;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> output = new ArrayList<>(lst);
   	 	Comparator<Integer> comp = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
    	Collections.sort(output, comp);
		return output;
	}
}
