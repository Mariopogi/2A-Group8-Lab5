/*  BINARY SEARCH TREE (BST) OPERATION MENU PROGRAM
    Group 8
    Authors: Domingo, Mario Jr. C. (Leader)
             Dela Cruz, Bic Julian (Members)
    Laboratory Exercise #5
    Date: 11/17/2025

*/

import java.util.Scanner;

public class IT2A_Group8_Lab5 {
    static Scanner scanner = new Scanner(System.in);
    static BinarySearchTree bst = new BinarySearchTree();
    static boolean isTreeEmpty;

    public static void main(String[] args) {
        char choice;

        while (true) {
            clearConsole();
            System.out.println("--------------------------------------------");
            System.out.println("           BST TREE OPERATIONS MENU         ");
            System.out.println("--------------------------------------------\n");
            System.out.println("[S] Show");
            System.out.println("[I] Insert");
            System.out.println("[D] Delete");
            System.out.println("[T] Traverse");
            System.out.println("[Q] Quit");
            System.out.print("Enter First Letter of Your Choice: ");

            choice = getValidatedInput();

            if (choice == '\0') {
                continue;
            }

            switch (choice) {
                case 'S':
                    showBSTWindow(bst);
                    break;
                case 'I':
                    insertBSTValues(bst);
                    break;
                case 'D':
                    deleteBSTValues(bst);
                    break;
                case 'T':
                    traversalMenu(bst);
                    break;
                case 'Q':
                    System.out.println("Exiting the program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select from S, I, D, T, or Q only.\n");
            }
        }
    }

    // Input Validation Method
    public static char getValidatedInput() {
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("\nError: Input cannot be empty. Please enter a valid choice.\n");
            pressEnterToContinue();
            clearConsole();
            return '\0';
        }

        if (input.length() != 1) {
            System.out.println("\nError: Invalid input. Please enter a valid choice\n");
            pressEnterToContinue();
            clearConsole();
            return '\0';
        }

        char ch = Character.toUpperCase(input.charAt(0));

