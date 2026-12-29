package dev.days;



import java.util.HashMap;
import java.util.Map;

import dev.reader.TextReader;

public class Day02 extends Day{
	private int day = 2;
	private int[][] distances = null;
	private String road = "roygbv";
	@Override
	public void doPart1(boolean test) {
		int part = 1;
		initDistances();
		String instructions = "";
		if(test) {
			instructions= "roygbv";
		}
		else {
			try {
				instructions = TextReader.readTextFile(test, day, part);
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}
		}
		
		char[] instChars = instructions.toCharArray();
		long sum = 0;
		char startCh = road.charAt(0);
		for(char ch : instChars){
			int start = road.indexOf(startCh);
			int end = road.indexOf(ch);
			int diff = distances[start][end];
			sum += diff;
//			System.out.println("Testing: " + ch +"\nstart: "+ start 
//					 +"\nend: " + end +"\ndiff: " + diff);
			startCh = ch;
			
		}
		System.out.println(sum);
	}

	@Override
	public void doPart2(boolean test) {
//		int part = 2;
		initDistances();
		String instructions = "";
		if(test) {
//			instructions= "roygbv";
//			instructions= "roygbvroygbvroygbv";
//			instructions = "groovyyoyo";
			instructions = "vrvbvg";
			// all test cases work
		}
		else {
			try {
				instructions = TextReader.readTextFile(test, day, 1);
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}
		}
		// check which letters exist in the code
		Map<Character, Integer> occurences = new HashMap<Character, Integer>();
		for( char c : road.toCharArray() ) {
			occurences.put(Character.valueOf(c), Integer.valueOf(0));
		}
		// count how many times each letter exists.
		for(char c : instructions.toCharArray()) {
			Character ch = Character.valueOf(c);
			int i = occurences.get(ch);
			occurences.put(ch, Integer.valueOf(++i));
		}
//		for( Character key : occurences.keySet() ) {
//			System.out.println(key + " : " +  occurences.get(key));
//		}
		long sum = 0;
		// for each add 6 * (n-1) 
//		for( Character key : occurences.keySet() ) {
//			int value = occurences.get(key);
//			if(value > 1 ) {
//				sum += 6* value -1;
//			}
//		}
		// find next furthest from current letter
		char curChar = 'r';
		char nextChar = findFurthest(occurences, curChar);
		while( nextChar != 0) {
			Character ch = Character.valueOf(curChar);
			sum += 6 * (occurences.get(ch).intValue() -1);
			occurences.put(ch, Integer.valueOf(0));
			sum += distances[indexOfChar(curChar)][indexOfChar(nextChar)];
			curChar = nextChar;
			nextChar = findFurthest(occurences, curChar);
		}
		// add that till last letter reached
		// start at r. 
		System.out.println("Ergebnis: " + sum);
	}
	
	private char findFurthest( Map<Character, Integer> map , char start ) {
		int max = -1;
		char furthest = 0;
		for( char ch : road.toCharArray() ) {
			if( map.get(Character.valueOf(ch)) < 1 ) {
				continue;
			}
			int d = distances[ indexOfChar(start) ][ indexOfChar(ch) ];
			if( max < d ) {
				max = d;
				furthest = ch;
			}
		}
		return furthest;
	}
	
	
	private int indexOfChar(char c) {
		return road.indexOf(c);
	}
	
	private void initDistances() {
		if(this.distances == null) {
			this.distances = new int[road.length()][road.length()];
			String sd = road +road;
			for(char ch : road.toCharArray()) {
				for(char ch2 : road.toCharArray()) {
					int firstIndex = indexOfChar(ch);
					int secondIndex = indexOfChar(ch2);
					int secondIndexRolling = sd.indexOf(ch2, firstIndex+1);
					if(firstIndex == secondIndex) {
						this.distances[firstIndex][secondIndex] = 6;
					}
					else{
						this.distances[firstIndex][secondIndex] = secondIndexRolling - firstIndex ;
					}
				}
			}
		}
	}
}
