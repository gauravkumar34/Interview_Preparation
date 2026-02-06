package Tries;

class Tries {
    public class TrieNode{
        // it hold 5 functions add, contains, setflag, getflag, move
        TrieNode[] links = new TrieNode[26];
        boolean flag = false;

        public boolean contains(char ch){
            return links[ch - 'a'] != null;
        }
        public void addChar(char ch, TrieNode address){
            links[ch - 'a'] = address;
        }
        public void setFlag(){
            flag = true;
        }
        public boolean getFlag(){
            return flag;
        }
        TrieNode move(char ch){
            return links[ch - 'a'];
        }
    }
    TrieNode root;
    public Tries() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        int n = word.length();
        for(int i=0; i < n;i++){
            char ch = word.charAt(i);

            if(!node.contains(ch)){
                node.addChar(ch,new TrieNode());
            }
            node = node.move(ch);
        }
        System.out.println(node);
        node.setFlag();
    }

    public boolean search(String word) {
        TrieNode node = root;
        int n= word.length();
        for(int i=0; i<n;i++){
            char ch = word.charAt(i);
//            System.out.println(ch);
            if(!node.contains(ch))
                return false;
            node= node.move(ch);
        }
        return node.getFlag();
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;
        int n= prefix.length();
        for(int i=0; i<n;i++){
            char ch = prefix.charAt(i);
            if(!node.contains(ch))
                return false;
            node= node.move(ch);
        }
        return true;
    }

    public static void main(String[] args) {
        Tries tries = new Tries();
        tries.insert("apple");
        tries.insert("application");
//        tries.insert("app");
        tries.insert("banana");
//        tries.search("apple");
//        tries.search("app");
//        tries.startsWith("app");
        System.out.println(tries.search("apple"));
//        System.out.println(tries.search("app"));
//        System.out.println(tries.startsWith("app"));
    }
}