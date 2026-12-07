package JavaGame;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

@SuppressWarnings("serial")
public class ClickingGame extends JFrame {

	JLabel money;
	JLabel depth;
	JLabel dura;
	JLabel ore;
	JProgressBar duraBar;
	JLabel bestDep;

	JButton drop;
	JButton repair;
	JButton duraShop;
	JButton valShop;
	JButton strShop;
	JButton pickShop;

	JLabel image;
	JLabel image2;

	int currMon = 0;
	int currDep = 0;
	int maxDura = 100;
	int currDura = maxDura;
	String currOre = "Coal";
	int currOreValue = 5;
	String currPick = "Wood";
	double strMult = 1.0;
	int currHard = 5;
	int bestDepth = 0;
	double currVal = 1;

	int strLevel = 0;
	int maxStrLevel = 10;

	int pickNum = 0;
	String[] pickTypes = { "Wood", "Stone", "Iron", "Gold", "Diamond", "Netherite", "Obsidian", "Crystal",
			"Celestial" };
	String[] pickImages = { "images/woodPick.png", "images/stonePick.png", "images/ironPick.png", "images/goldPick.png",
			"images/diaPick.png", "images/nethPick.png", "images/ObsiPick.png", "images/manaPick.png",
			"images/celPick.png" };

	int repairCost = maxDura / 3;
	int durCost = 20;
	int strCost = 15;
	int valCost = 30;
	int pickCost = 200;