        if (ch == 'S' || ch == 'I' || ch == 'D' || ch == 'T' || ch == 'Q') {
            return ch;
        } else {
            System.out.println("\nError: Invalid choice. Please enter S, I, D, T, or Q only.\n");
            pressEnterToContinue();
            clearConsole();
            return '\0';
        }
    }

    // Press Enter to Continue Method
    public static void pressEnterToContinue() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    // Clear Console Method
    public static void clearConsole() {
        try {
            if (System.console() == null) {
                System.out.print('\u000c');
                return;
            }
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }

        } catch (Exception e) {
            System.out.println("Unable to clear console.");
        }
    }

    // Input integer validation method
    public static int getValidInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter an integer.\n");
                pressEnterToContinue();
                clearConsole();
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a valid integer.\n");
                pressEnterToContinue();
                clearConsole();
            }
        }
    }

    // Insert BST Values Method
    public static void insertBSTValues(BinarySearchTree bst) {
        while (true) {
            clearConsole();

            int value = getValidInteger("Enter value to insert: ");

            if (bst.contains(value)) {
                System.out.println("\nError: Value " + value + " already exists in the tree.");
            } else {
                bst.insert(value);
                System.out.println("\nValue " + value + " inserted successfully.");
            }

            if (!promptTryAgain()) {
                return;
            }
        }
    }

    // Prompt try again method
    public static boolean promptTryAgain() {
        while (true) {
            System.out.print("\nTry Again (Y/N)? ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty() || input.length() != 1) {
                System.out.println("Please enter Y or N only.\n");
                continue;
            }

            char c = Character.toUpperCase(input.charAt(0));
            if (c == 'Y')
                return true; // retry
            if (c == 'N')
                return false; // return to main menu

            System.out.println("Please enter Y or N only.\n");
        }
    }

    // Show BST Window Method
    public static void showBSTWindow(BinarySearchTree bst) {
        if (bst.root == null) {
            clearConsole();
            System.out.println("\nError: The Tree is empty\n");
            pressEnterToContinue();
            return;
        }

        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame f = new javax.swing.JFrame("Binary Search Tree");
            f.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

            javax.swing.JLabel title = new javax.swing.JLabel("Binary Search Tree", javax.swing.SwingConstants.CENTER);
            title.setFont(title.getFont().deriveFont(java.awt.Font.BOLD, 20f));
            title.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 10, 0));

            // auto-scaling panel
            TreePanel treePanel = new TreePanel(bst.root);

            javax.swing.JPanel root = new javax.swing.JPanel(new java.awt.BorderLayout());
            root.add(title, java.awt.BorderLayout.NORTH);
            root.add(treePanel, java.awt.BorderLayout.CENTER);

            f.setContentPane(root);
            f.setSize(800, 600);
            f.setLocationRelativeTo(null);
            f.setResizable(true);
            f.setVisible(true);
        });

        System.out.println("\nBinary Search Tree (BST) window opened. Close it before returning to main menu.\n");
        pressEnterToContinue();
    }

    // ------------------------------------------------ DRAWING PANEL METHODS
    // ------------------------------------------------
    public static class TreePanel extends javax.swing.JPanel {
        private final BinarySearchTree.Node root;

        private final int baseNodeRadius = 22;
        private final int baseVGap = 120;
        private final int baseHStep = 90;
        private final int margin = 30;

        private java.util.Map<BinarySearchTree.Node, java.awt.Point> logicalPos;
        private int logicalWidth, logicalHeight;

        public TreePanel(BinarySearchTree.Node root) {
            this.root = root;
            setBackground(java.awt.Color.WHITE);
            computeLayout();
        }

        private int height(BinarySearchTree.Node n) {
            if (n == null)
                return 0;
            return 1 + Math.max(height(n.left), height(n.right));
        }

        private void computeLayout() {
            logicalPos = new java.util.HashMap<>();
            int h = Math.max(1, height(root));

            int[] col = new int[] { 0 };
            assignInorderPositions(root, 0, col);

            int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
            int minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;
            for (java.awt.Point p : logicalPos.values()) {
                minX = Math.min(minX, p.x);
                maxX = Math.max(maxX, p.x);
                minY = Math.min(minY, p.y);
                maxY = Math.max(maxY, p.y);
            }

            int shiftX = -minX + baseNodeRadius;
            int shiftY = -minY + baseNodeRadius;
            for (java.util.Map.Entry<BinarySearchTree.Node, java.awt.Point> e : logicalPos.entrySet()) {
                e.getValue().translate(shiftX, shiftY);
            }

            logicalWidth = (maxX - minX) + baseNodeRadius * 2;
            logicalHeight = (maxY - minY) + baseNodeRadius * 2;
        }

        private void assignInorderPositions(BinarySearchTree.Node n, int depth, int[] col) {
            if (n == null)
                return;
            assignInorderPositions(n.left, depth + 1, col);

            int x = col[0] * baseHStep;
            int y = depth * baseVGap;
            logicalPos.put(n, new java.awt.Point(x, y));
            col[0]++;

            assignInorderPositions(n.right, depth + 1, col);
        }

        @Override
        protected void paintComponent(java.awt.Graphics g1) {
            super.paintComponent(g1);
            java.awt.Graphics2D g = (java.awt.Graphics2D) g1;
            g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

            int W = getWidth(), H = getHeight();
            int availW = Math.max(1, W - margin * 2);
            int availH = Math.max(1, H - margin * 2);

            double scaleX = (logicalWidth == 0) ? 1.0 : (double) availW / logicalWidth;
            double scaleY = (logicalHeight == 0) ? 1.0 : (double) availH / logicalHeight;
            double scale = Math.min(scaleX, scaleY);

            double drawW = logicalWidth * scale, drawH = logicalHeight * scale;
            double offX = (W - drawW) / 2.0, offY = (H - drawH) / 2.0;

            java.awt.geom.AffineTransform old = g.getTransform();
            g.translate(offX, offY);
            g.scale(scale, scale);

            java.awt.Color edge = new java.awt.Color(34, 139, 34);
            java.awt.Color fill = new java.awt.Color(198, 234, 198);

            g.setStroke(new java.awt.BasicStroke(3f));
            drawEdges(g, root, edge);
            drawNodes(g, root, edge, fill);

            g.setTransform(old);
        }

        private void drawEdges(java.awt.Graphics2D g, BinarySearchTree.Node n, java.awt.Color edge) {
            if (n == null)
                return;
            g.setColor(edge);
            java.awt.Point p = logicalPos.get(n);
            if (n.left != null) {
                java.awt.Point c = logicalPos.get(n.left);
                g.drawLine(p.x, p.y, c.x, c.y);
            }
            if (n.right != null) {
                java.awt.Point c = logicalPos.get(n.right);
                g.drawLine(p.x, p.y, c.x, c.y);
            }
            drawEdges(g, n.left, edge);
            drawEdges(g, n.right, edge);
        }

        private void drawNodes(java.awt.Graphics2D g, BinarySearchTree.Node n,
                java.awt.Color edge, java.awt.Color fill) {
            if (n == null)
                return;
            java.awt.Point p = logicalPos.get(n);
            int r = baseNodeRadius, d = r * 2;

            g.setColor(fill);
            g.fillOval(p.x - r, p.y - r, d, d);
            g.setColor(edge);
            g.drawOval(p.x - r, p.y - r, d, d);

            String s = String.valueOf(n.value);
            g.setFont(getFont().deriveFont(java.awt.Font.BOLD, 14f));
            java.awt.FontMetrics fm = g.getFontMetrics();
            int tx = p.x - fm.stringWidth(s) / 2;
            int ty = p.y + (fm.getAscent() - fm.getDescent()) / 2;
            g.drawString(s, tx, ty);

            drawNodes(g, n.left, edge, fill);
            drawNodes(g, n.right, edge, fill);
        }
    }
    // -------------------------------------------------------------------------------------------------------------------

    // Delete BST Values Method
    public static void deleteBSTValues(BinarySearchTree bst) {
        while (true) {
            clearConsole();

            if (bst.root == null) {
                System.out.println("Error: Cannot delete values, the tree is empty.\n");
                pressEnterToContinue();
                return;
            }

            int value = getValidInteger("Enter value to delete: ");

            if (!bst.contains(value)) {
                System.out.println("\nError: Value " + value + " was not found in the tree.");
            } else {
                bst.delete(value);
                System.out.println("\n" + value + " Successfully Deleted!");
            }

            if (!promptTryAgain()) {
                return;
            }
        }
    }

    public static void traversalMenu(BinarySearchTree bst) {
        if (bst.root == null) {
            clearConsole();
            System.out.println("\nError: The Tree is empty\n");
            pressEnterToContinue();
            return;
        }

        int choice;
        while (true) {
            clearConsole();
            System.out.println("--------------------------------------------");
            System.out.println("           TREE TRAVERSAL MENU              ");
            System.out.println("--------------------------------------------\n");
            System.out.println("[1] InOrder");
            System.out.println("[2] PreOrder");
            System.out.println("[3] PostOrder");
            System.out.println("[4] Exit");

            choice = getValidInteger("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    clearConsole();
                    System.out.println("InOrder Traversal:");
                    bst.inOrder(); 
                    pressEnterToContinue();
                    break;

                case 2:
                    clearConsole();
                    System.out.println("PreOrder Traversal:");
                    bst.preOrder(); 
                    pressEnterToContinue();
                    break;

                case 3:
                    clearConsole();
                    System.out.println("PostOrder Traversal:");
                    bst.postOrder(); 
                    pressEnterToContinue();
                    break;

                case 4:
                    return; 
                default:
                    System.out.println("\nInvalid choice. Please select from 1, 2, 3, or 4 only.\n");
                    pressEnterToContinue();
            }
        }
    }

}

