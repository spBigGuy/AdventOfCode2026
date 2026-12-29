package dev.days;

import java.util.HashMap;
import java.util.Map;

import dev.reader.TextReader;

public class Day01 extends Day{

	private int day = 1;
	private String[] lines;
	public Day01(){

	}

	@Override
	public void doPart1(boolean test) {
		int part = 1;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		Map<Long,Long> anzahlen = new HashMap<Long, Long>();
		for(String line: lines) {
			Long l = Long.valueOf(line);
			if(anzahlen.containsKey( l )) {
				anzahlen.put(l , anzahlen.get(l) +1 );
			}
			else {
				anzahlen.put( l , Long.valueOf(1) );
			}
		}
		long[] maximaKeys = new long[] { 0,0,0  };
		long[] maximaValues = new long[] {Long.MIN_VALUE ,Long.MIN_VALUE, Long.MIN_VALUE};
		long minimalMax = Long.MIN_VALUE;
		int minimalMaxIndex = 0;
		for(Long key: anzahlen.keySet()) {
			Long value = anzahlen.get(key);
			if(value > minimalMax) {
				maximaValues[minimalMaxIndex] = value;
				maximaKeys[minimalMaxIndex] = key;

				long compare = Long.MAX_VALUE;
				int compIndex = -1;
				for(int i = 0; i < maximaValues.length; i++ ) {
					if( maximaValues[i] < compare  ) {
						compare = maximaValues[i];
						compIndex = i;
					}
				}
				minimalMaxIndex = compIndex;
				minimalMax = compare;
			}
		}
		long product = 1;
		for(long key:  maximaKeys ) {
			product*= key;
		}
		System.out.println("ID Product = " + product);
	}

	@Override
	public void doPart2(boolean test) {
		int part = 1; // input has not changed, so can stay part 1
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		Map<Long,Long> anzahlen = new HashMap<Long, Long>();
		for(String line: lines) {
			Long l = Long.valueOf(line);
			if(anzahlen.containsKey( l )) {
				anzahlen.put(l , anzahlen.get(l) +1 );
			}
			else {
				anzahlen.put( l , Long.valueOf(1) );
			}
		}

		long[] minimaKeys = new long[] { 0,0,0};
		long[] minimaValues = new long[] {Long.MAX_VALUE ,Long.MAX_VALUE, Long.MAX_VALUE};
		long maximalMin = Long.MAX_VALUE;
		int maximalMinIndex = 0;
		for(Long key: anzahlen.keySet()) {
			Long value = anzahlen.get(key);
			if(value < maximalMin) {
				minimaValues[maximalMinIndex] = value;
				minimaKeys[maximalMinIndex] = key;

				long compare = Long.MIN_VALUE;
				int compIndex = -1;
				for(int i = 0; i < minimaValues.length; i++ ) {
					if( minimaValues[i] > compare  ) {
						compare = minimaValues[i];
						compIndex = i;
					}
				}
				maximalMinIndex  = compIndex;
				maximalMin = compare;
			}
		}
		long product = 1;
		for(long key:  minimaKeys ) {
			product*= key;
		}
		System.out.println("ID Product = " + product);
	}

}
