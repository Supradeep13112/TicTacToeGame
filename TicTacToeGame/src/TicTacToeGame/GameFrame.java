package TicTacToeGame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class GameFrame extends JFrame implements ActionListener {
	JButton[][] buttons = new JButton[3][3];
	char currentPlayer='X';
	GameLogic logic= new GameLogic();
	public GameFrame() {
		setTitle("Tic Tac Toe Game");
		setVisible(true);
		setResizable(false);
		setSize(700,700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(3,3));
		for(int i=0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
				buttons[i][j]=new JButton();
				buttons[i][j].setFont(new Font("Arial",Font.BOLD,40));
				buttons[i][j].addActionListener(this);
				add(buttons[i][j]);
			}	
		}
		setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		JButton clicked = (JButton) e.getSource();
		if (!clicked.getText().equals("")) {
			return;
		}
		int row = -1;
		int col = -1;
		for (int i = 0; i < 3 && row == -1; i++) {
			for (int j = 0; j < 3; j++) {
				if (buttons[i][j] == clicked) {
					row = i;
					col = j;
					break;
				}
			}
		}
		if (row == -1 || col == -1) {
			return;
		}
		if (!logic.makeMove(row, col, currentPlayer)) {
			return;
		}
		clicked.setText(String.valueOf(currentPlayer));
		if (logic.checkWinner()) {
			JOptionPane.showMessageDialog(this, currentPlayer + " wins!");
			resetGame();
			return;
		}
		if (logic.isDraw()) {
			JOptionPane.showMessageDialog(this, "Draw!");
			resetGame();
			return;
		}
		currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
	}

	private void resetGame() {
		logic.resetGame();
		currentPlayer = 'X';
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				buttons[i][j].setText("");
			}
		}
	}

}
