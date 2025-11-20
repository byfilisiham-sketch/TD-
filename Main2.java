
final class MathUtil {
    
    private MathUtil() {}

 
    public static int clamp(int value, int min, int max) {
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }
}
public class Main2 {
    public static void main(String[] args) {
        System.out.println(MathUtil.clamp(5, 1, 10));    
        System.out.println(MathUtil.clamp(-2, 1, 10)); 
        System.out.println(MathUtil.clamp(15, 1, 10));   
    }
}