	public ClickingGame() {
		setTitle("Deep Mine");
		setSize(800, 700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		createTopPanel();
		createCenterPanel();
		createBottomPanel();
		
		JOptionPane.showMessageDialog(this,
	            "WELCOME TO DEEP MINE!\n\n" +
	            "Goal:\n" +
	            "• Upgrade your pickaxe to the Celestial Pickaxe.\n" +
	            "• Mine deep enough to find a Cosmic Stone.\n" +
	            "• Break a Cosmic Stone using the Celestial Pickaxe to win.\n\n" +
	            "Be careful!\n" +
	            "If your pickaxe breaks and you can't afford repairs, you lose.");
		
		setVisible(true);
	}

	private void createTopPanel() {
		JPanel top = new JPanel();
		money = new JLabel("Money: $" + currMon);
		bestDep = new JLabel("Your Best Depth: " + bestDepth);
		top.add(money);
		top.add(Box.createHorizontalStrut(50));
		top.add(bestDep);
		add(top, BorderLayout.NORTH);
	}

	private void createCenterPanel() {
		ImageIcon cave = new ImageIcon("images/cave.png");
		Image caveImg = cave.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
		cave = new ImageIcon(caveImg);
		JLabel middle = new JLabel(cave);
		middle.setLayout(new BoxLayout(middle, BoxLayout.Y_AXIS));

		ImageIcon pick = new ImageIcon("images/woodPick.png"); // Pick
		Image scaledPick = pick.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		image = new JLabel(new ImageIcon(scaledPick));
		image.setAlignmentX(Component.CENTER_ALIGNMENT);

		ImageIcon coal = new ImageIcon("images/coal.png"); // Ore
		Image scaledCoal = coal.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
		image2 = new JLabel(new ImageIcon(scaledCoal));
		image2.setAlignmentX(Component.CENTER_ALIGNMENT);

		middle.add(Box.createVerticalGlue());
		middle.add(image);
		middle.add(Box.createVerticalStrut(5));
		middle.add(image2);
		middle.add(Box.createVerticalGlue());

		add(middle, BorderLayout.CENTER);
	}

	private void createBottomPanel() {

		JPanel bot = new JPanel();
		bot.setLayout(new GridLayout(3, 1));

		JPanel stats = new JPanel(); // Current Stats
		depth = new JLabel("Depth: 0");
		duraBar = new JProgressBar(0, maxDura);
		duraBar.setValue(100);
		duraBar.setStringPainted(true);
		duraBar.setValue(currDura);
		duraBar.setString("Durability: " + currDura + " / " + maxDura);
		ore = new JLabel("Current Ore: Coal");
		stats.add(depth);
		stats.add(duraBar);
		stats.add(ore);

		JPanel play = new JPanel(); // Play buttons
		drop = new JButton("Mine");
		drop.addActionListener(e -> mine());
		repair = new JButton("Repair($" + repairCost + ")");
		repair.addActionListener(e -> repairPick());
		play.add(drop);
		play.add(repair);

		JPanel store = new JPanel(); // Shop
		store.setLayout(new BorderLayout());
		JLabel shopTitle = new JLabel("SHOP");
		shopTitle.setHorizontalAlignment(SwingConstants.CENTER);
		shopTitle.setFont(new Font("Arial", Font.BOLD, 18));
		JPanel shopButtons = new JPanel();
		duraShop = new JButton("Durability($" + durCost + ")");
		duraShop.addActionListener(e -> upgrDur());
		valShop = new JButton("Value($" + valCost + ")");
		valShop.addActionListener(e -> upgrVal());
		strShop = new JButton("Strength($" + strCost + ")");
		strShop.addActionListener(e -> upgrStr());
		pickShop = new JButton("Pickaxe($" + pickCost + ")");
		pickShop.addActionListener(e -> upgrPick());
		shopButtons.add(duraShop);
		shopButtons.add(valShop);
		shopButtons.add(strShop);
		shopButtons.add(pickShop);
		store.add(shopTitle, BorderLayout.NORTH);
		store.add(shopButtons, BorderLayout.CENTER);

		bot.add(stats);
		bot.add(play);
		bot.add(store);

		add(bot, BorderLayout.SOUTH);

	}

	private void mine() {
		if (currPick.equals("Celestial") && currOre.equals("Cosmic")) {
			JOptionPane.showMessageDialog(this,
					"Congratulations!\n\nYou mined the Celestial Stone with the Celestial Pickaxe!\n\nYou Win!");
			System.exit(0);
		}
		if (currDura <= 0) {
			JOptionPane.showMessageDialog(this, "Your pickaxe is broken!");
			return;
		}
		currDep++;
		currDura -= (int) (currHard * strMult);
		if (currDura <= 0) {
			if (currDep > bestDepth) {
				bestDepth = currDep;
				bestDep.setText("Your Best Depth: " + (bestDepth - 1));
			}
			currDura = 0;
			duraBar.setValue(currDura);
			duraBar.setString("Durability: 0 / " + maxDura);
			JOptionPane.showMessageDialog(this, "Your pickaxe broke at depth " + (currDep - 1) + "!");
			return;
		}
		currMon += currOreValue * currVal;
		money.setText("Money: $" + currMon);
		generateOre();
		depth.setText("Depth: " + currDep);
		duraBar.setValue(currDura);
		duraBar.setString("Durability: " + currDura + " / " + maxDura);
	}

	private void generateOre() {
		Random rand = new Random();
		int roll = rand.nextInt(100);
		if (currDep < 25) {
			if (roll < 70) {
				setOre("Coal", 5, 5, "images/coal.png");
			} else {
				setOre("Iron", 10, 10, "images/iron.png");
			}
		} else if (currDep < 50) {
			if (roll < 50) {
				setOre("Coal", 5, 5, "images/coal.png");
			} else if (roll < 80) {
				setOre("Iron", 10, 10, "images/iron.png");
			} else {
				setOre("Gold", 25, 15, "images/gold.png");
			}
		} else if (currDep < 100) {
			if (roll < 40) {
				setOre("Iron", 10, 10, "images/iron.png");
			} else if (roll < 65) {
				setOre("Gold", 25, 15, "images/gold.png");
			} else if (roll < 85) {
				setOre("Redstone", 50, 20, "images/redstone.png");
			} else if (roll < 95) {
				setOre("Lapis", 75, 25, "images/ll.png");
			} else {
				setOre("Diamond", 150, 35, "images/diamond.png");
			}
		} else {
			if (roll < 20) {
				setOre("Diamond", 150, 35, "images/diamond.png");
			} else if (roll < 50) {
				setOre("Emerald", 300, 50, "images/em.png");
			} else if (roll < 75) {
				setOre("Netherite", 500, 75, "images/neth.png");
			} else if (roll < 95) {
				setOre("Amethyst", 1000, 100, "images/cry.png");
			} else {
				setOre("Cosmic", 5000, 150, "images/cos.png");
			}
		}
	}

	private void setOre(String oreName, int value, int hardness, String imagePath) {
		currOre = oreName;
		currOreValue = value;
		currHard = hardness;
		ore.setText("Current Ore: " + oreName);
		ImageIcon oreIcon = new ImageIcon(imagePath);
		Image scaledOre = oreIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
		image2.setIcon(new ImageIcon(scaledOre));
	}

	private void repairPick() {
		repairCost = maxDura / 3;
		if (currMon < repairCost && currDura <= 0) {
			JOptionPane.showMessageDialog(this, "GAME OVER!\n\n" + "Your pickaxe broke and you couldn't afford the $"
					+ repairCost + " repair cost.");
			System.exit(0);
			return;
		}
		if(currMon < repairCost) {
			JOptionPane.showMessageDialog(this, "You need $"+ repairCost + " repair cost.");
			return;
			}
		currMon -= repairCost;
		currDura = maxDura;
		currDep = 0;
		money.setText("Money: $" + currMon);
		depth.setText("Depth: 0");
		duraBar.setValue(currDura);
		duraBar.setString("Durability: " + currDura + " / " + maxDura);

	}

	private void upgrDur() {
		if (currMon < durCost) {
			JOptionPane.showMessageDialog(this, "Need $" + durCost + " to increase durability!");
			return;
		}
		currMon -= durCost;
		maxDura += 50;
		repairCost = maxDura / 3;
		durCost *= 2;
		money.setText("Money: $" + currMon);
		duraBar.setValue(currDura);
		duraBar.setString("Durability: " + currDura + " / " + maxDura);
		duraBar.setMaximum(maxDura);
		duraShop.setText("Durability($" + durCost + ")");
		repair.setText("Repair($" + repairCost + ")");
	}

	private void upgrVal() {
		if (currMon < valCost) {
			JOptionPane.showMessageDialog(this, "Need $" + valCost + " to Increase Ore Value!");
			return;
		}
		currMon -= valCost;
		currVal += .5;
		valCost *= 3;
		money.setText("Money: $" + currMon);
		valShop.setText("Value($" + valCost + ")");
	}

	private void upgrStr() {
		if (strLevel >= maxStrLevel) {
			JOptionPane.showMessageDialog(this, "Strength is maxed!");
			return;
		}
		if (currMon < strCost) {
			JOptionPane.showMessageDialog(this, "Need $" + strCost + " to Increase Strength!");
			return;
		}
		currMon -= strCost;
		strLevel++;

		strMult -= 0.07;
		strCost *= 3;
		money.setText("Money: $" + currMon);
		if (strLevel >= maxStrLevel) {
			strShop.setText("Strength (MAX)");
			strShop.setEnabled(false);
		} else {
			strShop.setText("Strength Lv." + strLevel + " ($" + strCost + ")");
		}
	}

	private void upgrPick() {
		if (pickNum >= pickTypes.length - 1) {
			JOptionPane.showMessageDialog(this, "You Have the Best Pickaxe!");
			return;
		}
		if (currMon < pickCost) {
			JOptionPane.showMessageDialog(this, "Need $" + pickCost + " to buy a new Pick");
			return;
		}
		currMon -= pickCost;
		pickNum++;
		pickCost *= 3;
		currVal *= 3;
		maxDura = (int) (maxDura * 1.25);
		currDura = maxDura;
		ImageIcon pick = new ImageIcon(pickImages[pickNum]);
		Image scaledPick = pick.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		image.setIcon(new ImageIcon(scaledPick));
		currPick = pickTypes[pickNum];
		if(pickNum >= pickTypes.length - 1) {
		    pickShop.setText("Pickaxe (MAX)");
		    pickShop.setEnabled(false);
		}
		else {
		    pickShop.setText("Pickaxe($" + pickCost + ")");
		}
		repairCost = maxDura / 3;
		repair.setText("Repair($" + repairCost + ")");
		duraBar.setMaximum(maxDura);
		duraBar.setValue(currDura);
		duraBar.setString("Durability: " + currDura + " / " + maxDura);
	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> new ClickingGame());

	}

}