class BinarySearchTree {

    // Node
    public static class Node {
        public int value;
        public Node left, right;

        public Node(int v) {
            this.value = v;
        }
    }

    // Root of the BST
    public Node root;

    // Search
    public boolean contains(int value) {
        Node curr = root;
        while (curr != null) {
            if (value == curr.value)
                return true;
            curr = (value < curr.value) ? curr.left : curr.right;
        }
        return false;
    }

    // Insert
    public void insert(int value) {
        if (root == null) {
            root = new Node(value);
            return;
        }
        Node curr = root;
        while (true) {
            if (value == curr.value) {
                return;
            } else if (value < curr.value) {
                if (curr.left == null) {
                    curr.left = new Node(value);
                    return;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {
                    curr.right = new Node(value);
                    return;
                }
                curr = curr.right;
            }
        }
    }

    // Delete using Inorder Successor (Method 1)
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private Node deleteRec(Node node, int key) {
        if (node == null)
            return null;

        if (key < node.value) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.value) {
            node.right = deleteRec(node.right, key);
        } else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;

            Node succ = minValueNode(node.right);
            node.value = succ.value;
            node.right = deleteRec(node.right, succ.value);
        }
        return node;
    }

    private Node minValueNode(Node n) {
        while (n.left != null)
            n = n.left;
        return n;
    }

    // Traversal
    public void inOrder() {
        inOrderRec(root);
        System.out.println();
    }

    public void preOrder() {
        preOrderRec(root);
        System.out.println();
    }

    public void postOrder() {
        postOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node n) {
        if (n == null)
            return;
        inOrderRec(n.left);
        System.out.print(n.value + " ");
        inOrderRec(n.right);
    }

    private void preOrderRec(Node n) {
        if (n == null)
            return;
        System.out.print(n.value + " ");
        preOrderRec(n.left);
        preOrderRec(n.right);
    }

    private void postOrderRec(Node n) {
        if (n == null)
            return;
        postOrderRec(n.left);
        postOrderRec(n.right);
        System.out.print(n.value + " ");
    }
}