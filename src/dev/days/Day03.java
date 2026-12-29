package dev.days;


import dev.reader.TextReader;

public class Day03 extends Day {
	
	private int day = 3;
	
	@Override
	public void doPart1(boolean test) {
		int part = 1;
		String[] lines = null;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		char[][] grid = new char[lines.length][lines[0].length()];
		for(int i = 0; i < lines.length; i++) {
			grid[i] = lines[i].toCharArray();
		}
		int sum = 0;
		for(int i = 0; i < grid.length-1 ; i++) {
			for(int j = 0; j < grid.length-1; j++) {
				if(grid[i][j] == '#') {
					sum += findSquare(i, j, grid);
				}
			}
		}
		System.out.println(sum);
	}

	

	@Override
	public void doPart2(boolean test) {
		int part = 1;
		String[] lines = null;
		try {
			lines = TextReader.getLinesFromTextFile(test, day, part);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		char[][] grid = new char[lines.length][lines[0].length()];
		for(int i = 0; i < lines.length; i++) {
			grid[i] = lines[i].toCharArray();
		}
		long sum = 0;
		for(int i = 0; i < grid.length-1 ; i++) {
			for(int j = 0; j < grid.length-1; j++) {
				if(grid[i][j] == '#') {
//					sum += findSquare(i, j, grid);
					
				}
			}
		}
		System.out.println(sum);
	}
	
	
	private int findSquare(int i, int j, char[][] grid) {
		int sum = 0;
		int size = 1;
		sum += findMoreSquares( i, j, size, grid, sum );
		return sum;
	}
	
	private int findMoreSquares(int i, int j, int size, char[][] grid, int sum) {
		if(isRestInGrid(i,j,grid, size)) {
			if(isRestHashtags(i,j,grid,size)) {
				sum++;
			}
			sum = findMoreSquares(i,j,size+1,grid,sum);
		}
		
		return sum;
	}
	
	private boolean isRestHashtags(int i, int j, char[][] grid, int size) {
		return grid[i+size][j] == '#' && grid[i+size][j+size] == '#' &&grid[i][j+size] == '#' ;
	}



	private boolean isRestInGrid(int y , int x, char[][] grid , int size) {
		return isInGrid(y+size,x,grid) && isInGrid(y,x+size,grid) && isInGrid(y+size,x+size,grid);
	}


	private boolean isInGrid(int y , int x, char[][] grid) {
		return ! ( y <0 || x <0 || y >= grid.length || x >= grid[0].length ); // verneint, ob es ausserhalb ist
	}
	
	@SuppressWarnings("unused")
	private void printCharGrid( char[][] grid ) {
		for(char[] line: grid) {
			for(char c : line) {
				System.out.print(c);
			}
			System.out.println();
		}
	}
}
