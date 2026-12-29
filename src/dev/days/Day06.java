package dev.days;

import java.util.HashMap;
import java.util.LinkedList;

import dev.reader.TextReader;

public class Day06 extends Day{
	private int day = 6;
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
		HashMap<Integer, LinkedList<Integer>  > connections = new HashMap<Integer, LinkedList<Integer>>();
		for(String line: lines) {
			String[] parts = line.split("-");
			Integer start = Integer.valueOf(parts[0]);
			if( !connections.containsKey(start) ) {
				connections.put(start, new LinkedList<Integer>() );
			}
			LinkedList<Integer> liste = connections.get(start);
			String[] toConnect = parts[1].split(",");
			for(String c: toConnect) {
				Integer i = Integer.valueOf(c);
				if( !liste.contains(i) ) {
					liste.add(i);
				}
				//connecting the IDs of the lights
				if(!connections.containsKey(i)) {
					connections.put(i, new LinkedList<Integer>());
				}
				if(!connections.get(i).contains(start)) {
					connections.get(i).add(start);
				}
			}
		}
		// it is a square grid, so can use sqrt for the sides
		int maxSize = connections.keySet().size();
		int side = (int) Math.sqrt( maxSize );
		Integer[][] grid = new Integer[side][side];
		// find first corner
		for(Integer key : connections.keySet()) {
			if( connections.get(key).size() == 2) {
				grid[0][0] = key;
				break;
			}
		}
		// TODO: find better alternative for LinkedList, because it will keep growing and needs to be searched over and over
		// probably Hashing or binary tree
		LinkedList<Integer> numbersInGrid = new LinkedList<Integer>();
		numbersInGrid.add(Integer.valueOf(grid[0][0]));
		
		for(int i = 1; i < grid[0].length; i++){
			for(Integer key:  connections.keySet() ) {
				if( numbersInGrid.contains(key) )
					continue;
				if(connections.get(key).contains(  grid[0][i-1]  ) && connections.get(key).size() <= 3 ) {
					grid[0][i] = key;
					numbersInGrid.add(key);
					break;
				}
			}
		}
		for( int y = 1;y < grid.length; y++ ) {
			for(Integer key:  connections.keySet() ) {
				if( numbersInGrid.contains(key) )
					continue;
				LinkedList<Integer> liste = connections.get(key);
				if((liste.size() == 3 || liste.size() == 2) && liste.contains(grid[y-1][0]) ) {
					grid[y][0] = key;
					numbersInGrid.add(key);
					break;
				}
			}
			for( int x = 1; x < grid.length ; x++ ) {
				for(Integer key:  connections.keySet() ) {
					if( numbersInGrid.contains(key) )
						continue;
					LinkedList<Integer> liste = connections.get(key);
					if(liste.size() >= 3 && liste.contains(grid[y-1][x]) && liste.contains(grid[y][x-1]) ) {
						grid[y][x] = key;
						numbersInGrid.add(key);
						break;
					}
				}
			}
		}
		for(Integer key : connections.keySet()) {
			if( numbersInGrid.contains(key) ) {
				continue;
			}
			if( connections.get(key).size() == 2) {
				grid[ grid.length-1 ][ grid[grid.length-1].length-1 ] = key;
				break;
			}
		}
		
		System.out.println( grid[ side/2 ][side/2] );
		
//		printGrid(grid);
		
	}

	@Override
	public void doPart2(boolean test) {
		System.out.println("Not yet implemented");
	}
	private void printGrid(Integer[][] array) {
		for( Integer[] zeile  : array ) {
			for(Integer spalte: zeile) {
				System.out.print(spalte + "\t");
			}
			System.out.println();
		}
	}
	
}
