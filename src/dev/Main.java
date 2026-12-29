package dev;

import dev.days.*;

public class Main {
	public static void main(String[] args) {
		int day = 6;
		Day d = null;
		switch (day) {
			case 1 -> d = new Day01();
			case 2 -> d = new Day02();
			case 3 -> d = new Day03();
			case 4 -> d = new Day04();
			case 5 -> d = new Day05();
			case 6 -> d = new Day06();

			default -> throw new IllegalArgumentException("Unexpected value: " + day);
		}

		d.doPart1(true);
		d.doPart1(false);
//		d.doPart2(true);
//		d.doPart2(false);

	}
}
