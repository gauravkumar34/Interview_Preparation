package Graph;
import java.util.*;
//https://www.geeksforgeeks.org/problems/alien-dictionary/1
public class AlienDictionary {
    public String findOrder(String[] words) {

        int n =  words.length;

        boolean[] present = new boolean[26];

        // checking number of char present from words list
        for(String w : words){
            for(char ch : w.toCharArray()){
                present[ch - 'a'] = true;
            }
        }

        List<List<Integer>> adjList = new ArrayList<>();

        // possible of 26 char so, added for all 26 char arraylist
        for(int i=0; i<26; i++){
            adjList.add(new ArrayList<>());
        }

        boolean found = false;

        for(int i=0;i<n-1;i++){
            // checking for 2 words at each iterate
            String w1 = words[i];
            String w2 = words[i+1];

            int len = Math.min(w1.length(), w2.length()); // len of min word

            for(int pt = 0; pt < len; pt++){
                if(w1.charAt(pt) != w2.charAt(pt)){  // ignoring same char
                    adjList.get(w1.charAt(pt) - 'a').add(w2.charAt(pt) - 'a');
                    found = true;
                    break;
                }
            }

            if(!found && w1.length() > w2.length())
                return "";
        }

        List<Integer> toposort = toposortFn(adjList.size(), adjList, present);

        int count =0; // unique char

        for(boolean b : present){
            if(b) count++;
        }

        if(count > toposort.size())
            return ""; // found cycle

        StringBuilder resultWord = new StringBuilder();

        for(int it : toposort){
            char ch = (char) (it + (int)'a');

            resultWord.append(ch);
        }

        return resultWord.toString();

    }

    private List<Integer> toposortFn(int V, List<List<Integer>> adj, boolean[] present){
        int[] indegree = new int[V];

        for(int i=0;i<26;i++){
            for(int j : adj.get(i)){
                indegree[j]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i < indegree.length;i++){
            if(present[i] && indegree[i] == 0)
                q.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while(!q.isEmpty()){

            int size = q.size();

            for(int i=0 ;i< size;i++){

                int front = q.poll();
                result.add(front);

                for(int it : adj.get(front)){
                    indegree[it]--;

                    if(indegree[it] == 0)
                        q.offer(it);
                }

            }

        }
        return result;

    }
}
