package TicTacToeGame;

public class GameLogic {
	private char[][] board= new char[3][3];
	
	public boolean makeMove(int row, int col, char player) {
		if(board[row][col]=='\0') {
			board[row][col]=player;
			return true;
		}
		return false;
	}
	
	public boolean checkWinner() {
		for(int i=0;i<3;i++)
			if(board[i][0]!='\0' && board[i][0]==board[i][1] && board[i][1]==board[i][2])
				return true;
		for(int j=0;j<3;j++)
			if(board[0][j]!='\0' && board[0][j]==board[1][j] && board[1][j]==board[2][j])
				return true;
		if(board[0][0]!='\0' && board[0][0]==board[1][1] && board[1][1]==board[2][2])
			return true;
		if(board[0][2]!='\0' && board[0][2]==board[1][1] && board[1][1]==board[2][0])
			return true;
		return false;
	}
	
	public boolean isDraw() {
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(board[i][j]=='\0')
					return false;
			}
		}
		return true;
	}
	
	public void resetGame() {
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				board[i][j]='\0';
	}
}
