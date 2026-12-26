package campusclue;
import java.util.*;
import java.time.temporal.ChronoUnit;

public class MatchEngine {
    public List<MatchResult> findMatches(List<Item> items) {
        List<MatchResult> out = new ArrayList<>();
        for (Item lost : items) if (lost instanceof LostItem && lost.getStatus()!=ItemStatus.RETURNED)
            for (Item found : items) if (found instanceof FoundItem && found.getStatus()!=ItemStatus.RETURNED) {
                int score=0; List<String> why=new ArrayList<>();
                if(lost.getCategory().equalsIgnoreCase(found.getCategory())) {score+=35;why.add("same category");}
                if(lost.getLocation().equalsIgnoreCase(found.getLocation())) {score+=30;why.add("same location");}
                int words=keywordScore(lost.getDescription(),found.getDescription());
                score+=words; if(words>0) why.add("description keywords overlap");
                long days=Math.abs(ChronoUnit.DAYS.between(lost.getDate(),found.getDate()));
                if(days<=2){score+=10;why.add("dates within two days");}
                if(score>=35) out.add(new MatchResult(lost,found,Math.min(score,100),String.join(", ",why)));
            }
        out.sort((a,b)->Integer.compare(b.getScore(),a.getScore()));
        return out;
    }
    private int keywordScore(String a,String b) {
        Set<String>x=words(a), y=words(b), common=new HashSet<>(x);
        common.retainAll(y);
        if(Math.max(x.size(),y.size())==0)return 0;
        return (int)Math.round(25.0*common.size()/Math.max(x.size(),y.size()));
    }
    private Set<String> words(String s) {
        Set<String> out=new HashSet<>();
        for(String w:s.toLowerCase().split("[^a-z0-9]+")) if(w.length()>2)out.add(w);
        return out;
    }
}
