public class Pair<T, K> {
    private int x, y;
    public Pair(int a, int b){
        x = a;
        y = b;
    }
    public int prime(int x){
        if(x <= 1)
            return 0;
        if(x <= 3)
            return 1;
        if(x % 2 == 0 || x % 3 == 0)
            return 0;
        for(int i = 5; i <= Math.sqrt(x); i+= 6){
            if(x % i == 0 || x % (i + 2) == 0)
                return 0;
        }
        return 1;
    }
    public boolean isPrime(){
        return prime(x) == 1 && prime(y) == 1;
    }
    public String toString(){
        return String.format("%d %d", x, y);
    }

}
