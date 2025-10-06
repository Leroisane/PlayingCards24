import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.File;

public class CardGame24 extends JFrame {
    private JPanel cardPanel;
    private JLabel[] cardLabels;
    private JTextField expressionField;
    private JButton verifyButton;
    private JButton shuffleButton;
    private JLabel messageLabel;
    private int[] currentCards;
    private Random random;
    
    // Card dimensions
    private static final int CARD_WIDTH = 100;
    private static final int CARD_HEIGHT = 140;
    
    public CardGame24() {
        random = new Random();
        currentCards = new int[4];
        
        // Setup main frame
        setTitle("Exercise20_13 - The 24-Point Card Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);
        
        // Initialize components
        initializeComponents();
        
        // Initial shuffle
        shuffleCards();
        
        // Pack and center window
        pack();
        setLocationRelativeTo(null);
    }
    
    private void initializeComponents() {
        // Top panel for message
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        messageLabel = new JLabel(" ");
        messageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        messageLabel.setForeground(Color.RED);
        topPanel.add(messageLabel);
        
        // Shuffle button in top right
        shuffleButton = new JButton("Shuffle");
        shuffleButton.setFont(new Font("Arial", Font.BOLD, 12));
        shuffleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                shuffleCards();
            }
        });
        topPanel.add(shuffleButton);
        
        // Center panel for cards
        cardPanel = new JPanel();
        cardPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        cardPanel.setBackground(new Color(0, 128, 0)); // Green table
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        cardLabels = new JLabel[4];
        
        for (int i = 0; i < 4; i++) {
            cardLabels[i] = new JLabel();
            cardLabels[i].setPreferredSize(new Dimension(CARD_WIDTH, CARD_HEIGHT));
            cardLabels[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            cardLabels[i].setHorizontalAlignment(SwingConstants.CENTER);
            cardLabels[i].setVerticalAlignment(SwingConstants.CENTER);
            cardLabels[i].setOpaque(true);
            cardLabels[i].setBackground(Color.WHITE);
            cardPanel.add(cardLabels[i]);
        }
        
        // Bottom panel for input and buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel promptLabel = new JLabel("Enter an expression:");
        promptLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        expressionField = new JTextField(20);
        expressionField.setFont(new Font("Arial", Font.PLAIN, 14));
        expressionField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verifyExpression();
            }
        });
        
        verifyButton = new JButton("Verify");
        verifyButton.setFont(new Font("Arial", Font.BOLD, 12));
        verifyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verifyExpression();
            }
        });
        
        bottomPanel.add(promptLabel);
        bottomPanel.add(expressionField);
        bottomPanel.add(verifyButton);
        
        // Add panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(cardPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Add padding
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    private void shuffleCards() {
        Set<Integer> usedCards = new HashSet<Integer>();
        
        // Generate 4 unique random cards (1-52)
        for (int i = 0; i < 4; i++) {
            int card;
            do {
                card = random.nextInt(52) + 1;
            } while (usedCards.contains(card));
            
            usedCards.add(card);
            currentCards[i] = card;
        }
        
        // Update card display
        updateCardDisplay();
        
        // Clear message and expression
        messageLabel.setText(" ");
        expressionField.setText("");
        expressionField.requestFocus();
    }
    
    private void updateCardDisplay() {
        for (int i = 0; i < 4; i++) {
            int cardNum = currentCards[i];
            
            // Try to load image first
            ImageIcon cardIcon = loadCardImage(cardNum);
            
            if (cardIcon != null) {
                // Scale image to fit
                Image scaledImage = cardIcon.getImage().getScaledInstance(
                    CARD_WIDTH - 4, CARD_HEIGHT - 4, Image.SCALE_SMOOTH);
                cardLabels[i].setIcon(new ImageIcon(scaledImage));
                cardLabels[i].setText("");
            } else {
                // Use text representation if image not found
                cardLabels[i].setIcon(null);
                String cardText = getCardText(cardNum);
                cardLabels[i].setText("<html><div style='text-align: center; font-size: 24px;'>" 
                    + cardText + "</div></html>");
            }
        }
    }
    
    private ImageIcon loadCardImage(int cardNum) {
        try {
            // Try multiple paths for image loading
            String[] possiblePaths = {
                "images/" + cardNum + ".png",
                "../images/" + cardNum + ".png",
                "./images/" + cardNum + ".png"
            };
            
            for (String path : possiblePaths) {
                File imageFile = new File(path);
                if (imageFile.exists()) {
                    return new ImageIcon(path);
                }
            }
            
            // Try loading from classpath
            java.net.URL imageURL = getClass().getResource("/images/" + cardNum + ".png");
            if (imageURL != null) {
                return new ImageIcon(imageURL);
            }
        } catch (Exception e) {
            // Image not found, will use text representation
        }
        return null;
    }
    
    private String getCardText(int cardNum) {
        int position = ((cardNum - 1) % 13) + 1;
        int suitIndex = (cardNum - 1) / 13;
        
        String[] suits = {"♠", "♥", "♦", "♣"};
        String rank;
        
        if (position == 1) rank = "A";
        else if (position == 11) rank = "J";
        else if (position == 12) rank = "Q";
        else if (position == 13) rank = "K";
        else rank = String.valueOf(position);
        
        // Set color based on suit (hearts and diamonds are red)
        String color = (suitIndex == 1 || suitIndex == 2) ? "red" : "black";
        
        return "<span style='color: " + color + ";'>" + rank + "<br>" + suits[suitIndex] + "</span>";
    }
    
    private int getCardValue(int cardNum) {
        int position = ((cardNum - 1) % 13) + 1;
        if (position == 1) return 1;  // Ace
        if (position == 11) return 11; // Jack
        if (position == 12) return 12; // Queen
        if (position == 13) return 13; // King
        return position;
    }
    
    private void verifyExpression() {
        String expression = expressionField.getText().trim();
        
        if (expression.isEmpty()) {
            showMessage("Please enter an expression", false);
            return;
        }
        
        try {
            // Extract numbers from expression
            ArrayList<Integer> numbersInExpr = new ArrayList<Integer>();
            StringBuilder currentNumber = new StringBuilder();
            
            for (int idx = 0; idx < expression.length(); idx++) {
                char c = expression.charAt(idx);
                if (Character.isDigit(c)) {
                    currentNumber.append(c);
                } else {
                    if (currentNumber.length() > 0) {
                        numbersInExpr.add(Integer.parseInt(currentNumber.toString()));
                        currentNumber = new StringBuilder();
                    }
                }
            }
            if (currentNumber.length() > 0) {
                numbersInExpr.add(Integer.parseInt(currentNumber.toString()));
            }
            
            // Check if we have exactly 4 numbers
            if (numbersInExpr.size() != 4) {
                showMessage("The numbers in the expression don't match the numbers in the set", false);
                return;
            }
            
            // Get card values and sort both arrays
            ArrayList<Integer> cardValues = new ArrayList<Integer>();
            for (int card : currentCards) {
                cardValues.add(getCardValue(card));
            }
            Collections.sort(cardValues);
            Collections.sort(numbersInExpr);
            
            // Check if numbers match
            boolean numbersMatch = true;
            for (int i = 0; i < 4; i++) {
                if (!cardValues.get(i).equals(numbersInExpr.get(i))) {
                    numbersMatch = false;
                    break;
                }
            }
            
            if (!numbersMatch) {
                showMessage("The numbers in the expression don't match the numbers in the set", false);
                return;
            }
            
            // Evaluate expression using custom evaluator
            double result = evaluateExpression(expression);
            
            // Check if result equals 24
            if (Math.abs(result - 24.0) < 0.0001) {
                showMessage("Correct", true);
            } else {
                showMessage("Incorrect result", false);
            }
            
        } catch (Exception e) {
            showMessage("Invalid expression", false);
        }
    }
    
    // Custom expression evaluator to replace ScriptEngine
    private double evaluateExpression(String expression) throws Exception {
        return new ExpressionEvaluator(expression).evaluate();
    }
    
    private void showMessage(String message, boolean isCorrect) {
        messageLabel.setText(message);
        messageLabel.setForeground(isCorrect ? new Color(0, 128, 0) : Color.RED);
    }
    
    // Inner class for expression evaluation
    private class ExpressionEvaluator {
        private String expr;
        private int pos;
        
        public ExpressionEvaluator(String expression) {
            this.expr = expression.replaceAll("\\s+", ""); // Remove whitespace
            this.pos = 0;
        }
        
        public double evaluate() throws Exception {
            double result = parseExpression();
            if (pos < expr.length()) {
                throw new Exception("Unexpected character: " + expr.charAt(pos));
            }
            return result;
        }
        
        private double parseExpression() throws Exception {
            double result = parseTerm();
            
            while (pos < expr.length()) {
                char op = expr.charAt(pos);
                if (op == '+' || op == '-') {
                    pos++;
                    double term = parseTerm();
                    if (op == '+') {
                        result += term;
                    } else {
                        result -= term;
                    }
                } else {
                    break;
                }
            }
            
            return result;
        }
        
        private double parseTerm() throws Exception {
            double result = parseFactor();
            
            while (pos < expr.length()) {
                char op = expr.charAt(pos);
                if (op == '*' || op == '/') {
                    pos++;
                    double factor = parseFactor();
                    if (op == '*') {
                        result *= factor;
                    } else {
                        if (factor == 0) {
                            throw new Exception("Division by zero");
                        }
                        result /= factor;
                    }
                } else {
                    break;
                }
            }
            
            return result;
        }
        
        private double parseFactor() throws Exception {
            if (pos >= expr.length()) {
                throw new Exception("Unexpected end of expression");
            }
            
            char c = expr.charAt(pos);
            
            // Handle parentheses
            if (c == '(') {
                pos++;
                double result = parseExpression();
                if (pos >= expr.length() || expr.charAt(pos) != ')') {
                    throw new Exception("Missing closing parenthesis");
                }
                pos++;
                return result;
            }
            
            // Handle negative numbers
            if (c == '-') {
                pos++;
                return -parseFactor();
            }
            
            // Handle positive numbers
            if (c == '+') {
                pos++;
                return parseFactor();
            }
            
            // Parse number
            return parseNumber();
        }
        
        private double parseNumber() throws Exception {
            int start = pos;
            
            while (pos < expr.length() && (Character.isDigit(expr.charAt(pos)) || expr.charAt(pos) == '.')) {
                pos++;
            }
            
            if (start == pos) {
                throw new Exception("Expected number at position " + pos);
            }
            
            String numberStr = expr.substring(start, pos);
            try {
                return Double.parseDouble(numberStr);
            } catch (NumberFormatException e) {
                throw new Exception("Invalid number: " + numberStr);
            }
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show GUI
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CardGame24 game = new CardGame24();
                game.setVisible(true);
            }
        });
    }
}