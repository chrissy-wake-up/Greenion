import java.util.*;

public class ClassLinks {
    private final Map<String, Set<String>> classToContainees;
    private final Map<String, Integer> totalAmounts;
    private final Map<String, Integer> minUsesOfClassUsed;
    public ClassLinks(){
        classToContainees = new HashMap<>();
        totalAmounts = new HashMap<>();
        minUsesOfClassUsed = new HashMap<>();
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
        return "ClassLinks[classToContainees=" + classToContainees + ", totalAmounts=" + totalAmounts +", minUsesOfClasses="+minUsesOfClassUsed+"]";
    }

    public void finishSetup(){
        List<String> toRemove = new ArrayList<>();
        classToContainees.forEach(
                (classUsing,s)->{
                    if (s.isEmpty()){
                        toRemove.add(classUsing);
                        return;
                    }
                    int minUses = Integer.MAX_VALUE;
                    for (String usedClass:s){
                        minUses=Math.min(minUses,totalAmounts.get(usedClass));
                    }
                    minUsesOfClassUsed.put(classUsing,minUses);
                }
        );
        toRemove.forEach(
                classToContainees::remove
        );
        System.out.println(this);
    }

    public int getMinTotalUsesOfUsedClass(String classUsing){
        return minUsesOfClassUsed.get(classUsing);
    }
    public String getRandomClass(){
        int i=(int)(Math.random()*minUsesOfClassUsed.keySet().size());
        for (String k:minUsesOfClassUsed.keySet()){
            if (i==0){
                return k;
            }
            i--;
        }
        return null;
    }
}
