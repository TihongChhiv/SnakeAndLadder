package SnakeAndLadder;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;
import java.awt.geom.QuadCurve2D;
import java.awt.geom.CubicCurve2D;
import java.util.HashMap;
 
import javax.swing.*;
 
public class GameAWT extends Frame{
	Game game;
	MenuBar mb;
	Menu mnuGame;
	Menu mnuHelp;
	MenuItem mniNew;
	MenuItem mniExit;
	MenuItem mniHelp;
	MenuItem mniAbout;
	Button btnRollDice;
	
	HashMap<Integer, Point> points = new HashMap<Integer, Point>();
	HashMap<String, Color> colors = new HashMap<String, Color>();
	
	int squareSize = 60;
	int marginX = 20;
	int marginY = 80;
	int padding = 12;
	
	
	GameAWT(){
		game = new Game();
		mb = new MenuBar();
		mnuGame = new Menu("Game");
		mnuHelp = new Menu("Help");
		mniNew = new MenuItem("New Game");
		mniExit = new MenuItem("Exit");
		mniHelp = new MenuItem("Help");
		mniAbout = new MenuItem("About");
		
		mnuGame.add(mniNew);
		mnuGame.add(mniExit);
		mnuHelp.add(mniHelp);
		mnuHelp.add(mniAbout);
		
		mb.add(mnuGame);
		mb.add(mnuHelp);
		
		setMenuBar(mb);
		
		btnRollDice = new Button("Roll Dice");
		
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				int c = JOptionPane.showConfirmDialog(getParent(), "Are you sure?", "Exit", JOptionPane.YES_NO_OPTION);
				if(c == JOptionPane.YES_OPTION)
					System.exit(0);
			}
		});
		
		
		mniNew.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		mniExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int c = JOptionPane.showConfirmDialog(getParent(), "Are you sure?", "Exit", JOptionPane.YES_NO_OPTION);
				if(c == JOptionPane.YES_OPTION)
					System.exit(0);				
			}
		});
		mniHelp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		mniAbout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(getParent(), "This program is created by \nKyaw Zeyar Hein,Tihong Chhiv, HtooPyae SoneHtun", getTitle(), JOptionPane.OK_OPTION + JOptionPane.INFORMATION_MESSAGE, null);
			}
		});
		
		btnRollDice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.movePlayer(game.players.get(game.turn));
				repaint();
				if( game.gamestate == 2 ) {
					btnRollDice.setEnabled(false);
					JOptionPane.showMessageDialog(getParent(), game.winner.name + " wins!!!");
				}
			}
		});
		
		calculatePoints();
		
		setTitle("Snake and Ladder");
		setSize(840, 740);
		
		setLayout(new FlowLayout());
		add(btnRollDice);
		setVisible(true);
		
		String input = "2";
		input = JOptionPane.showInputDialog(this, "How many players(2~5)?:", "2");
		colors.put("white", Color.white);
		colors.put("red", Color.red);
		colors.put("black", Color.black);
		colors.put("yellow", Color.yellow);
		colors.put("cyan", Color.cyan);
		colors.put("orange", Color.orange);
		String[] cs = {"white", "red", "black", "yellow", "cyan", "orange"};
		
		int n = Integer.parseInt(input);
		for(int i=1; i<=n; i++) {
			String name = JOptionPane.showInputDialog(this, "Player " + i + " name:", "Player " + i);
			String tokenColor =  JOptionPane.showInputDialog(this, "Player " + i + " token color:", cs[i]);
 
			game.addPlayer(new Player(name, tokenColor, 0));
		}
	}
	
	private void calculatePoints() {
		int padding = 24;
		for(int i=0, n=100; i<10; i++, n--) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 0 * squareSize + padding));
		}
		for(int i=0, n=81; i<10; i++, n++) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 1 * squareSize + padding));
		}
		for(int i=0, n=80; i<10; i++, n--) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 2 * squareSize + padding));
		}
		for(int i=0, n=61; i<10; i++, n++) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 3 * squareSize + padding));
		}
		for(int i=0, n=60; i<10; i++, n--) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 4 * squareSize + padding));
		}
		for(int i=0, n=41; i<10; i++, n++) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 5 * squareSize + padding));
		}
		for(int i=0, n=40; i<10; i++, n--) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 6 * squareSize + padding));
		}
		for(int i=0, n=21; i<10; i++, n++) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 7 * squareSize + padding));
		}
		for(int i=0, n=20; i<10; i++, n--) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 8 * squareSize + padding));
		}
		for(int i=0, n=1; i<10; i++, n++) {
			points.put(n, new Point(marginX + i * squareSize + padding, marginY + 9 * squareSize + padding));
		}
		points.put(0, new Point(marginX + 0 * squareSize + padding, marginY + 10 * squareSize + padding));
		
		points.put(101, new Point(marginX + 10 * squareSize + padding, marginY + 9 * squareSize + padding));
		points.put(102, new Point(marginX + 11 * squareSize + padding, marginY + 9 * squareSize + padding));
	}
	
	@Override
	public void paint(Graphics g) {
		
		// horizontal lines
		for(int i=0; i<11; i++) {
			int x1 = marginX;
			int y1 = marginY + i * squareSize;
			int x2 = marginX + squareSize * 10;
			int y2 = y1;
			
			g.drawLine(x1, y1, x2, y2);
		}
 
		// vertical lines
		for(int i=0; i<11; i++) {
			int x1 = marginX + i * squareSize;
			int y1 = marginY;
			int x2 = x1;
			int y2 = marginY + squareSize * 10;;
 
			g.drawLine(x1, y1, x2, y2);
		}
 
		// numbers
		for(int i=0, n=100; i<10; i++, n--) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 0 * squareSize + padding);
		}
		for(int i=0, n=81; i<10; i++, n++) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 1 * squareSize + padding);
		}
		for(int i=0, n=80; i<10; i++, n--) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 2 * squareSize + padding);
		}
		for(int i=0, n=61; i<10; i++, n++) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 3 * squareSize + padding);
		}
		for(int i=0, n=60; i<10; i++, n--) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 4 * squareSize + padding);
		}
		for(int i=0, n=41; i<10; i++, n++) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 5 * squareSize + padding);
		}
		for(int i=0, n=40; i<10; i++, n--) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 6 * squareSize + padding);
		}
		for(int i=0, n=21; i<10; i++, n++) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 7 * squareSize + padding);
		}
		for(int i=0, n=20; i<10; i++, n--) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 8 * squareSize + padding);
		}
		for(int i=0, n=1; i<10; i++, n++) {
			g.drawString(String.valueOf(n), marginX + i * squareSize + padding, marginY + 9 * squareSize + padding);
		}
 
		// ladders
		Graphics2D g2d = (Graphics2D)g;
		g2d.setStroke(new BasicStroke(4));
		g2d.setColor(Color.blue);
 
		for(Ladder l : game.ladders) {
			g2d.drawLine(points.get(l.base).x, points.get(l.base).y, points.get(l.top).x, points.get(l.top).y);
		}
		
		// snakes
		g2d.setColor(Color.green);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		for(Snake s : game.snakes) {
			// CubicCurve2D.Float(x1, y1, ctrlX1, ctrlY1, ctrlX2, ctrlY2, x2, y2)
			float x1 = points.get(s.head).x;
			float y1 = points.get(s.head).y;
			float x2 = points.get(s.tail).x;
			float y2 = points.get(s.tail).y;
 
//			float dx = Math.abs(x1 - x2) / 3.0f; // One-third distance
//	        float dy = Math.abs(y1 - y2) / 3.0f;
 
	        float ctrlX1;
	        float ctrlY1;
	        float ctrlX2;
	        float ctrlY2;
 
	        if (x1 == x2) {
	            // Vertical Line: Control points curve sideways
	            float offset = Math.abs(y1 - y2) / 3.0f;
	            ctrlX1 = x1 - offset;  // Move left
	            ctrlY1 = y1 + offset;
	            ctrlX2 = x2 + offset;  // Move right
	            ctrlY2 = y2 - offset;
	        } else if (y1 == y2) {
	            // Horizontal Line: Control points curve up and down
	            float offset = Math.abs(x1 - x2) / 3.0f;
	            ctrlX1 = x1 + offset;
	            ctrlY1 = y1 - offset;  // Move up
	            ctrlX2 = x2 - offset;
	            ctrlY2 = y2 + offset;  // Move down
	        } else {
	            // Normal Diagonal Case: Adjust control points along the curve direction
	            float dx = Math.abs(x1 - x2) / 3.0f;
	            float dy = Math.abs(y1 - y2) / 3.0f;
	            ctrlX1 = x1 + dx;
	            ctrlY1 = y1 - dy;
	            ctrlX2 = x2 - dx;
	            ctrlY2 = y2 + dy;
	        }
 
	        	        
			CubicCurve2D c = new CubicCurve2D.Float(x1, y1, ctrlX1, ctrlY1, ctrlX2, ctrlY2, x2, y2);
			g2d.draw(c);
		}
		
		// players
		for(Player p: game.players) {
			g.setColor(colors.get(p.tokenColor));
			g.drawOval( points.get(p.location).x, points.get(p.location).y, (int)(squareSize * 0.35f), (int)(squareSize * 0.35f));
		}
		
		// Dice
		g.setFont(new Font("Arial", Font.PLAIN, 18));
		g.setColor(Color.black);
		g.drawRoundRect(points.get(101).x, points.get(101).y, squareSize - padding, squareSize - padding, padding, padding);
		g.drawRoundRect(points.get(102).x, points.get(102).y, squareSize - padding, squareSize - padding, padding, padding);
		g.drawString(String.valueOf(game.d.die1), points.get(101).x + padding * 2, points.get(101).y + padding * 3);
		g.drawString(String.valueOf(game.d.die2), points.get(102).x + padding * 2, points.get(102).y + padding * 3);
		
	}
	
	public static void main(String[] args) {
		GameAWT x = new GameAWT();
	}
}
