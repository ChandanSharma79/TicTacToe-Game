package tictactoe;
import java.util.Random;
import java.util.Scanner;

class Tictactoegame
{
	static char[][] board;
	public Tictactoegame()
	{
		board = new char[3][3];
		initBoard();
	}
	void initBoard() {
		for(int i=0;i<board.length;i++) {
			for(int j=0;j<board[i].length;j++) {
				board[i][j]=' ';
			}
		}
	}
	static void displayBoard() {
		System.out.println("------------");
		for(int i=0;i<board.length;i++) {
			System.out.print("|");
			for(int j=0;j<board[i].length;j++) {
				System.out.print(board[i][j] +" | ");
			}
			System.out.println();
			System.out.println("------------");
					
		}
		
	}
	static void placeMark(int rows,int cols,char a) {
		if(rows>=0 && rows<=2 && cols>=0 && cols<=2) {
			board[rows][cols]=a;
		}
		else {
			System.out.println("Invalid");
		}
	}
	static boolean checkColWin() {
		for(int j=0;j<=2;j++) {
		if(board[0][j]!=' '&& board[0][j]==board[1][j]&&board[1][j]==board[2][j]) {
			return true;
		}
		}
		return false;
		
		
	}
	static boolean checkRowWin() {
		for(int i=0;i<=2;i++) {
		if(board[i][0]!=' '&&board[i][0]==board[i][1]&&board[i][1]==board[i][2]) {
			return true;
		}
		}
	return false;
		
		
	}
	static boolean checkDiagWin() {
		
	if((board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) ||
	  (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0])){
		return true;
			}
		else {
			return false;
		}
	}
	static boolean checkDraw()
	{
		for (int i=0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
				if(board[i][j]==' ') {
					return false;
				}
			}
		} return true;
	}
}
abstract class Player{
	String name;
	char mark;
	abstract void makeMoves();
	boolean isValidMove(int rows,int cols) {
		if(rows>=0 &&rows<=2 && cols>=0 && cols<=2) {
			if(Tictactoegame.board[rows][cols]==' ') {
				return true;
			}
		}
		return false;
	}
	
}
class Humanplayer extends Player{
	
	Humanplayer(String name,char mark){
		this.name=name;
		this.mark=mark;
	}
		void makeMoves() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the rows and col");
			int row;
			int col;
			do {
			 row = sc.nextInt();
			 col = sc.nextInt();
			}
			while(!isValidMove(row,col));
			Tictactoegame.placeMark(row, col, mark);
			
				
			}
		
		
	
}
class AIPlayer extends Player{
	
	AIPlayer(String name,char mark){
		this.name=name;
		this.mark=mark;
	}
		void makeMoves() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the rows and col");
			int row;
			int col;
			do {
			 Random r = new Random();
			 row = r.nextInt(3);
			 col = r.nextInt(3);
			 
			}
			while(!isValidMove(row,col));
			Tictactoegame.placeMark(row, col, mark);
			
				
			}
	
		
	
}

public class Tictactoe {
	public static void main(String[] args)
	{
		Tictactoegame t1= new Tictactoegame();
		Humanplayer p1 = new Humanplayer("Bob",'X');
		AIPlayer p2 = new AIPlayer("TAI",'0');
		Player cp;
		cp = p1;
		while(true) {
		System.out.println(cp.name+" turns");
		cp.makeMoves();
		Tictactoegame.displayBoard();
		if(Tictactoegame.checkColWin()||Tictactoegame.checkRowWin() ||Tictactoegame.checkDiagWin()) {
			System.out.println(cp.name+" has won!");
			break;
		}else if(Tictactoegame.checkDraw()) {
			System.out.println("Game is a draw");
			break;
		}
			
		
		else {
			if(cp==p1) {
				cp=p2;
			}
			else {
				cp=p1;
			}
		}
	}
}
}