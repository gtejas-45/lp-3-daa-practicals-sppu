import java.util.PriorityQueue;

// Node class to represent each character and its frequency
class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
        this.left = null;
        this.right = null;
    }
}

public class HuffmanCoding {

    // Recursive function to print Huffman codes
    static void printCodes(Node root, String code) {
        if (root == null)
            return;

        // If leaf node → print character and its code
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }

        // Traverse left and right
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    // Main function to build Huffman Tree and print codes
    static void huffmanEncode(char[] characters, int[] freq) {
        int n = characters.length;

        // Min-heap based on frequency (greedy step)
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.freq - b.freq);

        // Step 1: Create leaf nodes for each character and add to priority queue
        for (int i = 0; i < n; i++) {
            pq.add(new Node(characters[i], freq[i]));
        }

        // Step 2: Repeat until only one node (root) remains
        while (pq.size() > 1) {
            // Remove two nodes with the smallest frequency
            Node left = pq.poll();
            Node right = pq.poll();

            // Create new internal node with frequency = sum of both
            Node newNode = new Node('-', left.freq + right.freq);
            newNode.left = left;
            newNode.right = right;

            // Add new node back to the queue
            pq.add(newNode);
        }

        // Step 3: Root of Huffman Tree
        Node root = pq.peek();

        // Step 4: Print Huffman codes
        System.out.println("Character : Huffman Code");
        printCodes(root, "");
    }

    public static void main(String[] args) {
        // Example input
        char[] characters = { 'A', 'B', 'C', 'D', 'E', 'F' };
        int[] freq = { 5, 9, 12, 13, 16, 45 };

        // Function call
        huffmanEncode(characters, freq);
    }
}
