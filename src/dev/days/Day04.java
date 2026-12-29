package dev.days;

import dev.reader.TextReader;

public class Day04 extends Day{
	private int day = 4;
	private String[] lines;
	
	
	@Override
	public void doPart1(boolean test) {
		int part = 1;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		long sum = 0;
		for( String l : lines ) {
			int min = calculateLength(l);
//			System.out.println( l + " : " + min );
			sum += min;
		}
		System.out.println("Ergebnis: " + sum);
	}

	@Override
	public void doPart2(boolean test) {
		int part = 1;
		if(test) {
			part = 2;
		}
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		String line = "";
		for( String l : lines ) {
			line += l;
		}
		System.out.println(line);
		int sum = calculateLength(line);
		System.out.println("Ergebnis: " + sum);
	}
	
	private int calculateLength(String l) {
		char[] lineChars = l.toCharArray();
		int min = calculateMinLength(lineChars);
		if(min <= 1) {
			return 1;
		}
		else {
			min = 2;
		}
		int max = lineChars.length;
		while( min < max ) {
			char[] guesses = new char[min];
			boolean failure = false;
			for(int i = 0 ; i < lineChars.length; i++) {
				if(lineChars[i] == '?') {
					continue;
				}
				int j = i % guesses.length;
				if( guesses[j] == 0 ) {
					guesses[j] = lineChars[i];
				}
				else if(guesses[j] != lineChars[i]) {
					failure = true;
					break;
				}
			}
			if(failure) {
				min++;
			}
			else {
				break;
			}
		}
		return min;
	}
	
	private int calculateMinLength(char[] array) {
		String letters = "";
		for(char c : array) {
			if( c != '?' && letters.indexOf(c) == -1 ) {
				letters += c;
			}
		}
		return letters.length();
	}
}
