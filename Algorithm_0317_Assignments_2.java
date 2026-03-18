public class Algorithm_0317_Assignments_2 {

    // 定義二元樹的節點 (Node structure: key, left, right)
    static class TreeNode {
        String key;
        TreeNode left;
        TreeNode right;

        public TreeNode(String key) {
            this.key = key;
            this.left = null;
            this.right = null;
        }
    }

    // 定義二元樹 (Binary Tree)
    static class BinaryTree {
        TreeNode root;

        public BinaryTree() {
            root = null;
        }

        // 計算特定節點的深度 (Depth: Root 到該節點的邊數)
        public int getDepth(TreeNode node, String targetKey, int currentDepth) {
            if (node == null) {
                return -1; // 找不到該節點
            }
            if (node.key.equals(targetKey)) {
                return currentDepth;
            }
            
            // 往左子樹找
            int leftDepth = getDepth(node.left, targetKey, currentDepth + 1);
            if (leftDepth != -1) {
                return leftDepth;
            }
            // 往右子樹找
            return getDepth(node.right, targetKey, currentDepth + 1);
        }

        // 計算整棵樹的高度 (Height: 最大深度)
        public int getHeight(TreeNode node) {
            if (node == null) {
                return -1; // 簡報中 Root 的 depth 為 0，因此 null 回傳 -1 才能讓單一 Root 高度為 0
            }
            int leftHeight = getHeight(node.left);
            int rightHeight = getHeight(node.right);
            return Math.max(leftHeight, rightHeight) + 1;
        }

        // 計算目前樹中的實際節點總數
        public int countNodes(TreeNode node) {
            if (node == null) {
                return 0;
            }
            return 1 + countNodes(node.left) + countNodes(node.right);
        }
    }

    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println(" Assignment 2: Rooted Tree & Binary Tree Properties Implementation");
        System.out.println("===============================================================\n");

        BinaryTree tree = new BinaryTree();

        // 根據簡報建構特定的二元樹結構 (Level 0: A, Level 1: B,C, Level 2: D,E,F,G)
        System.out.println(">>> Constructing the Binary Tree...");
        tree.root = new TreeNode("A");
        tree.root.left = new TreeNode("B");
        tree.root.right = new TreeNode("C");
        
        tree.root.left.left = new TreeNode("D");
        tree.root.left.right = new TreeNode("E");
        
        tree.root.right.left = new TreeNode("F");
        tree.root.right.right = new TreeNode("G");
        
        System.out.println("          [A]          <- Level 0");
        System.out.println("         /   \\");
        System.out.println("      [B]     [C]      <- Level 1");
        System.out.println("      / \\     / \\");
        System.out.println("    [D] [E] [F] [G]    <- Level 2\n");

        System.out.println("--- 1. Testing Node Depth ---");
        System.out.println("Depth of Node 'A' (Root): " + tree.getDepth(tree.root, "A", 0));
        System.out.println("Depth of Node 'B': " + tree.getDepth(tree.root, "B", 0));
        System.out.println("Depth of Node 'F': " + tree.getDepth(tree.root, "F", 0));

        System.out.println("\n--- 2. Testing Tree Height ---");
        int h = tree.getHeight(tree.root);
        System.out.println("Tree Height (h = max depth): " + h);

        System.out.println("\n--- 3. Verifying Binary Tree Maximum Nodes Formula ---");
        int actualNodes = tree.countNodes(tree.root);
        // 計算理論上的最大節點數: N_max = 2^(h+1) - 1
        int maxNodes = (int) Math.pow(2, h + 1) - 1;
        
        System.out.println("Actual Number of Nodes: " + actualNodes);
        System.out.println("Theoretical Max Nodes (N_max = 2^(h+1) - 1): " + maxNodes);
        
        if (actualNodes == maxNodes) {
            System.out.println("[Result] This is a Perfect Binary Tree. The formula holds true.");
        }

        System.out.println("\n===============================================================");
        System.out.println(" Execution Completed. Ready for IEEE Paper Screenshot.");
        System.out.println("===============================================================");
    }
}