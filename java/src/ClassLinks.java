import java.util.*;

public class ClassLinks {
    private final Map<String, Set<String>> classToContainees;
    private final Map<String, Integer> totalAmounts;
    public ClassLinks(){
        classToContainees = new HashMap<>();
        totalAmounts = new HashMap<>();
    }
    public void addClassUseWithinClass(String classUsing, String classUsed){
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
    public String toString(){
        return "ClassLinks(classToContainees:"+classToContainees+",totalAmounts"+totalAmounts+")";
    }

}
