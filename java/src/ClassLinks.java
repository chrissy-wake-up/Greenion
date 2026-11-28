import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class ClassLinks {
    private final Map<String, Set<String>> classToContainees;
    private final Map<String, Integer> totalAmounts;
    private final Map<String, Integer> minUsesOfClassUsed;
    private final Map<String, Integer> maxUsesOfClassUsed;
    private int amountOfUsedClasses = 0;
    public ClassLinks(){
        classToContainees = new HashMap<>();
        totalAmounts = new HashMap<>();
        minUsesOfClassUsed = new HashMap<>();
        maxUsesOfClassUsed = new HashMap<>();
    }
    public void addClassUseWithinClass(String classUsing, String classUsed){
        if (classUsing.equals(classUsed)){
            return;
        }
        totalAmounts.computeIfAbsent(classUsed,(s)->(0));
        totalAmounts.compute(classUsed,(s,i)->(i+1));
        classToContainees.computeIfAbsent(classUsing,(s)->(new HashSet<>()));
        classToContainees.compute(
                classUsing,(s,m)->{
                    if (!m.contains(classUsed)){
                        amountOfUsedClasses++;
                    }
                    m.add(classUsed);
                    return m;
                }
        );
    }
    public int getTotalUse(String classUsed){
        return totalAmounts.getOrDefault(classUsed,0);
    }
    public boolean doesClassUseClass(String usingClass, String usedClass){
        return classToContainees.get(usingClass).contains(usedClass);
    }
    @Override
    public String toString() {
        return "ClassLinks[classToContainees=" + classToContainees + ", totalAmounts=" + totalAmounts +", minUsesOfClasses="+minUsesOfClassUsed+", maxUsesOfClasses="+maxUsesOfClassUsed+"]";
    }

    public void finishSetup(){
        List<String> toRemove = new ArrayList<>();
        classToContainees.forEach(
                (classUsing,s)->{
                    if (s.size()<2){
                        toRemove.add(classUsing);
                        return;
                    }
                    int maxUses = Integer.MIN_VALUE;
                    int minUses = Integer.MAX_VALUE;
                    for (String usedClass:s){
                        minUses=Math.min(minUses,totalAmounts.get(usedClass));
                        maxUses=Math.max(maxUses,totalAmounts.get(usedClass));
                    }
                    minUsesOfClassUsed.put(classUsing,minUses);
                    maxUsesOfClassUsed.put(classUsing,maxUses);
                }
        );
        toRemove.forEach(
                classToContainees::remove
        );
    }

    public int getMinTotalUsesOfUsedClass(String classUsing){return minUsesOfClassUsed.get(classUsing);}
    public int getMaxTotalUsesOfUsedClass(String classUsing){return maxUsesOfClassUsed.get(classUsing);}
    public String getRandomClass(){
        int i= ThreadLocalRandom.current().nextInt(amountOfUsedClasses);
        for (String k:classToContainees.keySet()){
            if (i<classToContainees.get(k).size()){
                return k;
            }
            i-=classToContainees.get(k).size();
        }
        return null;
    }
}
