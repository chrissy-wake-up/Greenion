import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ClassLinks {
    private final Map<String, Map<String, Integer>> classToAmounts;
    private final Map<String, Integer> totalAmounts;
    public ClassLinks(){
        classToAmounts = new HashMap<>();
        totalAmounts = new HashMap<>();
    }
    public void addClassUseWithinClass(String classUsing, String classUsed){
        totalAmounts.computeIfPresent(classUsed,(s,i)->(i+1));
        classToAmounts.computeIfAbsent(classUsing,(s)->(new HashMap<>()));
        classToAmounts.compute(
                classUsing,(s,m)->{
                    m.computeIfAbsent(classUsed)
                }
        )
    }
}
