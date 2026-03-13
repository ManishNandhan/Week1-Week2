import java.util.*;

public class PlagiarismDetector {

    private Map<String, Set<String>> index = new HashMap<>();

    private List<String> generateNgrams(String text, int n) {

        String[] words = text.toLowerCase().split("\\s+");
        List<String> ngrams = new ArrayList<>();

        for(int i=0;i<=words.length-n;i++) {

            StringBuilder sb = new StringBuilder();

            for(int j=0;j<n;j++)
                sb.append(words[i+j]).append(" ");

            ngrams.add(sb.toString().trim());
        }

        return ngrams;
    }

    public void addDocument(String id,String text) {

        List<String> grams = generateNgrams(text,5);

        for(String g:grams) {

            index.putIfAbsent(g,new HashSet<>());
            index.get(g).add(id);
        }
    }

    public void analyzeDocument(String id,String text) {

        List<String> grams = generateNgrams(text,5);

        Map<String,Integer> matches = new HashMap<>();

        for(String g:grams) {

            if(index.containsKey(g)) {

                for(String doc:index.get(g)) {

                    matches.put(doc,matches.getOrDefault(doc,0)+1);
                }
            }
        }

        for(String doc:matches.keySet()) {

            double similarity = matches.get(doc)*100.0/grams.size();

            System.out.println("Match with "+doc+" → "+similarity+"%");
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector p = new PlagiarismDetector();

        p.addDocument("essay1","machine learning is a branch of artificial intelligence");

        p.analyzeDocument("essay2",
                "machine learning is a branch of artificial intelligence widely used today");
    }
}
