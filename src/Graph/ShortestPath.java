package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.*;

public class ShortestPath {
//    https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1
    public int[] shortestPath(int V, int[][] edges, int src) {
        // BFS
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++)
            adj.add(new ArrayList<>());
        for(int it=0;it< edges.length;it++){
            adj.get(edges[it][0]).add(edges[it][1]);
            adj.get(edges[it][1]).add(edges[it][0]);
        }
        Queue<int[]> q= new LinkedList<>();
        q.add(new int[]{src, 0});
        int[] dis = new int[V];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[src] = 0;
        while (!q.isEmpty()){
            int[] front = q.poll();
            for(int it:adj.get(front[0])){
                if(dis[it] > (front[1] + 1)){
                    dis[it] = (front[1] + 1);
                    q.offer(new int[]{it,dis[it]});
                }
            }
        }
        for(int i=0;i<dis.length;i++){
            if(dis[i] == Integer.MAX_VALUE)
                dis[i] = -1;
        }
        System.out.println(Arrays.toString(dis));
        return dis;
    }

//  imp->  https://leetcode.com/problems/word-ladder/description/
class Pair {
    String first;
    int second;
    Pair(String word, int lel){
        this.first = word;
        this.second  = lel;
    }
}
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>();
        for (String str:wordList)
                words.add(str);
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(beginWord,1));
        while (!q.isEmpty()){
            Pair node = q.poll();
            String word = node.first;
            int level = node.second;
                if(word.equals(endWord)) {
//                    System.out.println(level);
                    return level;
                }
            for(int i=0;i<word.length();i++){
                for(char s = 'a'; s <='z';s++){
                    char[] replaceCharArray = word.toCharArray();
                    replaceCharArray[i] = s;
                    String replacedWord =new String(replaceCharArray);
                    if(words.contains(replacedWord)){
                        words.remove(replacedWord);
                        q.offer(new Pair(replacedWord,level+1));
                    }
                }
            }
        }
        return 0;

    }
    // imp->   https://www.geeksforgeeks.org/problems/word-ladder-ii/1
//  imp->  https://leetcode.com/problems/word-ladder-ii/
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
            Set<String> words = new HashSet<>();
            for(String word :wordList)
                    words.add(word);

            Queue<List<String>> q = new LinkedList<>();
            q.offer(new ArrayList<>(List.of(beginWord)));
            List<String> usedonlevel = new ArrayList<>();
            usedonlevel.add(beginWord);
            int level=0;
            List<List<String>> res = new ArrayList<>();
            while (!q.isEmpty()){
                List<String> front = q.poll();
                if(front.size()>level){
                    level++;
                    for (String str:usedonlevel)
                            words.remove(str);
                }
                String word = front.get(front.size()-1);
                if(word.equals(endWord)){
                    if(res.size() ==0)
                        res.add(front);
                    else if(res.get(0).size() == front.size())
                        res.add(front);
                }
                for (int i = 0; i < word.length(); i++) {
                    for (char c ='a' ;c<='z';c++){
                        char[] replaceWord = word.toCharArray();
                        replaceWord[i] = c;
                        String replacedWord = new String(replaceWord);
                        if(words.contains(replacedWord)){
                            front.add(replacedWord);
                            List<String> temp =new ArrayList<>(front);
                            q.offer(temp);
                            usedonlevel.add(replacedWord);
                            front.remove(front.size()-1);
                        }
                    }
                }
            }
            return res;
    }
    public static void main(String[] args) {
        ShortestPath shortestPath = new ShortestPath();
        int[][] edges = {
                {0, 1}, {0, 3}, {1, 2}, {3, 4}, {4, 5},
                {2, 6}, {5, 6}, {6, 7}, {6, 8}, {7, 8}
        };
        int src = 0;
        List<String> words = List.of("hot","dot","dog","lot","log");
//        shortestPath.shortestPath(9,edges,0);
        shortestPath.ladderLength("hit","cog",words);
    }
}
