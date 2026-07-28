import java.util.Scanner;

class Trie { 
    private TrieNode root; 
    public Trie() { 
        root = new TrieNode(); 
    }

     public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("cat");
        System.out.println("Word inserted!");
    }
    public void insert(String word) { 
        TrieNode current = root; 
        for (int i = 0; i < word.length(); i++) { 
            char ch = word.charAt(i); 
            int index = ch - 'a'; 
            if (current.children[index] == null) { 
                current.children[index] = new TrieNode(); 
            } 
            current = current.children[index]; 
        } 
        current.isEnd = true; 
    }
}