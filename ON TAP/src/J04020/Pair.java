package J04020;

public class Pair<T, K>{
    private int a, b;

    public Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }
    boolean snt(int n){
        for(int i = 2; i <= (int)Math.sqrt(n); i++){
            if(n % i == 0)
                return false;
        }
        return n > 1;
    }

    boolean isPrime(){
        return snt(a) && snt(b);
    }

    @Override
    public String toString() {
        return String.format("%d %d", a, b);
    }
}
