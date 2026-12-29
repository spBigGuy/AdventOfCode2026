package dev.utils;

public class GridUtils {
	
	public static final int[][] DIRECTIONS_VEC = new int[][]{ {-1,0}, {-1,1}, {0,1}, {1,1}, {1,0}, {1,-1},{0,-1},{-1,-1} }; // x y
	public static final int LEFT = 0;
	public static final int DOWN_LEFT = 1;
	public static final int DOWN = 2;
	public static final int DOWN_RIGHT = 3;
	public static final int RIGHT = 4;
	public static final int UP_RIGHT = 5;
	public static final int UP= 6;
	public static final int UP_LEFT = 7;
	
	public static boolean checkOutOfBounds(char[][] grid, int x, int y ){
		if(0>x ||0> y|| x >= grid[0].length || y >= grid.length)
            return true;
        else
            return false;
	}
}
