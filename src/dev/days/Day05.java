package dev.days;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.reader.TextReader;


public class Day05 extends Day {
	private int day = 5;

	// cases
	final static int APPEND = 0;	// [A]
	final static int MULTIPLY = 1; // *A
	final static int DIVIDE = 2; // /A
	final static int REPLACE = 3; // ->
	final static int OCT = 4;
	final static int BACKSPACE = 5;
	final static int SKIP = 9;

	@Override
	public void doPart1(boolean test) {
		int part = 1;
		String full = null;
		try {
			full = TextReader.readTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		System.out.println("Full input : " + full);
		String[] instructions = full.split(" ");
		TextReader.stripLines(instructions);
		ArrayList<Long> numbers = new ArrayList<Long>();
		decodeInstructions(instructions, numbers);


	}
	// Fehler: bei [0->9] !!!
	private void decodeInstructions(String[] instructions, ArrayList<Long> numbers) {
		numbers.add(Long.valueOf(0));	// 0 ist immer drin
		Pattern numPattern = Pattern.compile("\\[\\d\\]");
		Pattern changePattern = Pattern.compile("\\[0->\\d\\]");	// forgot before to check, if the 0 gets changed
		Matcher m;
		Matcher m2;
		for(int i = 0; i < instructions.length; i++) {
			String instruction = instructions[i];
			m = numPattern.matcher( instruction );
			m2 = changePattern.matcher(instruction);
			if(m.matches()) {
				String curNumber = unpack(instruction);
				System.out.println("chaining for : " + curNumber);
				chainInstructions( curNumber, instructions, numbers, 1);
			}
			else if(m2.matches()) {	
				String curNumber = unpack(instruction);
				curNumber = curNumber.split("->")[1];
//				System.out.println(curNumber);
				chainInstructions(curNumber, instructions, numbers, 1);
			}
		}
//		numbers.sort(null);
////		for(Long n : numbers) {
////			System.out.println(n);
////		}
		long sum = sumArrayList(numbers);
		System.out.println("Summer: " + sum);
	}

	private long sumArrayList(ArrayList<Long> numbers) {
		long sum = 0;
		for(Long n: numbers) {
			sum += n;
		}
		return sum;
	}

	private void chainInstructions(String curNumber,String[] instructions, ArrayList<Long> numbers, int depth) {
		if(depth > 3) {
			return;
		}
		addNumber(curNumber, numbers);
		
		
		for(String i: instructions) {
			String newNumber= curNumber;
			newNumber = getNumberAfterAction(newNumber, i);
			chainInstructions(newNumber, instructions, numbers, depth+1);
		}
	}
	private String unpack(String s) {
		return s.replace("[", "").replace("]", "");
	}


	private String getNumberAfterAction(String newNumber, String instruction) {
		Long l;
		int action = getAction(instruction);
		switch (action) {
			case APPEND:
				newNumber = newNumber + unpack(instruction);
				break;
			case MULTIPLY:
				l = Long.valueOf(newNumber);
				String m = unpack(instruction).substring(1);
				l = l * Long.valueOf(m);
				newNumber = ""+ l;
				break;
			case DIVIDE:
				l = Long.valueOf(newNumber);
				String d = unpack(instruction).substring(1);
				l = l / Long.valueOf(d);
				newNumber = ""+ l;
				break;
			case REPLACE:
				String[] rS = unpack(instruction).split("->");
				newNumber = newNumber.replace(rS[0], rS[1]);
				break;
			case BACKSPACE:
				newNumber = newNumber.substring(0, newNumber.length()-1);
				if (newNumber.equals("")) {
					newNumber = "0";
				}
				break;
			case OCT:
				l = Long.valueOf(newNumber);
				newNumber = Long.toOctalString(l);
				//			System.out.println(l + " -> oct-> " + newNumber);
				break;
	
			default:
				break;
		}
		return newNumber;
	}
	
	private int getAction(String instruction) {
		if(instruction.contains("oct")) {
			return OCT;
		}
		else if(instruction.contains("*")){
			return MULTIPLY;
		}
		else if (instruction.contains("/")) {
			return DIVIDE;
		}
		else if(instruction.contains("bksp")) {
			return BACKSPACE;
		}
		else if (instruction.contains("->")) {
			return REPLACE;
		}
		else {
			return APPEND;
		}
	}
	
	private void addNumber(String curNumber, ArrayList<Long> numbers) {
		Long c = Long.valueOf(curNumber) ;
		if (!numbers.contains( c)) {
			numbers.add(c);
		}
	}

	@Override
	public void doPart2(boolean test) {
		// maximum 4 digits. if it would go beyond, it does nothing. 
		// infinite button presses!
		// when to break? 
		// when nothing changes
		int part = 1;
		String full = "";
		try {
			full = TextReader.readTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		System.out.println("Full input : " + full);
		String[] instructions = full.split(" ");
		TextReader.stripLines(instructions);
		Queue<Integer> numbers = new LinkedList<>();
		numbers.add(Integer.valueOf(0));
		boolean[] counted = new boolean[10000];
		while(!numbers.isEmpty()) {
			int i = numbers.poll();
			if(!counted[i]) {
				counted[i] = true;
				for(String instruction : instructions) {
					String curNumber = getNumberAfterAction( String.valueOf(i) , instruction);
					if( curNumber.length() <= 4) {
						numbers.add( Integer.valueOf(curNumber) );
					}
				}
			}
		}
		long sum = sumBooleanArray(counted);
		System.out.println("Ergebnis: " + sum);
		
	}
	private long sumBooleanArray(boolean[] array) {
		long sum = 0;
		for(int i = 1; array.length > i; i++) {
			if(array[i]) {
				sum += i;
			}
		}
		return sum;
	}
}
