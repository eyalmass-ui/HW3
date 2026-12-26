package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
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
		Map<Character, Map<String, Integer>> count = new HashMap<>();

		for(Map<Character, Set<String>> map: mapsList){
			for(Character c : map.keySet()){
				count.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> inner = count.get(c);
				for(String str : map.get(c)){
					inner.put(str, inner.getOrDefault(str, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character c : count.keySet()) {
			if(count.get(c).isEmpty()){
				result.put(c, 0);
				continue;
			}
			result.put(c, Collections.max(count.get(c).values()));
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst);
		
		Collections.sort(sortedList, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));

		return sortedList;
	}
}
