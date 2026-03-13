import java.util.*;

class TrieNode {

    Map<Character,TrieNode> children=new HashMap<>();
    boolean end=false;
}

public class AutoCompleteSystem {

    TrieNode root=new TrieNode();
    Map<String,Integer> freq=new HashMap<>();

    public void insert(String word){

        TrieNode node=root;

        for(char c:word.toCharArray()){

            node.children.putIfAbsent(c,new TrieNode());
            node=node.children.get(c);
        }

        node.end=true;

        freq.put(word,freq.getOrDefault(word,0)+1);
    }

    public List<String> search(String prefix){

        TrieNode node=root;

        for(char c:prefix.toCharArray()){

            if(!node.children.containsKey(c))
                return List.of();

            node=node.children.get(c);
        }

        List<String> result=new ArrayList<>();
        dfs(node,prefix,result);

        result.sort((a,b)->freq.get(b)-freq.get(a));

        return result.size()>10?result.subList(0,10):result;
    }

    void dfs(TrieNode node,String word,List<String> res){

        if(node.end) res.add(word);

        for(char c:node.children.keySet())
            dfs(node.children.get(c),word+c,res);
    }

    public static void main(String[] args){

        AutoCompleteSystem s=new AutoCompleteSystem();

        s.insert("java tutorial");
        s.insert("javascript");
        s.insert("java download");

        System.out.println(s.search("jav"));
    }
}
