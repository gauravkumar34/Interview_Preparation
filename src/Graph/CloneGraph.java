package Graph;

import java.util.*;

public class CloneGraph {
    class Node {
        public int val;
        public List<Node> neighbors;
        public Node() {
            val = 0;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val, ArrayList<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Map<Node, Node> mp = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        mp.put(node,new Node(node.val,new ArrayList<>()));
        q.offer(node);

        while(!q.isEmpty()){
            Node front = q.poll();
            for(Node neighbor : front.neighbors){
                if(!mp.containsKey(neighbor)){
                    mp.put(neighbor,new Node(neighbor.val, new ArrayList<>()));
                    q.offer(neighbor);
                }
                mp.get(front).neighbors.add(mp.get(neighbor));
            }
        }
        return mp.get(node);
    }

}
